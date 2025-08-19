package com.alibaba.gaiax.render.node.text;

import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;

/* loaded from: classes46.dex */
public final class GXHighLightUtil {
    public static final GXHighLightUtil INSTANCE = new GXHighLightUtil();
    public static ConcurrentHashMap<String, Pattern> regexCache;

    private final String convertTag(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != 36) {
            if (iHashCode != 63) {
                if (iHashCode == 94 && str.equals("^")) {
                    return "\\^";
                }
                return str;
            }
            if (!str.equals("?")) {
                return str;
            }
            return "\\?";
        }
        if (!str.equals("$")) {
            return str;
        }
        return "\\$";
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.CharSequence getHighLightContent(android.view.View r14, com.alibaba.gaiax.render.node.GXTemplateNode r15, org.json.JSONObject r16, java.lang.String r17) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 353
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.gaiax.render.node.text.GXHighLightUtil.getHighLightContent(android.view.View, com.alibaba.gaiax.render.node.GXTemplateNode, org.json.JSONObject, java.lang.String):java.lang.CharSequence");
    }
}
