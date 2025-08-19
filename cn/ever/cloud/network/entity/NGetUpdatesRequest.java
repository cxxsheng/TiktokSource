package cn.ever.cloud.network.entity;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes6.dex */
public final class NGetUpdatesRequest {
    public static final Companion Companion = new Companion();

    @SerializedName("cursor")
    public final String cursor;

    public static final class Companion {
    }

    public final String getCursor() {
        return this.cursor;
    }

    public NGetUpdatesRequest(String str) {
        this.cursor = str;
    }
}
