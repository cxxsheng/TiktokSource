package com.byted.cast.common.utils;

import com.byted.cast.common.Logger;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.lang.reflect.Type;
import java.util.List;

/* loaded from: classes21.dex */
public class GsonUtils {
    public static final Gson gson = new Gson();
    public static Gson mExclusionStrategyGson;

    public static boolean shouldCreateExclusionStrategyGson() {
        if (mExclusionStrategyGson == null) {
            return true;
        }
        return false;
    }

    public static String toJsonExclusionIgnoreException(Object obj) {
        try {
            Gson gson2 = mExclusionStrategyGson;
            if (gson2 != null) {
                return gson2.toJson(obj);
            }
            return gson.toJson(obj);
        } catch (Throwable th) {
            Logger.e(th.getLocalizedMessage());
            return null;
        }
    }

    public static String toJsonIgnoreException(Object obj) {
        try {
            return gson.toJson(obj);
        } catch (Throwable th) {
            Logger.e(th.getLocalizedMessage());
            return null;
        }
    }

    public static void createExclusionStrategyGson(List<String> list) {
        if (mExclusionStrategyGson == null) {
            CustomExclusionStrategy customExclusionStrategy = new CustomExclusionStrategy();
            customExclusionStrategy.addAll(list);
            GsonBuilder gsonBuilder = new GsonBuilder();
            gsonBuilder.setExclusionStrategies(customExclusionStrategy);
            mExclusionStrategyGson = gsonBuilder.create();
        }
    }

    public static <T> T fromJsonIgnoreException(String str, Type type) {
        try {
            return (T) gson.fromJson(str, type);
        } catch (Throwable th) {
            Logger.e(th.getLocalizedMessage());
            return null;
        }
    }

    public static <T> T fromJsonIgnoreException(String str, Class<T> cls) {
        try {
            return (T) gson.fromJson(str, (Class) cls);
        } catch (Throwable th) {
            Logger.e(th.getLocalizedMessage());
            return null;
        }
    }
}
