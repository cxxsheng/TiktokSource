package X;

import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.CJPayViewExtensionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.bytedance.nita.Nita;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelViewModel;
import com.ss.android.ugc.aweme.feed.detail_page_panel.utils.DetailPagePanelTracker;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0hzL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1229400hzL extends AbstractC2287641EZj implements InterfaceC2287851Ea4 {
    public DuxButton d;
    public DoubleColorBallAnimationView e;
    public View f;
    public final DetailPagePanelParams g;
    public final Aweme h;
    public final String i;
    public final C1072130dtg<Integer> j;

    @Override // X.AbstractC2287641EZj, X.InterfaceC2287771EZw
    public final void LIZ(float f, int i, int i2, boolean z, int i3) {
    }

    @Override // X.AbstractC2287641EZj, X.InterfaceC2287771EZw
    public final boolean LJ() {
        return false;
    }

    @Override // X.AbstractC2287641EZj, X.InterfaceC2287771EZw
    public final void LJIIIIZZ(float f, int i, int i2) {
    }

    @Override // X.AbstractC2287641EZj, X.InterfaceC2287841Ea3
    public final void LJIILLIIL(RefreshLayout refreshLayout, RefreshState oldState, RefreshState newState) {
        Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
        Intrinsics.checkNotNullParameter(oldState, "oldState");
        Intrinsics.checkNotNullParameter(newState, "newState");
    }

    @Override // X.AbstractC2287641EZj, X.InterfaceC2287771EZw
    public View getView() {
        return this;
    }

    @Override // X.AbstractC2287641EZj, X.InterfaceC2287771EZw
    public void setPrimaryColors(int... colors) {
        Intrinsics.checkNotNullParameter(colors, "colors");
    }

    @Override // X.AbstractC2287641EZj, X.InterfaceC2287771EZw
    public C2287831Ea2 getSpinnerStyle() {
        C2287831Ea2 Translate = C2287831Ea2.LIZJ;
        Intrinsics.checkNotNullExpressionValue(Translate, "Translate");
        return Translate;
    }

    @Override // X.AbstractC2287641EZj, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.det4.q.double_column.c2.DPPC2FeedFooter", "com_ss_android_ugc_aweme_feed_detail_page_panel_quick_double_column_c2feed_DPPC2FeedFooter_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.AbstractC2287641EZj, X.InterfaceC2287851Ea4
    public final boolean LIZIZ(boolean z) {
        if (z) {
            DoubleColorBallAnimationView doubleColorBallAnimationView = this.e;
            if (doubleColorBallAnimationView != null) {
                doubleColorBallAnimationView.setVisibility(8);
            }
            View view = this.f;
            if (view != null) {
                view.setVisibility(0);
            }
            if (this.j == null) {
                DuxButton duxButton = this.d;
                if (duxButton != null) {
                    duxButton.setVisibility(0);
                }
            } else {
                DuxButton duxButton2 = this.d;
                if (duxButton2 != null) {
                    duxButton2.setVisibility(8);
                }
            }
            DetailPagePanelTracker.LJIIIZ(this.h);
            C1072130dtg<Integer> c1072130dtg = this.j;
            if (c1072130dtg == null) {
                TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0hzK
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        DetailPagePanelViewModel detailPagePanelViewModelLLIIJI;
                        QArchLiveData<Integer> qArchLiveData;
                        DetailPagePanelParams detailPagePanelParams = this.a.g;
                        if (detailPagePanelParams != null && (detailPagePanelViewModelLLIIJI = detailPagePanelParams.LLIIJI()) != null && (qArchLiveData = detailPagePanelViewModelLLIIJI.r) != null) {
                            qArchLiveData.setValue(Integer.valueOf(this.a.getHeight()));
                        }
                    }
                });
            } else {
                c1072130dtg.setValue(Integer.valueOf(getHeight()));
            }
            setTranslationY(0.0f);
        } else {
            DoubleColorBallAnimationView doubleColorBallAnimationView2 = this.e;
            if (doubleColorBallAnimationView2 != null) {
                doubleColorBallAnimationView2.setVisibility(0);
            }
            View view2 = this.f;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            DuxButton duxButton3 = this.d;
            if (duxButton3 != null) {
                duxButton3.setVisibility(8);
                return z;
            }
        }
        return z;
    }

    public final void LJIIZILJ(Context context) {
        Activity activity;
        View viewLJIIIIZZ;
        String str;
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        ALambdaS851S0100000_20 aLambdaS851S0100000_20 = new ALambdaS851S0100000_20(context, 389);
        if (activity == null) {
            viewLJIIIIZZ = (View) aLambdaS851S0100000_20.invoke();
        } else {
            Nita.INSTANCE.getClass();
            viewLJIIIIZZ = Nita.LJIIIIZZ(R.layout.__res_0x7f0d0830, activity, "dpp_c2feed_footer_view", aLambdaS851S0100000_20);
        }
        addView(viewLJIIIIZZ, new RelativeLayout.LayoutParams(-1, -2));
        this.d = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIIIIZZ, R.id.gf2);
        this.e = (DoubleColorBallAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIIIIZZ, R.id.ggn);
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIIIIZZ, R.id.ggq);
        DuxButton duxButton = this.d;
        if (duxButton != null) {
            String str2 = this.i;
            if (Intrinsics.areEqual(str2, "homepage_follow")) {
                str = "回到关注页";
            } else if (Intrinsics.areEqual(str2, "homepage_hot")) {
                str = "回到推荐页";
            } else {
                str = "回到上一页";
            }
            duxButton.setText(str);
        }
        DuxButton duxButton2 = this.d;
        if (duxButton2 != null) {
            CJPayViewExtensionsKt.setDebouncingOnClickListener(duxButton2, new ALambdaS910S0100000_26(this, 140));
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
    public C1229400hzL(Context context, DetailPagePanelParams params) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        this.g = params;
        this.h = params.getAweme();
        this.i = params.getEventType();
        LJIIZILJ(context);
    }

    @Override // X.AbstractC2287641EZj, X.InterfaceC2287771EZw
    public final void LJIIJ(RefreshLayout refreshLayout, int i, int i2) {
        Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.e;
        if (doubleColorBallAnimationView != null) {
            doubleColorBallAnimationView.stopAnimate();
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

    @Override // X.AbstractC2287641EZj, X.InterfaceC2287771EZw
    public final void LJIILJJIL(C2287631EZi kernel, int i, int i2) {
        Intrinsics.checkNotNullParameter(kernel, "kernel");
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.e;
        if (doubleColorBallAnimationView != null) {
            doubleColorBallAnimationView.stopAnimate();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1229400hzL(Context context, Aweme aweme, String str, C1072130dtg<Integer> photoPageFooterHeight) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(photoPageFooterHeight, "photoPageFooterHeight");
        this.h = aweme;
        this.i = str;
        this.j = photoPageFooterHeight;
        LJIIZILJ(context);
    }
}
