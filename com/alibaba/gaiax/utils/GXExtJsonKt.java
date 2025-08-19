package com.alibaba.gaiax.utils;

import java.util.regex.Pattern;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class GXExtJsonKt {
    public static Pattern sArrayPattern;

    public static final Object firstOrNull(JSONArray firstOrNull) {
        Intrinsics.checkNotNullParameter(firstOrNull, "$this$firstOrNull");
        if (firstOrNull.length() <= 0) {
            return null;
        }
        try {
            return firstOrNull.opt(0);
        } catch (Exception unused) {
            return null;
        }
    }

    public static final JSONObject safeParseToJson(String safeParseToJson) {
        Intrinsics.checkNotNullParameter(safeParseToJson, "$this$safeParseToJson");
        try {
            return new JSONObject(safeParseToJson);
        } catch (Exception unused) {
            return new JSONObject();
        }
    }

    public static final void forEach(JSONArray forEach, Function1<Object, Unit> action) {
        Intrinsics.checkNotNullParameter(forEach, "$this$forEach");
        Intrinsics.checkNotNullParameter(action, "action");
        int length = forEach.length();
        for (int i = 0; i < length; i++) {
            action.invoke(forEach.opt(i));
        }
    }
}
