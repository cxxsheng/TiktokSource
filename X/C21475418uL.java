package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.excitingvideo.model.SdkAbTestParams;
import com.ss.android.excitingvideo.model.VideoAd;
import com.ss.android.excitingvideo.monitor.MonitorParams;
import com.ss.android.excitingvideo.utils.RewardLogUtils;
import com.ss.android.excitingvideo.utils.extensions.ExtensionsKt;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.model.IVideoModel;
import com.ss.ttvideoengine.selector.strategy.IGearStrategyListener;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18uL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21475418uL {
    @JvmStatic
    public static final boolean LIZ(VideoAd videoAd) {
        String videoModel;
        SdkAbTestParams sdkAbTestParams;
        C283570AxE<Boolean> c283570AxELJFF;
        if (videoAd == null || (videoModel = videoAd.getVideoModel()) == null || videoModel.length() <= 0 || (sdkAbTestParams = videoAd.getSdkAbTestParams()) == null || (c283570AxELJFF = sdkAbTestParams.LJFF()) == null) {
            return false;
        }
        return Intrinsics.areEqual(ExtensionsKt.getValue(c283570AxELJFF, videoAd), Boolean.TRUE);
    }

    @JvmStatic
    public static final void LIZIZ(TTVideoEngine tTVideoEngine, final VideoAd videoAd) {
        if (LIZ(videoAd) && tTVideoEngine != null) {
            tTVideoEngine.setIntOption(BalanceExecutionNormalLow.ID, 1);
            tTVideoEngine.setIntOption(583, 1);
            tTVideoEngine.setGearStrategyListener(new IGearStrategyListener() { // from class: X.0IQ3
                @Override // com.ss.ttvideoengine.selector.strategy.IGearStrategyListener
                public final /* synthetic */ void LIZIZ(IVideoModel iVideoModel, Map map, int i, Object obj) {
                    IGearStrategyListener.CC.$default$onBeforeSelect(this, iVideoModel, map, i, obj);
                }

                @Override // com.ss.ttvideoengine.selector.strategy.IGearStrategyListener
                public final /* synthetic */ Map selectBitrate(IVideoModel iVideoModel, Map map, int i) {
                    return IGearStrategyListener.CC.$default$selectBitrate(this, iVideoModel, map, i);
                }

                @Override // com.ss.ttvideoengine.selector.strategy.IGearStrategyListener
                public final void LIZ(IVideoModel iVideoModel, Map<String, String> map, int i, Object obj) {
                    MonitorParams monitorParams;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("VideoBitRateSelectManager onAfterSelect() called with: videoModel = ");
                    sb.append(iVideoModel);
                    sb.append(", result = ");
                    sb.append(map);
                    sb.append(", selectType = ");
                    sb.append(i);
                    sb.append(", userData = ");
                    sb.append(obj);
                    RewardLogUtils.debug(StringBuilderCache.release(sb));
                    VideoAd videoAd2 = videoAd;
                    if (videoAd2 != null && (monitorParams = videoAd2.getMonitorParams()) != null) {
                        monitorParams.setBitRateResult(map);
                    }
                }
            }, null);
        }
    }
}
