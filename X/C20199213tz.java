package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.OfflineModeExperiment;
import com.ss.android.ugc.aweme.experiment.OfflineModeLiteExp;
import com.ss.android.ugc.aweme.experiment.OfflineModePeerExperiment;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.player.ab.PlayerTypeAbConfig;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ttvideoengine.TTVideoEngine;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13tz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20199213tz extends C852090XOa {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, kotlin.Unit] */
    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final boolean LJIJJ() {
        boolean z = false;
        if (C20058113Tk.LJIIIZ()) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                if (!OfflineModeExperiment.LIZ()) {
                    OfflineModePeerExperiment.LIZ();
                }
                OfflineModeExperiment.LIZJ();
                if (OfflineModeExperiment.LIZ() || OfflineModePeerExperiment.LIZ()) {
                    z = true;
                }
                callResult.value = Boolean.valueOf(z);
            }
            return ((Boolean) callScope.getCallResult().value).booleanValue();
        }
        CallScope callScope2 = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope2.getHasMatched()) {
            CallResult callResult2 = callScope2.getCallResult();
            if (!OfflineModeExperiment.LIZ()) {
                OfflineModePeerExperiment.LIZ();
            }
            OfflineModeExperiment.LIZJ();
            callResult2.value = Unit.INSTANCE;
        }
        callScope2.getCallResult();
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17, types: [T, java.lang.Boolean] */
    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIL() {
        super.LJJIL();
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        boolean zBooleanValue = ((Boolean) callScope.getCallResult().value).booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayerUtils.isStrategyCenterRunning = ");
        PlayerTypeAbConfig playerTypeAbConfig = C20058113Tk.LIZ;
        sb.append(TTVideoEngine.isStrategyCenterRunning());
        sb.append("PlayerUtils.isPreloadV3Enabled = ");
        sb.append(C20058113Tk.LJIIIZ());
        sb.append(", OfflineModeExperiment=");
        sb.append(OfflineModeExperiment.LIZ());
        sb.append(", OfflineModePeerExperiment=");
        sb.append(OfflineModePeerExperiment.LIZ());
        sb.append("， isDouyinLite = ");
        sb.append(zBooleanValue);
        sb.append("， OfflineModeLiteExp.enable=");
        sb.append(OfflineModeLiteExp.LIZ());
        CrashlyticsWrapper.log(4, "SlideSettingPageFragment", StringBuilderCache.release(sb));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20199213tz(C849860XFl sContext) {
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
    }

    @Override // X.C852090XOa
    public final void LJJJLL(InterfaceC828980WXd<C0XF7> interfaceC828980WXd, C0XF7 c0xf7) {
        WeakReference weakReference = new WeakReference(this.a.LIZ.getContext());
        OfflineReportEvent.LJJJZ = "personal_center";
        PthreadTimer pthreadTimer = C20187213s3.LIZ;
        Intrinsics.checkNotNull(weakReference);
        C20187213s3.LJIIIIZZ(weakReference);
        C0WDY.LIZ(false);
    }
}
