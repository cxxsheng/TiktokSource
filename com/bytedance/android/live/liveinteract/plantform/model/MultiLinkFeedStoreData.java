package com.bytedance.android.live.liveinteract.plantform.model;

import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class MultiLinkFeedStoreData {
    public final long LIZ;
    public final NewPlayerInfoListData LIZIZ;
    public final SeiAppData LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MultiLinkFeedStoreData)) {
            return false;
        }
        MultiLinkFeedStoreData multiLinkFeedStoreData = (MultiLinkFeedStoreData) obj;
        return this.LIZ == multiLinkFeedStoreData.LIZ && Intrinsics.areEqual(this.LIZIZ, multiLinkFeedStoreData.LIZIZ) && Intrinsics.areEqual(this.LIZJ, multiLinkFeedStoreData.LIZJ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int iHashCode = ((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ.hashCode()) * 31;
        SeiAppData seiAppData = this.LIZJ;
        return iHashCode + (seiAppData == null ? 0 : seiAppData.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiLinkFeedStoreData(roomId=");
        sb.append(this.LIZ);
        sb.append(", responseData=");
        sb.append(this.LIZIZ);
        sb.append(", seiAppData=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final NewPlayerInfoListData getResponseData() {
        return this.LIZIZ;
    }

    public final long getRoomId() {
        return this.LIZ;
    }

    public final SeiAppData getSeiAppData() {
        return this.LIZJ;
    }

    public MultiLinkFeedStoreData(long j, NewPlayerInfoListData responseData, SeiAppData seiAppData) {
        Intrinsics.checkNotNullParameter(responseData, "responseData");
        this.LIZ = j;
        this.LIZIZ = responseData;
        this.LIZJ = seiAppData;
    }
}
