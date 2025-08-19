package X;

import com.bytedance.android.ad.rewarded.settings.BDARSettingsManager;
import com.bytedance.android.ad.rewarded.settings.BDARSettingsModel;
import com.ss.android.ad.lynx.api.model.AdJs2NativeParams;
import com.ss.android.excitingvideo.exception.NextRewardInfoException;
import com.ss.android.excitingvideo.model.SdkAbTestParams;
import com.ss.android.excitingvideo.model.VideoAd;
import com.ss.android.excitingvideo.model.VideoCacheModel;
import com.ss.android.excitingvideo.morereward.INextRewardListener;
import com.ss.android.excitingvideo.reward.strategy.AbsNextRewardInfoStrategy;
import com.ss.android.excitingvideo.reward.strategy.AdSideLedOneStageStrategy;
import com.ss.android.excitingvideo.reward.strategy.HostSideLedOneStageStrategy;
import com.ss.android.excitingvideo.reward.strategy.PreloadNGStrategy;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.18nJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21431818nJ {
    public static final /* synthetic */ int LIZ = 0;

    public static AbsNextRewardInfoStrategy LIZ(AdJs2NativeParams nativeParams, VideoCacheModel videoCacheModel) throws NumberFormatException {
        Boolean boolValueOf;
        SdkAbTestParams sdkAbTestParams;
        SdkAbTestParams sdkAbTestParams2;
        Intrinsics.checkNotNullParameter(videoCacheModel, "videoCacheModel");
        Intrinsics.checkNotNullParameter(nativeParams, "nativeParams");
        INextRewardListener nextRewardListener = videoCacheModel.getNextRewardListener();
        if (nextRewardListener != null) {
            C21433118nW c21433118nWLIZJ = C21432218nN.LIZJ(nativeParams);
            if (c21433118nWLIZJ != null) {
                INextRewardListener.RequestParams requestParamsLIZIZ = C21432218nN.LIZIZ(nativeParams);
                if (requestParamsLIZIZ != null) {
                    final C21431718nI c21431718nI = new C21431718nI(videoCacheModel, nextRewardListener, c21433118nWLIZJ, requestParamsLIZIZ);
                    C18P7 c18p7ProvideOneStageAbility = nextRewardListener.provideOneStageAbility();
                    VideoAd videoAd = videoCacheModel.getVideoAd();
                    Boolean boolValueOf2 = null;
                    if (videoAd != null && (sdkAbTestParams2 = videoAd.getSdkAbTestParams()) != null) {
                        boolValueOf = Boolean.valueOf(sdkAbTestParams2.LJIJ());
                    } else {
                        boolValueOf = null;
                    }
                    VideoAd videoAd2 = videoCacheModel.getVideoAd();
                    if (videoAd2 != null && (sdkAbTestParams = videoAd2.getSdkAbTestParams()) != null) {
                        boolValueOf2 = Boolean.valueOf(sdkAbTestParams.LJIIZILJ());
                    }
                    if (c18p7ProvideOneStageAbility != null && Intrinsics.areEqual(boolValueOf2, Boolean.TRUE)) {
                        C0LSJ c0lsjLIZIZ = c18p7ProvideOneStageAbility.LIZIZ();
                        if (c0lsjLIZIZ.LIZIZ) {
                            return new HostSideLedOneStageStrategy(c21431718nI, c18p7ProvideOneStageAbility, c0lsjLIZIZ);
                        }
                        return new AdSideLedOneStageStrategy(c21431718nI, c18p7ProvideOneStageAbility);
                    }
                    if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                        return new PreloadNGStrategy(c21431718nI);
                    }
                    return new AbsNextRewardInfoStrategy(c21431718nI) { // from class: X.18nK
                        @Override // com.ss.android.excitingvideo.reward.strategy.AbsNextRewardInfoStrategy
                        public final Object LJ(Continuation<? super INextRewardListener.ResultParams> continuation) {
                            return LJFF((ContinuationImpl) continuation);
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(c21431718nI);
                            Intrinsics.checkNotNullParameter(c21431718nI, "config");
                        }

                        @Override // com.ss.android.excitingvideo.reward.strategy.AbsNextRewardInfoStrategy
                        public final void LIZ(INextRewardListener.ResultParams result) throws JSONException {
                            Intrinsics.checkNotNullParameter(result, "result");
                            super.LIZ(result);
                            BDARSettingsModel settings = BDARSettingsManager.INSTANCE.getSettings();
                            if (settings != null && settings.LJII()) {
                                C21431718nI c21431718nI2 = this.LIZ;
                                C21432618nR c21432618nR = c21431718nI2.LIZJ.LJIILJJIL;
                                if (c21432618nR != null) {
                                    c21432618nR.LIZ(c21431718nI2.LIZ);
                                }
                            }
                        }
                    };
                }
                throw new NextRewardInfoException.NullableCheckException("requestParams");
            }
            throw new NextRewardInfoException.NullableCheckException("rewardMoreParams");
        }
        throw new NextRewardInfoException.NullableCheckException("nextRewardInfoListener");
    }
}
