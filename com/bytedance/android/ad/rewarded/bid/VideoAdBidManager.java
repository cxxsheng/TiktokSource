package com.bytedance.android.ad.rewarded.bid;

import X.C21451418qT;
import com.bytedance.android.ad.rewarded.bid.listener.VideoAdBidRequestListener;
import com.bytedance.android.ad.rewarded.bid.model.VideoAdBidRequest;
import com.ss.android.excitingvideo.ExcitingVideoListener;
import com.ss.android.excitingvideo.model.BaseRequestModel;
import com.ss.android.excitingvideo.utils.RewardLogUtils;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class VideoAdBidManager {
    public static final VideoAdBidManager INSTANCE = new VideoAdBidManager();

    public final void request(VideoAdBidRequest videoBidRequest, VideoAdBidRequestListener videoBidRequestListener) {
        Intrinsics.checkNotNullParameter(videoBidRequest, "videoBidRequest");
        Intrinsics.checkNotNullParameter(videoBidRequestListener, "videoBidRequestListener");
        if (videoBidRequest.LIZ() == null) {
            ExcitingVideoListener excitingVideoListener = videoBidRequestListener.LIZ;
            if (excitingVideoListener != null) {
                excitingVideoListener.onError(-1, "rewarded video request model is null");
            }
            RewardLogUtils.error("request: rewardedVideoRequestModel == null");
            return;
        }
        C21451418qT.LIZJ(new BaseRequestModel(videoBidRequest.LIZ()), videoBidRequestListener.LIZ, videoBidRequest.LIZIZ, videoBidRequestListener.LIZIZ);
    }
}
