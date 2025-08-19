package com.bytedance.android.ad.rewarded.bid.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.excitingvideo.model.ExcitingAdParamsModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class VideoAdBidRequest {
    public final ExcitingAdParamsModel LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoAdBidRequest)) {
            return false;
        }
        VideoAdBidRequest videoAdBidRequest = (VideoAdBidRequest) obj;
        return Intrinsics.areEqual(this.LIZ, videoAdBidRequest.LIZ) && Intrinsics.areEqual(this.LIZIZ, videoAdBidRequest.LIZIZ);
    }

    public final int hashCode() {
        ExcitingAdParamsModel excitingAdParamsModel = this.LIZ;
        int iHashCode = (excitingAdParamsModel == null ? 0 : excitingAdParamsModel.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoAdBidRequest(rewardedVideoRequestModel=");
        sb.append(this.LIZ);
        sb.append(", unionToken=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ExcitingAdParamsModel LIZ() {
        return this.LIZ;
    }

    public VideoAdBidRequest(ExcitingAdParamsModel excitingAdParamsModel, String str) {
        this.LIZ = excitingAdParamsModel;
        this.LIZIZ = str;
    }
}
