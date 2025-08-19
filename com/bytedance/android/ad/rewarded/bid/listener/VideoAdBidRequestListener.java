package com.bytedance.android.ad.rewarded.bid.listener;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.excitingvideo.ExcitingVideoListener;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class VideoAdBidRequestListener {
    public final ExcitingVideoListener LIZ;
    public final UnionVideoAdRequestListener LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoAdBidRequestListener)) {
            return false;
        }
        VideoAdBidRequestListener videoAdBidRequestListener = (VideoAdBidRequestListener) obj;
        return Intrinsics.areEqual(this.LIZ, videoAdBidRequestListener.LIZ) && Intrinsics.areEqual(this.LIZIZ, videoAdBidRequestListener.LIZIZ);
    }

    public final int hashCode() {
        ExcitingVideoListener excitingVideoListener = this.LIZ;
        int iHashCode = (excitingVideoListener == null ? 0 : excitingVideoListener.hashCode()) * 31;
        UnionVideoAdRequestListener unionVideoAdRequestListener = this.LIZIZ;
        return iHashCode + (unionVideoAdRequestListener != null ? unionVideoAdRequestListener.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoAdBidRequestListener(rewardedVideoRequestListener=");
        sb.append(this.LIZ);
        sb.append(", unionVideoAdRequestListener=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public VideoAdBidRequestListener(ExcitingVideoListener excitingVideoListener, UnionVideoAdRequestListener unionVideoAdRequestListener) {
        this.LIZ = excitingVideoListener;
        this.LIZIZ = unionVideoAdRequestListener;
    }
}
