package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.mall.widget.MallDoubleColorBallAnimationView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NG0, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NG0 extends FrameLayout implements InterfaceC564930Lyy {
    public final MallDoubleColorBallAnimationView a;

    @Override // X.InterfaceC2287771EZw
    public final boolean LJ() {
        return false;
    }

    @Override // X.InterfaceC2287771EZw
    public final void LJIIIIZZ(float f, int i, int i2) {
    }

    @Override // X.InterfaceC2287771EZw
    public final void LJIIJ(RefreshLayout refreshLayout, int i, int i2) {
        Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
    }

    @Override // X.InterfaceC2287771EZw
    public final void LJIILJJIL(C2287631EZi kernel, int i, int i2) {
        Intrinsics.checkNotNullParameter(kernel, "kernel");
    }

    @Override // X.InterfaceC2287841Ea3
    public final void LJIILLIIL(RefreshLayout refreshLayout, RefreshState oldState, RefreshState newState) {
        Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
        Intrinsics.checkNotNullParameter(oldState, "oldState");
        Intrinsics.checkNotNullParameter(newState, "newState");
    }

    @Override // X.InterfaceC2287771EZw
    public View getView() {
        return this;
    }

    @Override // X.InterfaceC2287771EZw
    public void setPrimaryColors(int... colors) {
        Intrinsics.checkNotNullParameter(colors, "colors");
    }

    @Override // X.InterfaceC2287771EZw
    public C2287831Ea2 getSpinnerStyle() {
        C2287831Ea2 Translate = C2287831Ea2.LIZJ;
        Intrinsics.checkNotNullExpressionValue(Translate, "Translate");
        return Translate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0NG0(Context context) throws Throwable {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0780, this, true);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            this.a = (MallDoubleColorBallAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.egi);
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.v.MallRefreshHeaderView", "com_ss_android_ugc_aweme_commerce_sdk_mall_view_MallRefreshHeaderView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC2287771EZw
    public final int LJIILL(SmartRefreshLayout refreshLayout, boolean z) {
        Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
        MallDoubleColorBallAnimationView mallDoubleColorBallAnimationView = this.a;
        if (mallDoubleColorBallAnimationView != null) {
            mallDoubleColorBallAnimationView.o = false;
            mallDoubleColorBallAnimationView.f7192m = false;
            mallDoubleColorBallAnimationView.k = 0.0f;
            return 10;
        }
        return 10;
    }

    @Override // X.InterfaceC2287771EZw
    public final void LJIILIIL(RefreshLayout refreshLayout, int i, int i2) {
        Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
        MallDoubleColorBallAnimationView mallDoubleColorBallAnimationView = this.a;
        if (mallDoubleColorBallAnimationView != null) {
            mallDoubleColorBallAnimationView.LIZ();
            mallDoubleColorBallAnimationView.o = true;
            mallDoubleColorBallAnimationView.l = true;
            mallDoubleColorBallAnimationView.postInvalidate();
        }
    }

    @Override // X.InterfaceC2287771EZw
    public final void LIZ(float f, int i, int i2, boolean z, int i3) {
        MallDoubleColorBallAnimationView mallDoubleColorBallAnimationView;
        if (z && (mallDoubleColorBallAnimationView = this.a) != null) {
            mallDoubleColorBallAnimationView.setProgress(f);
        }
    }
}
