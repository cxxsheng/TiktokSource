package com.bytedance.android.live.gson;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParser;

@ServiceLookup("com.bytedance.android.live.gson.LiveGsonService")
/* loaded from: classes25.dex */
public interface ILiveGsonService extends IService {
    GsonBuilder builder();

    Gson get();

    Gson getDefault();

    JsonParser parser();
}
