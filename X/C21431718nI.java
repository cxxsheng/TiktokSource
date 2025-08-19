package X;

import com.ss.android.excitingvideo.model.VideoCacheModel;
import com.ss.android.excitingvideo.morereward.INextRewardListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18nI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21431718nI {
    public final VideoCacheModel LIZ;
    public final INextRewardListener LIZIZ;
    public final C21433118nW LIZJ;
    public final INextRewardListener.RequestParams LIZLLL;

    public C21431718nI(VideoCacheModel videoCacheModel, INextRewardListener nextRewardInfoListener, C21433118nW rewardMoreParams, INextRewardListener.RequestParams requestParams) {
        Intrinsics.checkNotNullParameter(videoCacheModel, "videoCacheModel");
        Intrinsics.checkNotNullParameter(nextRewardInfoListener, "nextRewardInfoListener");
        Intrinsics.checkNotNullParameter(rewardMoreParams, "rewardMoreParams");
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        this.LIZ = videoCacheModel;
        this.LIZIZ = nextRewardInfoListener;
        this.LIZJ = rewardMoreParams;
        this.LIZLLL = requestParams;
    }
}
