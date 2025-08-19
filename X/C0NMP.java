package X;

import Y.AUListenerS189S0100000_1;
import android.animation.ValueAnimator;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NMP, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NMP extends FrameLayout implements InterfaceC2287851Ea4 {
    public final ValueAnimator a;
    public final View b;

    @Override // X.InterfaceC2287771EZw
    public final void LIZ(float f, int i, int i2, boolean z, int i3) {
    }

    @Override // X.InterfaceC2287851Ea4
    public final boolean LIZIZ(boolean z) {
        return z;
    }

    @Override // X.InterfaceC2287771EZw
    public final boolean LJ() {
        return false;
    }

    @Override // X.InterfaceC2287771EZw
    public final void LJIIIIZZ(float f, int i, int i2) {
    }

    @Override // X.InterfaceC2287771EZw
    public final void LJIIJ(RefreshLayout p0, int i, int i2) {
        Intrinsics.checkNotNullParameter(p0, "p0");
    }

    @Override // X.InterfaceC2287841Ea3
    public final void LJIILLIIL(RefreshLayout p0, RefreshState p1, RefreshState p2) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p2, "p2");
    }

    @Override // X.InterfaceC2287771EZw
    public void setPrimaryColors(int... p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
    }

    @Override // X.InterfaceC2287771EZw
    public C2287831Ea2 getSpinnerStyle() {
        C2287831Ea2 Translate = C2287831Ea2.LIZJ;
        Intrinsics.checkNotNullExpressionValue(Translate, "Translate");
        return Translate;
    }

    @Override // X.InterfaceC2287771EZw
    public View getView() {
        View root = this.b;
        Intrinsics.checkNotNullExpressionValue(root, "root");
        return root;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0NMP(FragmentActivity context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = ValueAnimator.ofFloat(0.0f, 360.0f);
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2452, this, true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new FrameLayout.LayoutParams(-1, -2));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pla9.queuedialog.DialogLoadingFooter", "com_ss_android_ugc_aweme_dsp_playpage_queuedialog_DialogLoadingFooter_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC2287771EZw
    public final int LJIILL(SmartRefreshLayout p0, boolean z) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.a.cancel();
        this.b.setVisibility(8);
        return CameraPositionSearchWaitTime.DEFAULT;
    }

    @Override // X.InterfaceC2287771EZw
    public final void LJIILIIL(RefreshLayout refreshLayout, int i, int i2) {
        Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
        this.b.setVisibility(0);
        this.a.start();
    }

    @Override // X.InterfaceC2287771EZw
    public final void LJIILJJIL(C2287631EZi kernel, int i, int i2) {
        Intrinsics.checkNotNullParameter(kernel, "kernel");
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.px__res_0x7f0a69dd);
        if (imageView != null) {
            ValueAnimator valueAnimator = this.a;
            valueAnimator.addUpdateListener(new AUListenerS189S0100000_1(imageView, 119));
            valueAnimator.setRepeatCount(-1);
            valueAnimator.setRepeatMode(1);
            valueAnimator.setDuration(800L);
        }
    }
}
