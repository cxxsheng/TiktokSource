package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.o.c2feed.core.nita.NitaHelper;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedConfig;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedExtraConfig;
import defpackage.v2;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O8h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public class C618680O8h extends AbstractC2287641EZj implements InterfaceC2287851Ea4 {
    public final CopyOnWriteArraySet<InterfaceC618670O8g> d;
    public DoubleColorBallAnimationView e;
    public TextView f;
    public C2FeedConfig g;

    @Override // X.AbstractC2287641EZj, X.InterfaceC2287771EZw
    public void LIZ(float f, int i, int i2, boolean z, int i3) {
    }

    @Override // X.AbstractC2287641EZj, X.InterfaceC2287771EZw
    public final boolean LJ() {
        return false;
    }

    @Override // X.AbstractC2287641EZj, X.InterfaceC2287771EZw
    public final void LJIIIIZZ(float f, int i, int i2) {
    }

    @Override // X.AbstractC2287641EZj, X.InterfaceC2287771EZw
    public final void LJIIJ(RefreshLayout refreshLayout, int i, int i2) {
        Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
    }

    @Override // X.AbstractC2287641EZj, X.InterfaceC2287771EZw
    public View getView() {
        return this;
    }

    @Override // X.AbstractC2287641EZj, X.InterfaceC2287771EZw
    public void setPrimaryColors(int... colors) {
        Intrinsics.checkNotNullParameter(colors, "colors");
    }

    public final DoubleColorBallAnimationView getDoubleBall() {
        return this.e;
    }

    public final C2FeedConfig getMConfig() {
        return this.g;
    }

    public final TextView getNoMoreTv() {
        return this.f;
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

    public final void setMConfig(C2FeedConfig c2FeedConfig) {
        this.g = c2FeedConfig;
    }

    public final void setNoMoreTv(TextView textView) {
        this.f = textView;
    }

    public final void LJIIZILJ(InterfaceC618670O8g listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.d.add(listener);
    }

    public final void LJIJI(InterfaceC618670O8g listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.d.remove(listener);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C618680O8h(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = new CopyOnWriteArraySet<>();
        LJIJ(context);
    }

    @Override // X.AbstractC2287641EZj, X.InterfaceC2287851Ea4
    public final boolean LIZIZ(boolean z) {
        C2FeedExtraConfig extraConfig;
        if (z) {
            DoubleColorBallAnimationView doubleColorBallAnimationView = this.e;
            if (doubleColorBallAnimationView != null) {
                doubleColorBallAnimationView.setVisibility(8);
            }
            TextView textView = this.f;
            if (textView != null) {
                textView.setVisibility(0);
            }
        } else {
            C2FeedConfig c2FeedConfig = this.g;
            if (c2FeedConfig != null && (extraConfig = c2FeedConfig.getExtraConfig()) != null && extraConfig.LIZIZ) {
                DoubleColorBallAnimationView doubleColorBallAnimationView2 = this.e;
                if (doubleColorBallAnimationView2 != null) {
                    doubleColorBallAnimationView2.setVisibility(0);
                }
                TextView textView2 = this.f;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                    return z;
                }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.c2.co.def3.DefaultFooter", "com_ss_android_ugc_aweme_o_c2feed_core_defaultimpl_DefaultFooter_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIJ(Context context) throws Throwable {
        boolean z;
        C2FeedConfig c2FeedConfig = this.g;
        if (c2FeedConfig != null && c2FeedConfig.LJJLIIIJJI) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            addView(NitaHelper.LIZ(context, R.layout.__res_0x7f0d05fd, this));
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d05fd, this, true);
        }
        this.e = (DoubleColorBallAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.cxp);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.cxq);
        this.f = textView;
        C2FeedConfig c2FeedConfig2 = this.g;
        if (c2FeedConfig2 != null) {
            if (c2FeedConfig2.LJII != -1) {
                if (textView != null) {
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), c2FeedConfig2.LJII));
                }
            } else if (c2FeedConfig2.LJIIJJI) {
                if (textView != null) {
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060198));
                }
            } else if (textView != null) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060097));
            }
            TextView textView2 = this.f;
            if (textView2 != null) {
                textView2.setText(c2FeedConfig2.LJIIIIZZ);
            }
            TextView textView3 = this.f;
            if (textView3 != null) {
                textView3.setTextSize(c2FeedConfig2.LJIIIZ);
            }
        }
        this.b = C2287831Ea2.LIZJ;
    }

    @Override // X.AbstractC2287641EZj, X.InterfaceC2287771EZw
    public final int LJIILL(SmartRefreshLayout refreshLayout, boolean z) {
        Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.e;
        if (doubleColorBallAnimationView != null) {
            doubleColorBallAnimationView.stopAnimate();
            return 0;
        }
        return 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C618680O8h(Context context, C2FeedConfig config) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        this.d = new CopyOnWriteArraySet<>();
        this.g = config;
        LJIJ(context);
    }

    @Override // X.AbstractC2287641EZj, X.InterfaceC2287771EZw
    public final void LJIILIIL(RefreshLayout refreshLayout, int i, int i2) {
        Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.e;
        if (doubleColorBallAnimationView != null) {
            doubleColorBallAnimationView.startAnimate();
        }
    }

    @Override // X.AbstractC2287641EZj, X.InterfaceC2287771EZw
    public final void LJIILJJIL(C2287631EZi kernel, int i, int i2) {
        Intrinsics.checkNotNullParameter(kernel, "kernel");
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.e;
        if (doubleColorBallAnimationView != null) {
            doubleColorBallAnimationView.stopAnimate();
        }
    }

    @Override // X.AbstractC2287641EZj, X.InterfaceC2287841Ea3
    public void LJIILLIIL(RefreshLayout refreshLayout, RefreshState oldState, RefreshState newState) {
        Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
        Intrinsics.checkNotNullParameter(oldState, "oldState");
        Intrinsics.checkNotNullParameter(newState, "newState");
        Iterator<InterfaceC618670O8g> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().LIZ(refreshLayout, oldState, newState);
        }
    }
}
