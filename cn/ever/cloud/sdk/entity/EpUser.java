package cn.ever.cloud.sdk.entity;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class EpUser {
    public final String bizSecUid;
    public final String bizUid;
    public final long epUid;

    public final String getBizSecUid() {
        return this.bizSecUid;
    }

    public final String getBizUid() {
        return this.bizUid;
    }

    public final long getEpUid() {
        return this.epUid;
    }

    public EpUser(String bizUid, String str, long j) {
        Intrinsics.checkNotNullParameter(bizUid, "bizUid");
        this.bizUid = bizUid;
        this.bizSecUid = str;
        this.epUid = j;
    }
}
