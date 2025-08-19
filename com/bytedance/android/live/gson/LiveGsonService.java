package com.bytedance.android.live.gson;

import X.C0E5W;
import com.bytedance.android.live.GsonHelper;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParser;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class LiveGsonService implements ILiveGsonService {
    @Override // com.bytedance.android.live.gson.ILiveGsonService
    public GsonBuilder builder() {
        GsonBuilder gsonBuilder = C0E5W.LIZ;
        Intrinsics.checkNotNullExpressionValue(gsonBuilder, "builder(...)");
        return gsonBuilder;
    }

    @Override // com.bytedance.android.live.gson.ILiveGsonService
    public Gson getDefault() {
        Gson gson = C0E5W.LIZJ;
        Intrinsics.checkNotNullExpressionValue(gson, "getDefault(...)");
        return gson;
    }

    @Override // com.bytedance.android.live.gson.ILiveGsonService
    public JsonParser parser() {
        JsonParser jsonParser = C0E5W.LIZLLL;
        Intrinsics.checkNotNullExpressionValue(jsonParser, "parser(...)");
        return jsonParser;
    }

    @Override // com.bytedance.android.live.gson.ILiveGsonService
    public Gson get() {
        Gson gson = GsonHelper.get();
        Intrinsics.checkNotNullExpressionValue(gson, "get(...)");
        return gson;
    }
}
