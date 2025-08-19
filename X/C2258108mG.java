package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08mG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2258108mG extends FrameLayout implements InterfaceC1156830g6I {
    public final String a;
    public final String b;
    public final DmtStatusView c;
    public View.OnClickListener d;

    @Override // X.InterfaceC1156830g6I
    public ViewGroup getView() {
        return this;
    }

    @Override // X.InterfaceC1156830g6I
    public void setOnCloseClickListener(View.OnClickListener onClickListener) {
    }

    @Override // X.InterfaceC1156830g6I
    public final void showCloseBtn() {
    }

    @Override // X.InterfaceC1156830g6I
    public final void showLoadingView() {
        DmtStatusView dmtStatusView = this.c;
        if (dmtStatusView != null) {
            dmtStatusView.showLoading();
        }
    }

    @Override // X.InterfaceC1156830g6I
    public final void dismissLoadingView() {
        DmtStatusView dmtStatusView = this.c;
        if (dmtStatusView != null) {
            dmtStatusView.reset();
        }
        DmtStatusView dmtStatusView2 = this.c;
        if (dmtStatusView2 != null) {
            dmtStatusView2.setVisibility(8);
        }
    }

    @Override // X.InterfaceC1156830g6I
    public final void dismissRetryView() {
        DmtStatusView dmtStatusView = this.c;
        if (dmtStatusView != null) {
            dmtStatusView.reset();
        }
        DmtStatusView dmtStatusView2 = this.c;
        if (dmtStatusView2 != null) {
            dmtStatusView2.setVisibility(8);
        }
    }

    @Override // X.InterfaceC1156830g6I
    public final boolean isShowLoadingView() {
        DmtStatusView dmtStatusView;
        DmtStatusView dmtStatusView2 = this.c;
        if (dmtStatusView2 != null && dmtStatusView2.getVisibility() == 0 && (dmtStatusView = this.c) != null && dmtStatusView.isLoading()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1156830g6I
    public final boolean isShowRetryView() {
        DmtStatusView dmtStatusView;
        DmtStatusView dmtStatusView2 = this.c;
        if (dmtStatusView2 != null && dmtStatusView2.getVisibility() == 0 && (dmtStatusView = this.c) != null && dmtStatusView.isShowingError()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1156830g6I
    public final void showRetryView() {
        TrackerAttributionWrapper.LIZLLL(this.a, "com.ss.android.ugc.aweme.luckycat.ui.LuckyCatStatusView", "com.ss.android.ugc.aweme.luckycat.ui.LuckyCatStatusView", "showRetryView", "()V", "0");
        DmtStatusView dmtStatusView = this.c;
        if (dmtStatusView != null) {
            dmtStatusView.showError();
        }
    }

    @Override // X.InterfaceC1156830g6I
    public void setOnRetryClickListener(View.OnClickListener onClickListener) {
        this.d = onClickListener;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lu.ui.LuckyCatStatusView", "com_ss_android_ugc_aweme_luckycat_ui_LuckyCatStatusView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2258108mG(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = "luckycat_status_view_error_show";
        this.b = "luckycat_status_view_retry_click";
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d14d9, this);
        DmtStatusView dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.uje);
        this.c = dmtStatusView;
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(context);
        DmtDefaultStatus dmtDefaultStatus = builder.LIZ;
        dmtDefaultStatus.LJIIL = R.color.TextReverse;
        dmtDefaultStatus.LJIJJ = true;
        builder.LIZLLL(R.drawable.__res_0x7f0840ac);
        builder.title(R.string.__res_0x7f11b48d);
        builder.desc(R.string.__res_0x7f11b489);
        builder.button(ButtonStyle.BORDER, R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(this, 3089));
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        if (dmtStatusView != null) {
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(context);
            builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusBuild);
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
            dmtStatusView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f06245d));
            dmtStatusView.onColorModeChange(0);
        }
    }
}
