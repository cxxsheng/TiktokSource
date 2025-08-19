package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.property.ABToolsCompileParamStrategyImpr;
import com.ss.android.ugc.aweme.property.bytebench.VideoQualityStrategy;
import com.ss.android.ugc.aweme.videoquality.meta.VideoQualityCompileParam;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0TfN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C756620TfN {
    /* JADX WARN: Multi-variable type inference failed */
    public static VideoQualityCompileParam LIZ() {
        VideoQualityStrategy videoQualityStrategy;
        T tVideoQualityCompileParam;
        if (!ABToolsCompileParamStrategyImpr.LIZ()) {
            return null;
        }
        try {
            InterfaceC1778310wGg interfaceC1778310wGgLIZ = C1787420wVN.LIZJ().LIZ();
            if (interfaceC1778310wGgLIZ != null) {
                videoQualityStrategy = (VideoQualityStrategy) interfaceC1778310wGgLIZ.LIZLLL(VideoQualityStrategy.class);
            } else {
                videoQualityStrategy = null;
            }
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                if (videoQualityStrategy != null) {
                    tVideoQualityCompileParam = videoQualityStrategy.videoQualityCompileParam();
                } else {
                    tVideoQualityCompileParam = 0;
                }
                callResult.value = tVideoQualityCompileParam;
            }
            String str = (String) callScope.getCallResult().value;
            C756600TfL.LIZ(O.C("DynamicCompileParam config from ByteBench ", str));
            if (str == null || str.length() == 0 || StringsKt__StringsKt.isBlank(StringsKt__StringsKt.trim(str, '\"'))) {
                return null;
            }
            return (VideoQualityCompileParam) C2325508x8.LIZ(str, VideoQualityCompileParam.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid11.met3.vid162", "gviquacom4par", "java/lang/Exception", ProfileManager.VERSION);
            C756600TfL.LIZJ(O.C("getVideoQualityCompileParam error: ", e.getMessage()));
            return null;
        }
    }
}
