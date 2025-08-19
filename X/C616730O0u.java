package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O0u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public class C616730O0u extends AbstractC2287641EZj implements InterfaceC2287851Ea4 {
    public final int d;
    public DoubleColorBallAnimationView e;
    public DuxTextView f;
    public DuxTextView g;

    @Override // X.AbstractC2287641EZj, X.InterfaceC2287771EZw
    public final boolean LJ() {
        return false;
    }

    @Override // X.AbstractC2287641EZj, X.InterfaceC2287771EZw
    public final int LJIILL(SmartRefreshLayout refreshLayout, boolean z) {
        Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
        return 0;
    }

    public int LJIIZILJ() {
        return R.layout.__res_0x7f0d05ff;
    }

    @Override // X.AbstractC2287641EZj, X.InterfaceC2287771EZw
    public View getView() {
        return this;
    }

    public final DoubleColorBallAnimationView getDoubleBall() {
        return this.e;
    }

    public final DuxTextView getTvLoadMore() {
        return this.f;
    }

    public final DuxTextView getTvNoMore() {
        return this.g;
    }

    public final int getUiMode() {
        return this.d;
    }

    @Override // X.AbstractC2287641EZj, X.InterfaceC2287771EZw
    public C2287831Ea2 getSpinnerStyle() {
        C2287831Ea2 Translate = C2287831Ea2.LIZJ;
        Intrinsics.checkNotNullExpressionValue(Translate, "Translate");
        return Translate;
    }

    public final void setDoubleBall(DoubleColorBallAnimationView doubleColorBallAnimationView) {
        this.e = doubleColorBallAnimationView;
    }

    public final void setTvLoadMore(DuxTextView duxTextView) {
        this.f = duxTextView;
    }

    public final void setTvNoMore(DuxTextView duxTextView) {
        this.g = duxTextView;
    }

    @Override // X.AbstractC2287641EZj, X.InterfaceC2287851Ea4
    public final boolean LIZIZ(boolean z) {
        if (z) {
            DoubleColorBallAnimationView doubleColorBallAnimationView = this.e;
            if (doubleColorBallAnimationView != null) {
                doubleColorBallAnimationView.setVisibility(8);
            }
            DuxTextView duxTextView = this.f;
            if (duxTextView != null) {
                duxTextView.setVisibility(8);
            }
            DuxTextView duxTextView2 = this.g;
            if (duxTextView2 != null) {
                duxTextView2.setVisibility(0);
            }
        } else {
            DoubleColorBallAnimationView doubleColorBallAnimationView2 = this.e;
            if (doubleColorBallAnimationView2 != null) {
                doubleColorBallAnimationView2.setVisibility(0);
            }
            DuxTextView duxTextView3 = this.f;
            if (duxTextView3 != null) {
                duxTextView3.setVisibility(0);
            }
            DuxTextView duxTextView4 = this.g;
            if (duxTextView4 != null) {
                duxTextView4.setVisibility(8);
                return z;
            }
        }
        return z;
    }

    @Override // X.AbstractC2287641EZj, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.ui.C2FeedTextCardFooter", "com_ss_android_ugc_aweme_ml_video_ui_C2FeedTextCardFooter_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setUpUiMode(int i) {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextSecondary);
                } else {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextSecondary);
                }
            } else {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060289);
            }
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06028a);
        }
        DuxTextView duxTextView = this.f;
        if (duxTextView != null) {
            duxTextView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        }
        DuxTextView duxTextView2 = this.g;
        if (duxTextView2 != null) {
            duxTextView2.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        }
    }

    @Override // X.AbstractC2287641EZj, X.InterfaceC2287771EZw
    public final void LJIILIIL(RefreshLayout refreshLayout, int i, int i2) {
        Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.e;
        if (doubleColorBallAnimationView != null) {
            doubleColorBallAnimationView.startAnimate();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C616730O0u(Context context, AttributeSet attributeSet, int i) throws Throwable {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = 2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), LJIIZILJ(), this, true);
        this.e = (DoubleColorBallAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fpz);
        this.f = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1t__res_0x7f0ab4f3);
        this.g = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1t__res_0x7f0ab4f4);
        setUpUiMode(2);
    }
}
