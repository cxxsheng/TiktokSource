package cn.ever.cloud.network.entity;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes6.dex */
public final class NUserProfile {

    @SerializedName("id")
    public final long id;

    @SerializedName("media_num")
    public final long mediaNum;

    @SerializedName("quota")
    public final long quota;

    @SerializedName("usage")
    public final long usage;

    public final long getId() {
        return this.id;
    }

    public final long getMediaNum() {
        return this.mediaNum;
    }

    public final long getQuota() {
        return this.quota;
    }

    public final long getUsage() {
        return this.usage;
    }

    public NUserProfile(long j, long j2, long j3, long j4) {
        this.id = j;
        this.quota = j2;
        this.usage = j3;
        this.mediaNum = j4;
    }
}
