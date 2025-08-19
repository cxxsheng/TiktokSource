package com.bytedance.android.ec.core.utils;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public class GsonUtil {
    public static Gson LIZ;

    public static Gson LIZ() {
        if (LIZ == null) {
            LIZ = new Gson();
        }
        return LIZ;
    }

    public static String toJson(Object obj) {
        return GsonProtectorUtils.toJson(LIZ(), obj);
    }

    public static <T> T fromJson(String str, Class<T> cls) {
        return (T) GsonProtectorUtils.fromJson(LIZ(), str, (Class) cls);
    }

    public static <T> T fromJson(JsonObject jsonObject, Class<T> cls) {
        return (T) GsonProtectorUtils.fromJson(LIZ(), (JsonElement) jsonObject, (Class) cls);
    }

    public static <T> List<T> toList(String str, Class<T[]> cls) {
        Object[] objArr = (Object[]) GsonProtectorUtils.fromJson(LIZ(), str, (Class) cls);
        if (objArr == null) {
            return new ArrayList();
        }
        return new ArrayList(Arrays.asList(objArr));
    }
}
