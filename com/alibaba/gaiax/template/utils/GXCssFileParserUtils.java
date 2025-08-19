package com.alibaba.gaiax.template.utils;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class GXCssFileParserUtils {
    public static final Companion Companion = new Companion();
    public static final GXCssFileParserUtils instance = new GXCssFileParserUtils();
    public Character previousChar;
    public int state;
    public StringBuilder selectorName = new StringBuilder();
    public String lastSelectorName = "";
    public StringBuilder propertyName = new StringBuilder();
    public StringBuilder valueName = new StringBuilder();
    public final Map<String, Object> values = new LinkedHashMap();

    public static final class Companion {
        public final GXCssFileParserUtils getInstance() {
            return GXCssFileParserUtils.instance;
        }
    }

    public final JSONObject parseToJson(String css) {
        Intrinsics.checkNotNullParameter(css, "css");
        JSONObject jSONObject = new JSONObject();
        int length = css.length();
        for (int i = 0; i < length; i++) {
            parse(jSONObject, css.charAt(i));
        }
        return jSONObject;
    }

    private final void parseSelector(char c) {
        if ('{' == c) {
            this.state = 1;
            String string = this.selectorName.toString();
            Intrinsics.checkNotNullExpressionValue(string, "selectorName.toString()");
            String string2 = StringsKt__StringsKt.trim((CharSequence) string).toString();
            if (string2 != null) {
                String strSubstring = string2.substring(1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.String).substring(startIndex)");
                this.lastSelectorName = strSubstring;
                StringsKt.clear(this.selectorName);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        this.selectorName.append(c);
    }

    private final void parseValue(char c) {
        if (';' == c) {
            Map<String, Object> map = this.values;
            String string = this.propertyName.toString();
            Intrinsics.checkNotNullExpressionValue(string, "propertyName.toString()");
            String string2 = StringsKt__StringsKt.trim((CharSequence) string).toString();
            String string3 = this.valueName.toString();
            Intrinsics.checkNotNullExpressionValue(string3, "valueName.toString()");
            map.put(string2, StringsKt__StringsKt.trim((CharSequence) string3).toString());
            StringsKt.clear(this.propertyName);
            StringsKt.clear(this.valueName);
            this.state = 1;
            return;
        }
        this.valueName.append(c);
    }

    private final void parse(JSONObject jSONObject, char c) throws JSONException {
        int i = this.state;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    parseValue(c);
                }
            } else {
                parsePropertyName(jSONObject, c);
            }
        } else {
            parseSelector(c);
        }
        this.previousChar = Character.valueOf(c);
    }

    private final void parsePropertyName(JSONObject jSONObject, char c) throws JSONException {
        if (c != ':') {
            if (c != '}') {
                this.propertyName.append(c);
                return;
            }
            jSONObject.put(this.lastSelectorName, new JSONObject(this.values));
            this.values.clear();
            this.state = 0;
            return;
        }
        this.state = 2;
    }
}
