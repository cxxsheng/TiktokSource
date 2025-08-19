package com.bytedance.android.live.network.gson;

import com.google.gson.Gson;
import com.google.gson.JsonDeserializer;

/* loaded from: classes25.dex */
public abstract class AbsJsonDeserializer<T> implements JsonDeserializer<T> {
    public final Gson LIZ;

    public AbsJsonDeserializer(Gson gson) {
        this.LIZ = gson;
    }
}
