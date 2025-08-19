package X;

import Y.ACListenerS50S0100000_13;
import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.tab.framework.common.SocialTabStatus;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0Lc5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C550740Lc5 implements C1D1E {
    public final C2253121D0p LIZ;
    public final DmtStatusView LIZIZ;

    @Override // X.C1D1E
    public final View getView() {
        return this.LIZIZ;
    }

    public C550740Lc5(C2253121D0p socialTabContext) {
        Intrinsics.checkNotNullParameter(socialTabContext, "socialTabContext");
        this.LIZ = socialTabContext;
        DmtStatusView dmtStatusView = new DmtStatusView(socialTabContext.LJIIIZ);
        this.LIZIZ = dmtStatusView;
        Context context = socialTabContext.LJIIIZ;
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(context);
        Intrinsics.checkNotNullExpressionValue(builderCreateDefaultBuilder, "createDefaultBuilder(...)");
        try {
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d356d, (ViewGroup) null);
            builderCreateDefaultBuilder.setEmptyView(LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d356c, (ViewGroup) null));
            builderCreateDefaultBuilder.setErrorView(viewInflate);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS50S0100000_13(this, 90));
            builderCreateDefaultBuilder.LJIIJ(new FrameLayout.LayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, CameraPositionSearchWaitTime.DEFAULT, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.tab.fra1.fac.DefaultSocialTabStatusView", "<i", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere();
        }
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
    }

    @Override // X.C1D1E
    public final void LIZ(SocialTabStatus socialTabStatus, C2253121D0p socialTabContext) {
        Intrinsics.checkNotNullParameter(socialTabStatus, "socialTabStatus");
        Intrinsics.checkNotNullParameter(socialTabContext, "socialTabContext");
        switch (C1D15.LIZ[socialTabStatus.ordinal()]) {
            case 1:
                this.LIZIZ.showLoading();
                return;
            case 2:
                this.LIZIZ.showEmpty();
                return;
            case 3:
                this.LIZIZ.showError();
                return;
            case 4:
            case 5:
            case 6:
            case 7:
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
