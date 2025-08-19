package X;

import android.content.Context;
import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.base.ui.AutoPlayLottieView;
import com.ss.android.ugc.aweme.homepage.tab.ui.CustomRelativeLayout;
import com.ss.android.ugc.aweme.homepage.tab.ui.HomeTopTabItemViewDelegate;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FJ3, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FJ3 extends CustomRelativeLayout implements C1BWL, C1BWY, C1FJL {
    public final HomeTopTabItemViewDelegate q;
    public long r;

    @Override // X.C1BWY
    public long getLastTouchDownTime() {
        return this.r;
    }

    @Override // X.C1BWY
    public C1BVU getTabViewDelegate() {
        return this.q;
    }

    @Override // X.C1BWL
    public final SmartImageView LJIIL() {
        return this.q.n;
    }

    @Override // X.C1BWL
    public View getContentView() {
        return this.q.getContentView();
    }

    @Override // X.C1BWL
    public int getExpectTabWidth() {
        return this.q.getExpectTabWidth();
    }

    @Override // X.C1BWL
    public int getRightAreaWidth() {
        return this.q.getRightAreaWidth();
    }

    @Override // X.C1BWY
    public String getCurrentTabId() {
        String str = this.q.r;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() throws Resources.NotFoundException, NumberFormatException {
        super.onAttachedToWindow();
        HomeTopTabItemViewDelegate homeTopTabItemViewDelegate = this.q;
        AutoPlayLottieView autoPlayLottieView = homeTopTabItemViewDelegate.k;
        if (autoPlayLottieView != null && autoPlayLottieView.isAnimating()) {
            return;
        }
        homeTopTabItemViewDelegate.G = null;
        int i = homeTopTabItemViewDelegate.E;
        if (i != 2 && i != 3) {
            return;
        }
        homeTopTabItemViewDelegate.LJ();
        AutoPlayLottieView autoPlayLottieView2 = homeTopTabItemViewDelegate.l;
        Intrinsics.checkNotNull(autoPlayLottieView2);
        HomeTopTabItemViewDelegate.LJJI(homeTopTabItemViewDelegate, autoPlayLottieView2, homeTopTabItemViewDelegate.LJIJJ(), null, null, 28);
    }

    @Override // X.C1BWY
    public void setLastTouchDownTime(long j) {
        this.r = j;
    }

    @Override // X.C1BWL
    public final int LJIIIIZZ(boolean z) {
        return this.q.LJIIIIZZ(z);
    }

    @Override // com.ss.android.ugc.aweme.homepage.tab.ui.CustomRelativeLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.tab.ui.HomeTopTabItemViewNew", "com_ss_android_ugc_aweme_homepage_tab_ui_HomeTopTabItemViewNew_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1FJ3(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        if (C1FJ4.LIZ.W3()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d1578, this, true, -1), R.id._3g2_res_0x7f0abf72);
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.ss.android.ugc.aweme.homepage.tab.ui.CustomRelativeLayout.LayoutParams");
            C1CS3 c1cs3 = (C1CS3) layoutParams;
            c1cs3.LIZ(14, 0);
            c1cs3.LIZ(9, 0);
            c1cs3.LIZ(11, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, c1cs3);
        } else {
            C2234501CQz.LIZJ(context, R.layout.__res_0x7f0d1578, this);
        }
        setAllowChildHorizontalBeyond(true);
        setIgnoreAlignMarginForLeftRightOf(true);
        this.q = new HomeTopTabItemViewDelegate(this, this);
    }

    @Override // X.C1FJL
    public final C1CS3 LJ(int i, DuxBadgeView badgeView) {
        Intrinsics.checkNotNullParameter(badgeView, "badgeView");
        ViewGroup.LayoutParams layoutParams = badgeView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.ss.android.ugc.aweme.homepage.tab.ui.CustomRelativeLayout.LayoutParams");
        C1CS3 c1cs3 = (C1CS3) layoutParams;
        c1cs3.LIZ(6, i);
        c1cs3.LIZ(1, i);
        c1cs3.LIZ(17, i);
        return c1cs3;
    }

    @Override // X.C1FJL
    public final C1CS3 LJIILIIL(SmartImageView rightIcon, int i) {
        C1CS3 c1cs3;
        Intrinsics.checkNotNullParameter(rightIcon, "rightIcon");
        ViewGroup.LayoutParams layoutParams = rightIcon.getLayoutParams();
        if (!(layoutParams instanceof C1CS3) || (c1cs3 = (C1CS3) layoutParams) == null) {
            int i2 = this.q.g;
            c1cs3 = new C1CS3(i2, i2);
        }
        c1cs3.LIZ(6, i);
        c1cs3.LIZ(8, i);
        c1cs3.LIZ(1, i);
        c1cs3.LIZ(17, i);
        c1cs3.setMarginStart(this.q.f);
        c1cs3.setMarginEnd(this.q.LJIIZILJ());
        return c1cs3;
    }

    @Override // X.C1FJL
    public final C1CS3 LJIIJ(DuxBadgeView badgeView, int i, int i2) {
        Intrinsics.checkNotNullParameter(badgeView, "badgeView");
        ViewGroup.LayoutParams layoutParams = badgeView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.ss.android.ugc.aweme.homepage.tab.ui.CustomRelativeLayout.LayoutParams");
        C1CS3 c1cs3 = (C1CS3) layoutParams;
        c1cs3.LIZ(6, i2);
        c1cs3.LIZ(1, i);
        c1cs3.LIZ(17, i);
        return c1cs3;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        int expectTabWidth;
        super.onSizeChanged(i, i2, i3, i4);
        HomeTopTabItemViewDelegate homeTopTabItemViewDelegate = this.q;
        if (i3 != i) {
            if (homeTopTabItemViewDelegate.K && (expectTabWidth = homeTopTabItemViewDelegate.getExpectTabWidth()) > 0 && i != expectTabWidth) {
                C1BTG c1btg = C1BTG.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onSizeChanged ");
                sb.append(homeTopTabItemViewDelegate.r);
                sb.append(" newWidth: ");
                sb.append(i);
                sb.append(", oldw: ");
                sb.append(i3);
                sb.append(", expectWidth: ");
                sb.append(expectTabWidth);
                sb.append(", update tab width again.");
                c1btg.LIZ("HomeTopTabItemView", StringBuilderCache.release(sb));
                homeTopTabItemViewDelegate.K = false;
            }
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null) {
                topTabAbility.updateTabSpace();
                topTabAbility.updateIndicatorPosition(false);
            }
        } else {
            homeTopTabItemViewDelegate.getClass();
        }
        if (i > 0 && i3 > 0 && i != i3) {
            HomeTopTabItemViewDelegate homeTopTabItemViewDelegate2 = this.q;
            View viewLJIILL = homeTopTabItemViewDelegate2.LJIILL();
            homeTopTabItemViewDelegate2.LJJIII(viewLJIILL);
            homeTopTabItemViewDelegate2.LJJII(viewLJIILL);
            homeTopTabItemViewDelegate2.LJJIFFI();
        }
    }
}
