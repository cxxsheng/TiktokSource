package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model.TagDesc;
import com.bytedance.locallife.aweme.groupon.guesslike.contain.SaasFooterData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0boC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C991850boC extends AbstractC2287641EZj implements InterfaceC2287851Ea4 {
    public static final /* synthetic */ int l = 0;
    public DoubleColorBallAnimationView d;
    public TextView e;
    public TextView f;
    public View g;
    public boolean h;
    public SaasFooterData i;
    public Runnable j;
    public boolean k;

    @Override // X.AbstractC2287641EZj, X.InterfaceC2287771EZw
    public final boolean LJ() {
        return false;
    }

    @Override // X.AbstractC2287641EZj, X.InterfaceC2287771EZw
    public final int LJIILL(SmartRefreshLayout refreshLayout, boolean z) {
        Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
        return CameraPositionSearchWaitTime.DEFAULT;
    }

    @Override // X.AbstractC2287641EZj, X.InterfaceC2287771EZw
    public View getView() {
        return this;
    }

    public final Runnable getListenerTask() {
        return this.j;
    }

    @Override // X.AbstractC2287641EZj, X.InterfaceC2287771EZw
    public C2287831Ea2 getSpinnerStyle() {
        C2287831Ea2 Translate = C2287831Ea2.LIZJ;
        Intrinsics.checkNotNullExpressionValue(Translate, "Translate");
        return Translate;
    }

    public final void setListenerTask(Runnable runnable) {
        this.j = runnable;
    }

    public final void setLoading(boolean z) {
        this.k = z;
    }

    private final void setLoadingText(String str) {
        TextView textView = this.e;
        if (textView != null) {
            textView.setText(str);
        }
    }

    private final void setNoMoreText(String str) {
        TextView textView = this.f;
        if (textView != null) {
            textView.setText(str);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C991850boC(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = C2287831Ea2.LIZJ;
    }

    public final void LJIIZILJ(SaasFooterData footerData) {
        Intrinsics.checkNotNullParameter(footerData, "footerData");
        this.i = footerData;
        String pullUpText = footerData.getPullUpText();
        if (pullUpText != null) {
            setLoadingText(pullUpText);
        }
        String noMoreText = footerData.getNoMoreText();
        if (noMoreText != null) {
            setNoMoreText(noMoreText);
        }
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
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.gue.v.fee279.GuessLikeFeedFooter", "com_bytedance_locallife_aweme_groupon_guesslike_view_feedlist_GuessLikeFeedFooter_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.AbstractC2287641EZj, X.InterfaceC2287851Ea4
    public final boolean LIZIZ(boolean z) {
        C962920b3X noMoreBottomBar;
        List<TagDesc> listLIZ;
        if (z) {
            TextView textView = this.e;
            if (textView != null) {
                C996820bwD.LJFF(textView);
            }
            DoubleColorBallAnimationView doubleColorBallAnimationView = this.d;
            if (doubleColorBallAnimationView != null) {
                C996820bwD.LJFF(doubleColorBallAnimationView);
            }
            SaasFooterData saasFooterData = this.i;
            if (saasFooterData != null && (noMoreBottomBar = saasFooterData.getNoMoreBottomBar()) != null && (listLIZ = noMoreBottomBar.LIZ()) != null && (!listLIZ.isEmpty())) {
                TextView textView2 = this.f;
                if (textView2 != null) {
                    C996820bwD.LJFF(textView2);
                }
            } else {
                TextView textView3 = this.f;
                if (textView3 != null) {
                    C996820bwD.LJI(textView3);
                    return z;
                }
            }
        } else {
            DoubleColorBallAnimationView doubleColorBallAnimationView2 = this.d;
            if (doubleColorBallAnimationView2 != null) {
                doubleColorBallAnimationView2.setVisibility(0);
            }
            TextView textView4 = this.e;
            if (textView4 != null) {
                textView4.setVisibility(0);
            }
            TextView textView5 = this.f;
            if (textView5 != null) {
                textView5.setVisibility(8);
                return z;
            }
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJ(X.C997570bxQ r5) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r4.h
            if (r0 == 0) goto L5
            return
        L5:
            r3 = 2131563772(0x7f0d14fc, float:1.875301E38)
            r2 = 1
            if (r5 == 0) goto L1a
            android.content.Context r1 = r4.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            android.view.View r1 = r5.LJI(r1, r3, r4)
            if (r1 != 0) goto L26
        L1a:
            android.content.Context r0 = r4.getContext()
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r0, r3, r4, r2)
        L26:
            r0 = 2131378371(0x7f0a40c3, float:1.8376973E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            r4.g = r0
            r0 = 2131372340(0x7f0a2934, float:1.836474E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            com.bytedance.dux.drawable.DoubleColorBallAnimationView r0 = (com.bytedance.dux.drawable.DoubleColorBallAnimationView) r0
            r4.d = r0
            r0 = 2131409598(0x7f0ababe, float:1.8440308E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r4.e = r0
            r0 = 2131409599(0x7f0ababf, float:1.844031E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r4.f = r0
            r4.h = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C991850boC.LJIJ(X.0bxQ):void");
    }

    public final void setContainMargin(List<Float> margin) {
        Intrinsics.checkNotNullParameter(margin, "margin");
        if (margin.size() == 4) {
            int iLIZIZ = DimensUtilKt.LIZIZ(margin.get(0));
            int iLIZIZ2 = DimensUtilKt.LIZIZ(margin.get(1));
            int iLIZIZ3 = DimensUtilKt.LIZIZ(margin.get(2));
            int iLIZIZ4 = DimensUtilKt.LIZIZ(margin.get(3));
            View view = this.g;
            if (view != null) {
                view.setPadding(iLIZIZ4, iLIZIZ, iLIZIZ2, iLIZIZ3);
            }
            View view2 = this.g;
            if (view2 != null) {
                C996820bwD.LIZIZ(view2, DimensUtilKt.LIZIZ(70) + iLIZIZ + iLIZIZ3);
            }
        }
    }

    @Override // X.AbstractC2287641EZj, X.InterfaceC2287771EZw
    public final void LJIILIIL(RefreshLayout refreshLayout, int i, int i2) {
        Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.d;
        if (doubleColorBallAnimationView != null) {
            doubleColorBallAnimationView.startAnimate();
        }
    }

    @Override // X.AbstractC2287641EZj, X.InterfaceC2287841Ea3
    public final void LJIILLIIL(RefreshLayout refreshLayout, RefreshState oldState, RefreshState newState) {
        Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
        Intrinsics.checkNotNullParameter(oldState, "oldState");
        Intrinsics.checkNotNullParameter(newState, "newState");
        super.LJIILLIIL(refreshLayout, oldState, newState);
        if (newState == RefreshState.None) {
            Runnable runnable = this.j;
            if (runnable != null) {
                runnable.run();
            }
            this.j = null;
            this.k = false;
            return;
        }
        if (newState != RefreshState.LoadFinish) {
            return;
        }
        this.k = true;
    }
}
