package com.bytedance.android.annie.api.data.subscribe;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class GsonUtil {
    public static final GsonUtil LIZ = new GsonUtil();
    public static final Gson LIZIZ = new Gson();

    public final <T> JsonElement toJsonTree(T t2) {
        JsonElement jsonTree = GsonProtectorUtils.toJsonTree(LIZIZ, t2);
        Intrinsics.checkNotNullExpressionValue(jsonTree, "gson.toJsonTree(t)");
        return jsonTree;
    }

    public static String LIZIZ(Object any) {
        Intrinsics.checkNotNullParameter(any, "any");
        String json = GsonProtectorUtils.toJson(LIZIZ, any);
        Intrinsics.checkNotNullExpressionValue(json, "gson.toJson(any)");
        return json;
    }

    public static Object LIZ(String jsonStr, Class clazz) {
        Intrinsics.checkNotNullParameter(jsonStr, "jsonStr");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return GsonProtectorUtils.fromJson(LIZIZ, jsonStr, clazz);
    }
}
