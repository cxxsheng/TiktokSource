package com.byted.cast.proxy.impl;

import com.google.gson.Gson;

/* loaded from: classes52.dex */
public class GsonUtils {
    public static final Gson gson = new Gson();

    public static String toJsonIgnoreException(Object obj) {
        try {
            return gson.toJson(obj);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static <T> T fromJsonIgnoreException(String str, Class<T> cls) {
        try {
            return (T) gson.fromJson(str, (Class) cls);
        } catch (Throwable unused) {
            return null;
        }
    }
}
