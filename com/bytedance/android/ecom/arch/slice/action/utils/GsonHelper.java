package com.bytedance.android.ecom.arch.slice.action.utils;

import com.google.gson.Gson;

/* loaded from: classes.dex */
public final class GsonHelper {
    public static final GsonHelper INSTANCE = new GsonHelper();
    public static final Gson LIZ = new Gson();

    public final Gson getGson() {
        return LIZ;
    }
}
