package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.avatar.DuxAvatar;
import com.bytedance.dux.popover.DuxPopoverLayout;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarBorderView;
import com.ss.android.ugc.aweme.experiment.HomepageBubbleAdaptLargeFontExp;
import com.ss.android.ugc.aweme.feed.ui.LiveCircleView;
import com.ss.android.ugc.aweme.homepage.bubble.expr.HomeTabBubbleStyleExpr;
import com.ss.android.ugc.aweme.legou.biz.api.LegouBizServiceDefault;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.10Na, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19277110Na {
    public static final C19277110Na LIZ = new C19277110Na();

    public static View LIZ(final Context context, final AbstractC1022410cbU baseBubble) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(baseBubble, "baseBubble");
        if (baseBubble instanceof C1022180cb7) {
            return new AbstractC19277910Ni(context, baseBubble) { // from class: X.10NV
                @Override // X.AbstractC19277910Ni
                public final void LJFF() {
                    super.LJFF();
                    if (HomepageBubbleAdaptLargeFontExp.LIZ()) {
                        setPadding(DuxUnitExtensionKt.dp2px(10), DuxUnitExtensionKt.dp2px(10), DuxUnitExtensionKt.dp2px(10), DuxUnitExtensionKt.dp2px(10));
                    }
                }

                @Override // X.AbstractC19277910Ni
                public final void LJ() {
                    Context context2 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    DuxTextView duxTextView = new DuxTextView(context2, null, 0);
                    AbstractC1022410cbU baseBubble2 = getBaseBubble();
                    Intrinsics.checkNotNull(baseBubble2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.homepage.bubble.ability.TextBubble");
                    duxTextView.setText(((C1022180cb7) baseBubble2).LJJ);
                    duxTextView.setIncludeFontPadding(false);
                    LIZLLL(duxTextView);
                    addView(duxTextView);
                }

                @Override // X.AbstractC19277910Ni, android.view.View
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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.bub.bubblelayout.TextBubbleContentLayout", "com_ss_android_ugc_aweme_homepage_bubble_bubblelayout_TextBubbleContentLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context, baseBubble);
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(baseBubble, "baseBubble");
                }
            };
        }
        if (baseBubble instanceof C1022210cbA) {
            return new AbstractC19277910Ni(context, baseBubble) { // from class: X.10NY
                @Override // X.AbstractC19277910Ni
                public final void LJFF() {
                    super.LJFF();
                    if (HomepageBubbleAdaptLargeFontExp.LIZ()) {
                        setPadding(DuxUnitExtensionKt.dp2px(8), DuxUnitExtensionKt.dp2px(8), DuxUnitExtensionKt.dp2px(10), DuxUnitExtensionKt.dp2px(8));
                    }
                }

                @Override // X.AbstractC19277910Ni
                public final void LJ() {
                    int iDp2px;
                    int i;
                    AbstractC1022410cbU baseBubble2 = getBaseBubble();
                    Intrinsics.checkNotNull(baseBubble2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.homepage.bubble.ability.CircleTextBubble");
                    C1022210cbA c1022210cbA = (C1022210cbA) baseBubble2;
                    if (HomepageBubbleAdaptLargeFontExp.LIZ()) {
                        iDp2px = AbstractC19277910Ni.LIZJ(24);
                    } else {
                        iDp2px = DuxUnitExtensionKt.dp2px(24);
                    }
                    SmartCircleImageView smartCircleImageView = new SmartCircleImageView(getContext());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartCircleImageView, new FrameLayout.LayoutParams(iDp2px, iDp2px, 16));
                    Object c2226908hE = c1022210cbA.LJJIFFI;
                    if (c2226908hE == null && (c2226908hE = c1022210cbA.LJJI) == null) {
                        UrlStruct urlStruct = c1022210cbA.LJJ;
                        if (urlStruct != null) {
                            c2226908hE = new C2226908hE(urlStruct.getUriImpl(), urlStruct.getUrlListImpl());
                        } else {
                            c2226908hE = null;
                        }
                    }
                    if (c2226908hE != null) {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(c2226908hE);
                        lightenImageRequestBuilderLoad.resize(iDp2px, iDp2px);
                        lightenImageRequestBuilderLoad.LJJIZ = false;
                        lightenImageRequestBuilderLoad.into(smartCircleImageView);
                        if (LIZ()) {
                            i = R.drawable.__res_0x7f082414;
                        } else {
                            i = R.drawable.__res_0x7f082415;
                        }
                        lightenImageRequestBuilderLoad.placeholder(i);
                        lightenImageRequestBuilderLoad.display();
                    }
                    addView(smartCircleImageView);
                    Context context2 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    DuxTextView duxTextView = new DuxTextView(context2, null, 0);
                    duxTextView.setText(c1022210cbA.LJJII);
                    duxTextView.setIncludeFontPadding(false);
                    LIZLLL(duxTextView);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 16);
                    if (HomeTabBubbleStyleExpr.LIZJ()) {
                        layoutParams.setMarginStart(DuxUnitExtensionKt.dp2px(28));
                    } else {
                        layoutParams.setMarginStart(DuxUnitExtensionKt.dp2px(30));
                    }
                    if (HomepageBubbleAdaptLargeFontExp.LIZ()) {
                        layoutParams.setMarginStart(iDp2px + DuxUnitExtensionKt.dp2px(4));
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, layoutParams);
                    addView(duxTextView);
                }

                @Override // X.AbstractC19277910Ni, android.view.View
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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.bub.bubblelayout.CircleTextBubbleContentLayout", "com_ss_android_ugc_aweme_homepage_bubble_bubblelayout_CircleTextBubbleContentLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context, baseBubble);
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(baseBubble, "baseBubble");
                }
            };
        }
        if (baseBubble instanceof C1022200cb9) {
            return new AbstractC19277910Ni(context, baseBubble) { // from class: X.10Nd
                @Override // X.AbstractC19277910Ni
                public final void LJFF() {
                    super.LJFF();
                    if (HomepageBubbleAdaptLargeFontExp.LIZ()) {
                        setPadding(DuxUnitExtensionKt.dp2px(6), DuxUnitExtensionKt.dp2px(6), DuxUnitExtensionKt.dp2px(10), DuxUnitExtensionKt.dp2px(6));
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r4v0, types: [X.04nJ, android.view.View] */
                @Override // X.AbstractC19277910Ni
                public final void LJ() {
                    Integer numValueOf;
                    int iDp2px;
                    AbstractC1022410cbU baseBubble2 = getBaseBubble();
                    Intrinsics.checkNotNull(baseBubble2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.homepage.bubble.ability.DoubleCircleTextBubble");
                    C1022200cb9 c1022200cb9 = (C1022200cb9) baseBubble2;
                    Context context2 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    Integer numValueOf2 = null;
                    ?? r4 = new ConstraintLayout(context2, 0 == true ? 1 : 0) { // from class: X.04nJ
                        public final DuxAvatar a;
                        public final DuxAvatar b;

                        public final DuxAvatar getTopAvatar() {
                            return this.b;
                        }

                        public final DuxAvatar getUnderAvatar() {
                            return this.a;
                        }

                        public final int getWidthPx() {
                            return (int) ((this.a.getLayoutParams().width / 0.56f) + 0.5f);
                        }

                        @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.bub.bubblelayout.DoubleAvatarView", "com_ss_android_ugc_aweme_homepage_bubble_bubblelayout_DoubleAvatarView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                }
                                return zBooleanValue;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(context2, attributeSet);
                            Intrinsics.checkNotNullParameter(context2, "context");
                            ViewGroup.inflate(context2, R.layout.__res_0x7f0d1584, this);
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._3r__res_0x7f0ac13c);
                            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                            this.a = (DuxAvatar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0vo_res_0x7f0aaedf);
                            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                            this.b = (DuxAvatar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                        }
                    };
                    if (getBaseBubble().LJI != null) {
                        numValueOf = getBaseBubble().LJI;
                    } else {
                        C2266561Dgp c2266561Dgp = C2266561Dgp.LIZ;
                        String str = getBaseBubble().LIZ;
                        c2266561Dgp.getClass();
                        if (C2266561Dgp.LIZJ(str)) {
                            numValueOf = Integer.valueOf(HomeTabBubbleStyleExpr.LIZ().LIZLLL);
                        } else {
                            numValueOf = Integer.valueOf(HomeTabBubbleStyleExpr.LIZ().LJ);
                        }
                    }
                    if (numValueOf != null) {
                        numValueOf2 = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), numValueOf.intValue()));
                    }
                    if (HomepageBubbleAdaptLargeFontExp.LIZ()) {
                        int iLIZJ = AbstractC19277910Ni.LIZJ(24);
                        DuxAvatar topAvatar = r4.getTopAvatar();
                        ViewGroup.LayoutParams layoutParams = topAvatar.getLayoutParams();
                        if (layoutParams != null) {
                            layoutParams.width = DuxUnitExtensionKt.dp2px(4) + iLIZJ;
                            layoutParams.height = DuxUnitExtensionKt.dp2px(4) + iLIZJ;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(topAvatar, layoutParams);
                            DuxAvatar underAvatar = r4.getUnderAvatar();
                            ViewGroup.LayoutParams layoutParams2 = underAvatar.getLayoutParams();
                            if (layoutParams2 != null) {
                                layoutParams2.width = iLIZJ;
                                layoutParams2.height = iLIZJ;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(underAvatar, layoutParams2);
                            } else {
                                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                            }
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                        }
                    }
                    C1920010zxE c1920010zxE = c1022200cb9.LJJ;
                    DuxAvatar topAvatar2 = r4.getTopAvatar();
                    if (numValueOf2 != null) {
                        topAvatar2.getBackgroundImageView().setColorFilter(numValueOf2.intValue());
                    }
                    LJI(c1920010zxE, topAvatar2);
                    C1920010zxE c1920010zxE2 = c1022200cb9.LJJI;
                    DuxAvatar underAvatar2 = r4.getUnderAvatar();
                    underAvatar2.setAvatarInset(0);
                    LJI(c1920010zxE2, underAvatar2);
                    addView(r4);
                    Context context3 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    DuxTextView duxTextView = new DuxTextView(context3, null, 0);
                    duxTextView.setText(c1022200cb9.LJJIFFI);
                    duxTextView.setIncludeFontPadding(false);
                    LIZLLL(duxTextView);
                    FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2, 16);
                    if (HomepageBubbleAdaptLargeFontExp.LIZ()) {
                        iDp2px = r4.getWidthPx() + DuxUnitExtensionKt.dp2px(4);
                    } else {
                        iDp2px = DuxUnitExtensionKt.dp2px(49);
                    }
                    layoutParams3.setMarginStart(iDp2px);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, layoutParams3);
                    addView(duxTextView);
                }

                @Override // X.AbstractC19277910Ni, android.view.View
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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.bub.bubblelayout.DoubleCircleTextBubbleContentLayout", "com_ss_android_ugc_aweme_homepage_bubble_bubblelayout_DoubleCircleTextBubbleContentLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context, baseBubble);
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(baseBubble, "baseBubble");
                }

                public static void LJI(C1920010zxE c1920010zxE, final DuxAvatar duxAvatar) {
                    Object c2226908hE = c1920010zxE.LIZJ;
                    if (c2226908hE == null && (c2226908hE = c1920010zxE.LIZIZ) == null) {
                        UrlStruct urlStruct = c1920010zxE.LIZ;
                        if (urlStruct != null) {
                            c2226908hE = new C2226908hE(urlStruct.getUriImpl(), urlStruct.getUrlListImpl());
                        } else {
                            return;
                        }
                    }
                    Lighten.load(c2226908hE).loadBitmap(new DummyImageLoadListener() { // from class: X.10DF
                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                        public final void onFailed(Throwable th) {
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                        public final void onCompleted(Bitmap bitmap) {
                            if (bitmap != null) {
                                duxAvatar.setAvatar(bitmap);
                            }
                        }
                    });
                }
            };
        }
        if (baseBubble instanceof C1022190cb8) {
            return new AbstractC19277910Ni(context, baseBubble) { // from class: X.10NW
                @Override // X.AbstractC19277910Ni
                public final void LJFF() {
                    super.LJFF();
                    if (HomepageBubbleAdaptLargeFontExp.LIZ()) {
                        setPadding(DuxUnitExtensionKt.dp2px(8), DuxUnitExtensionKt.dp2px(8), DuxUnitExtensionKt.dp2px(10), DuxUnitExtensionKt.dp2px(8));
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:24:0x00af  */
                /* JADX WARN: Removed duplicated region for block: B:26:0x00ce  */
                @Override // X.AbstractC19277910Ni
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LJ() {
                    /*
                        r8 = this;
                        X.0cbU r7 = r8.getBaseBubble()
                        java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.homepage.bubble.ability.ImageTextBubble"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r7, r0)
                        X.0cb8 r7 = (X.C1022190cb8) r7
                        boolean r1 = com.ss.android.ugc.aweme.experiment.HomepageBubbleAdaptLargeFontExp.LIZ()
                        r0 = 24
                        if (r1 == 0) goto Ld2
                        int r6 = X.AbstractC19277910Ni.LIZJ(r0)
                    L17:
                        com.bytedance.lighten.loader.SmartImageView r5 = new com.bytedance.lighten.loader.SmartImageView
                        android.content.Context r0 = r8.getContext()
                        r5.<init>(r0)
                        android.widget.FrameLayout$LayoutParams r0 = new android.widget.FrameLayout$LayoutParams
                        r4 = 16
                        r0.<init>(r6, r6, r4)
                        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r5, r0)
                        java.lang.Integer r0 = r7.LJJIFFI
                        r3 = 0
                        if (r0 == 0) goto L88
                        int r0 = r0.intValue()
                        r5.setActualImageResource(r0)
                    L36:
                        r8.addView(r5)
                        com.bytedance.dux.text.DuxTextView r2 = new com.bytedance.dux.text.DuxTextView
                        android.content.Context r1 = r8.getContext()
                        java.lang.String r0 = "getContext(...)"
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                        r0 = 0
                        r5 = 6
                        r2.<init>(r1, r0, r3)
                        java.lang.String r0 = r7.LJJII
                        r2.setText(r0)
                        r2.setIncludeFontPadding(r3)
                        r8.LIZLLL(r2)
                        android.widget.FrameLayout$LayoutParams r1 = new android.widget.FrameLayout$LayoutParams
                        r0 = -2
                        r1.<init>(r0, r0, r4)
                        boolean r0 = com.ss.android.ugc.aweme.homepage.bubble.expr.HomeTabBubbleStyleExpr.LIZJ()
                        if (r0 == 0) goto L7e
                        r0 = 32
                        int r0 = com.bytedance.dux.tools.DuxUnitExtensionKt.dp2px(r0)
                        r1.setMarginStart(r0)
                    L69:
                        boolean r0 = com.ss.android.ugc.aweme.experiment.HomepageBubbleAdaptLargeFontExp.LIZ()
                        if (r0 == 0) goto L77
                        int r0 = com.bytedance.dux.tools.DuxUnitExtensionKt.dp2px(r5)
                        int r6 = r6 + r0
                        r1.setMarginStart(r6)
                    L77:
                        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r2, r1)
                        r8.addView(r2)
                        return
                    L7e:
                        r0 = 30
                        int r0 = com.bytedance.dux.tools.DuxUnitExtensionKt.dp2px(r0)
                        r1.setMarginStart(r0)
                        goto L69
                    L88:
                        java.lang.String r2 = r7.LJJI
                        if (r2 != 0) goto L9d
                        com.ss.android.ugc.aweme.share.command.UrlStruct r0 = r7.LJJ
                        if (r0 == 0) goto L36
                        X.08hE r2 = new X.08hE
                        java.lang.String r1 = r0.getUriImpl()
                        java.util.List r0 = r0.getUrlListImpl()
                        r2.<init>(r1, r0)
                    L9d:
                        com.bytedance.lighten.core.LightenImageRequestBuilder r2 = com.bytedance.lighten.core.Lighten.load(r2)
                        r2.resize(r6, r6)
                        r2.LJJIZ = r3
                        r2.into(r5)
                        boolean r0 = r8.LIZ()
                        if (r0 == 0) goto Lce
                        r0 = 2131239958(0x7f082416, float:1.8096238E38)
                    Lb2:
                        r2.placeholder(r0)
                        com.bytedance.lighten.core.CircleOptions$Builder r1 = com.bytedance.lighten.core.CircleOptions.newBuilder()
                        r0 = 4
                        int r0 = com.bytedance.dux.tools.DuxUnitExtensionKt.dp2px(r0)
                        float r0 = (float) r0
                        r1.cornersRadius(r0)
                        com.bytedance.lighten.core.CircleOptions r0 = r1.build()
                        r2.circle(r0)
                        r2.display()
                        goto L36
                    Lce:
                        r0 = 2131239959(0x7f082417, float:1.809624E38)
                        goto Lb2
                    Ld2:
                        int r6 = com.bytedance.dux.tools.DuxUnitExtensionKt.dp2px(r0)
                        goto L17
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C10NW.LJ():void");
                }

                @Override // X.AbstractC19277910Ni, android.view.View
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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.bub.bubblelayout.ImageBubbleContentLayout", "com_ss_android_ugc_aweme_homepage_bubble_bubblelayout_ImageBubbleContentLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context, baseBubble);
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(baseBubble, "baseBubble");
                }
            };
        }
        if (baseBubble instanceof C1022110cb0) {
            return new AbstractC19277910Ni(context, baseBubble) { // from class: X.10NQ
                @Override // X.AbstractC19277910Ni
                public final void LJFF() {
                    super.LJFF();
                    if (HomepageBubbleAdaptLargeFontExp.LIZ()) {
                        setPadding(DuxUnitExtensionKt.dp2px(10), DuxUnitExtensionKt.dp2px(10), DuxUnitExtensionKt.dp2px(10), DuxUnitExtensionKt.dp2px(10));
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:21:0x00a2  */
                /* JADX WARN: Removed duplicated region for block: B:23:0x00ac  */
                @Override // X.AbstractC19277910Ni
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LJ() {
                    /*
                        r9 = this;
                        X.0cbU r6 = r9.getBaseBubble()
                        java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.homepage.bubble.ability.IconTextBubble"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r6, r0)
                        X.0cb0 r6 = (X.C1022110cb0) r6
                        boolean r0 = com.ss.android.ugc.aweme.experiment.HomepageBubbleAdaptLargeFontExp.LIZ()
                        r8 = 20
                        r4 = 16
                        if (r0 == 0) goto Lb0
                        int r3 = X.AbstractC19277910Ni.LIZJ(r8)
                    L19:
                        com.bytedance.lighten.loader.SmartImageView r7 = new com.bytedance.lighten.loader.SmartImageView
                        android.content.Context r0 = r9.getContext()
                        r7.<init>(r0)
                        android.widget.FrameLayout$LayoutParams r0 = new android.widget.FrameLayout$LayoutParams
                        r0.<init>(r3, r3, r4)
                        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r7, r0)
                        java.lang.Integer r0 = r6.LJJIFFI
                        r5 = 0
                        if (r0 == 0) goto L7b
                        int r0 = r0.intValue()
                        r7.setImageResource(r0)
                    L36:
                        int r0 = r9.getFontColor()
                        r7.setColorFilter(r0)
                        r9.addView(r7)
                        com.bytedance.dux.text.DuxTextView r2 = new com.bytedance.dux.text.DuxTextView
                        android.content.Context r1 = r9.getContext()
                        java.lang.String r0 = "getContext(...)"
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                        r0 = 0
                        r2.<init>(r1, r0, r5)
                        java.lang.String r0 = r6.LJJII
                        r2.setText(r0)
                        r2.setIncludeFontPadding(r5)
                        r9.LIZLLL(r2)
                        android.widget.FrameLayout$LayoutParams r1 = new android.widget.FrameLayout$LayoutParams
                        r0 = -2
                        r1.<init>(r0, r0, r4)
                        boolean r0 = com.ss.android.ugc.aweme.experiment.HomepageBubbleAdaptLargeFontExp.LIZ()
                        if (r0 == 0) goto L76
                        r0 = 4
                        int r0 = com.bytedance.dux.tools.DuxUnitExtensionKt.dp2px(r0)
                        int r3 = r3 + r0
                    L6c:
                        r1.setMarginStart(r3)
                        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r2, r1)
                        r9.addView(r2)
                        return
                    L76:
                        int r3 = com.bytedance.dux.tools.DuxUnitExtensionKt.dp2px(r8)
                        goto L6c
                    L7b:
                        java.lang.String r2 = r6.LJJI
                        if (r2 != 0) goto L90
                        com.ss.android.ugc.aweme.share.command.UrlStruct r0 = r6.LJJ
                        if (r0 == 0) goto L36
                        X.08hE r2 = new X.08hE
                        java.lang.String r1 = r0.getUriImpl()
                        java.util.List r0 = r0.getUrlListImpl()
                        r2.<init>(r1, r0)
                    L90:
                        com.bytedance.lighten.core.LightenImageRequestBuilder r1 = com.bytedance.lighten.core.Lighten.load(r2)
                        r1.resize(r3, r3)
                        r1.LJJIZ = r5
                        r1.into(r7)
                        boolean r0 = r9.LIZ()
                        if (r0 == 0) goto Lac
                        r0 = 2131239956(0x7f082414, float:1.8096234E38)
                    La5:
                        r1.placeholder(r0)
                        r1.display()
                        goto L36
                    Lac:
                        r0 = 2131239957(0x7f082415, float:1.8096236E38)
                        goto La5
                    Lb0:
                        int r3 = com.bytedance.dux.tools.DuxUnitExtensionKt.dp2px(r4)
                        goto L19
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C10NQ.LJ():void");
                }

                @Override // X.AbstractC19277910Ni, android.view.View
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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.bub.bubblelayout.IconBubbleContentLayout", "com_ss_android_ugc_aweme_homepage_bubble_bubblelayout_IconBubbleContentLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context, baseBubble);
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(baseBubble, "baseBubble");
                }
            };
        }
        if (baseBubble instanceof C10NT) {
            return new AbstractC19277910Ni(context, baseBubble) { // from class: X.10NS
                @Override // X.AbstractC19277910Ni
                public final void LJFF() {
                    super.LJFF();
                    if (HomepageBubbleAdaptLargeFontExp.LIZ()) {
                        setPadding(DuxUnitExtensionKt.dp2px(10), DuxUnitExtensionKt.dp2px(10), DuxUnitExtensionKt.dp2px(10), DuxUnitExtensionKt.dp2px(10));
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:25:0x00ae  */
                /* JADX WARN: Removed duplicated region for block: B:27:0x00b9  */
                @Override // X.AbstractC19277910Ni
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LJ() {
                    /*
                        r9 = this;
                        X.0cbU r6 = r9.getBaseBubble()
                        java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.homepage.bubble.ability.IconTextRedBubble"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r6, r0)
                        X.10NT r6 = (X.C10NT) r6
                        boolean r0 = com.ss.android.ugc.aweme.experiment.HomepageBubbleAdaptLargeFontExp.LIZ()
                        r8 = 20
                        r4 = 16
                        if (r0 == 0) goto Lbd
                        int r3 = X.AbstractC19277910Ni.LIZJ(r8)
                    L19:
                        com.bytedance.lighten.loader.SmartImageView r7 = new com.bytedance.lighten.loader.SmartImageView
                        android.content.Context r0 = r9.getContext()
                        r7.<init>(r0)
                        android.widget.FrameLayout$LayoutParams r0 = new android.widget.FrameLayout$LayoutParams
                        r0.<init>(r3, r3, r4)
                        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r7, r0)
                        java.lang.Integer r0 = r6.LJJIFFI
                        r5 = 0
                        if (r0 == 0) goto L87
                        int r0 = r0.intValue()
                        r7.setActualImageResource(r0)
                    L36:
                        int r0 = r9.getFontColor()
                        r7.setColorFilter(r0)
                        r9.addView(r7)
                        com.bytedance.dux.text.DuxTextView r2 = new com.bytedance.dux.text.DuxTextView
                        android.content.Context r1 = r9.getContext()
                        java.lang.String r0 = "getContext(...)"
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                        r0 = 0
                        r2.<init>(r1, r0, r5)
                        java.lang.String r0 = r6.LJJII
                        r2.setText(r0)
                        r2.setIncludeFontPadding(r5)
                        r9.LIZLLL(r2)
                        boolean r0 = r6.LJJIII
                        if (r0 == 0) goto L84
                        android.graphics.Typeface r0 = android.graphics.Typeface.DEFAULT_BOLD
                    L60:
                        r2.setTypeface(r0)
                        android.widget.FrameLayout$LayoutParams r1 = new android.widget.FrameLayout$LayoutParams
                        r0 = -2
                        r1.<init>(r0, r0, r4)
                        boolean r0 = com.ss.android.ugc.aweme.experiment.HomepageBubbleAdaptLargeFontExp.LIZ()
                        if (r0 == 0) goto L7f
                        r0 = 4
                        int r0 = com.bytedance.dux.tools.DuxUnitExtensionKt.dp2px(r0)
                        int r3 = r3 + r0
                    L75:
                        r1.setMarginStart(r3)
                        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r2, r1)
                        r9.addView(r2)
                        return
                    L7f:
                        int r3 = com.bytedance.dux.tools.DuxUnitExtensionKt.dp2px(r8)
                        goto L75
                    L84:
                        android.graphics.Typeface r0 = android.graphics.Typeface.DEFAULT
                        goto L60
                    L87:
                        java.lang.String r2 = r6.LJJI
                        if (r2 != 0) goto L9c
                        com.ss.android.ugc.aweme.share.command.UrlStruct r0 = r6.LJJ
                        if (r0 == 0) goto L36
                        X.08hE r2 = new X.08hE
                        java.lang.String r1 = r0.getUriImpl()
                        java.util.List r0 = r0.getUrlListImpl()
                        r2.<init>(r1, r0)
                    L9c:
                        com.bytedance.lighten.core.LightenImageRequestBuilder r1 = com.bytedance.lighten.core.Lighten.load(r2)
                        r1.resize(r3, r3)
                        r1.LJJIZ = r5
                        r1.into(r7)
                        boolean r0 = r9.LIZ()
                        if (r0 == 0) goto Lb9
                        r0 = 2131239956(0x7f082414, float:1.8096234E38)
                    Lb1:
                        r1.placeholder(r0)
                        r1.display()
                        goto L36
                    Lb9:
                        r0 = 2131239957(0x7f082415, float:1.8096236E38)
                        goto Lb1
                    Lbd:
                        int r3 = com.bytedance.dux.tools.DuxUnitExtensionKt.dp2px(r4)
                        goto L19
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C10NS.LJ():void");
                }

                @Override // X.AbstractC19277910Ni, android.view.View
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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.bub.bubblelayout.IconRedBubbleContentLayout", "com_ss_android_ugc_aweme_homepage_bubble_bubblelayout_IconRedBubbleContentLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context, baseBubble);
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(baseBubble, "baseBubble");
                }
            };
        }
        if (!(baseBubble instanceof C1022630cbq)) {
            if (baseBubble instanceof C1112320ewV) {
                return new AbstractC19277910Ni(context, baseBubble) { // from class: X.10Ng
                    public DuxTextView c;
                    public View d;
                    public DuxTextView e;

                    /* JADX WARN: Removed duplicated region for block: B:26:0x008c  */
                    /* JADX WARN: Removed duplicated region for block: B:48:0x0109  */
                    @Override // X.AbstractC19277910Ni
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LJ() {
                        /*
                            Method dump skipped, instructions count: 345
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C19277710Ng.LJ():void");
                    }

                    public final void LJI(DuxTextView duxTextView) {
                        if (duxTextView instanceof DuxTextView) {
                            if (HomeTabBubbleStyleExpr.LIZJ()) {
                                duxTextView.setTextSize(2, 13.0f);
                            } else {
                                duxTextView.setTextSize(2, 14.0f);
                            }
                            duxTextView.setTypeface(HomeTabBubbleStyleExpr.LIZ().LIZ);
                            duxTextView.setTextAlignment(5);
                            duxTextView.setTextColor(getFontColor());
                            duxTextView.setMaxLines(1);
                        }
                    }

                    @Override // X.AbstractC19277910Ni, android.view.View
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
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.bub.bubblelayout.HalfClickAreaBubbleContentLayout", "com_ss_android_ugc_aweme_homepage_bubble_bubblelayout_HalfClickAreaBubbleContentLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context, baseBubble);
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(baseBubble, "baseBubble");
                    }
                };
            }
            if (baseBubble instanceof C19277210Nb) {
                return new AbstractC19277910Ni(context, baseBubble) { // from class: X.10Nf
                    @Override // X.AbstractC19277910Ni
                    public final void LJ() {
                        int iDp2px;
                        AbstractC1022410cbU baseBubble2 = getBaseBubble();
                        Intrinsics.checkNotNull(baseBubble2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.homepage.bubble.ability.RightIconWithNumTextBubble");
                        setPadding(DuxUnitExtensionKt.dp2px(12), DuxUnitExtensionKt.dp2px(10), DuxUnitExtensionKt.dp2px(12), DuxUnitExtensionKt.dp2px(11));
                        if (HomepageBubbleAdaptLargeFontExp.LIZ()) {
                            iDp2px = AbstractC19277910Ni.LIZJ(14);
                        } else {
                            iDp2px = DuxUnitExtensionKt.dp2px(14);
                        }
                        SmartImageView smartImageView = new SmartImageView(getContext());
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iDp2px, iDp2px);
                        layoutParams.gravity = 16;
                        layoutParams.setMargins(DuxUnitExtensionKt.dp2px(4), 0, 0, 0);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams);
                        baseBubble2.getClass();
                        baseBubble2.getClass();
                        baseBubble2.getClass();
                        Context context2 = getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        DuxTextView duxTextView = new DuxTextView(context2, null, 0);
                        baseBubble2.getClass();
                        duxTextView.setText((CharSequence) null);
                        duxTextView.setIncludeFontPadding(false);
                        LIZLLL(duxTextView);
                        Context context3 = getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                        DuxTextView duxTextView2 = new DuxTextView(context3, null, 0);
                        baseBubble2.getClass();
                        duxTextView2.setText((CharSequence) null);
                        duxTextView2.setIncludeFontPadding(false);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, new FrameLayout.LayoutParams(-2, -2, 16));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView2, new ViewGroup.LayoutParams(-2, -2));
                        if (HomeTabBubbleStyleExpr.LIZJ()) {
                            duxTextView2.setTextSize(2, 13.0f);
                        } else {
                            duxTextView2.setTextSize(2, 14.0f);
                        }
                        if (HomepageBubbleAdaptLargeFontExp.LIZ()) {
                            duxTextView2.setTextSize(1, AbstractC19277910Ni.LIZIZ(14));
                        }
                        duxTextView2.setTypeface(null, 1);
                        duxTextView2.setTextAlignment(5);
                        duxTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F58900"));
                        duxTextView2.setMaxLines(1);
                        duxTextView2.setText(C1345890l1E.LIZ(12, (String) duxTextView2.getText(), "..."));
                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2, 16);
                        layoutParams2.setMarginStart(DuxUnitExtensionKt.dp2px(2));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView2, layoutParams2);
                        LinearLayout linearLayout = new LinearLayout(getContext());
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new FrameLayout.LayoutParams(-2, -2, 16));
                        linearLayout.setOrientation(0);
                        linearLayout.addView(duxTextView);
                        linearLayout.addView(smartImageView);
                        linearLayout.addView(duxTextView2);
                        addView(linearLayout);
                    }

                    @Override // X.AbstractC19277910Ni, android.view.View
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
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.bub.bubblelayout.RightIconWithNumTextBubbleContentLayout", "com_ss_android_ugc_aweme_homepage_bubble_bubblelayout_RightIconWithNumTextBubbleContentLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context, baseBubble);
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(baseBubble, "baseBubble");
                    }
                };
            }
            if (baseBubble instanceof C1022620cbp) {
                return new AbstractC19277910Ni(context, baseBubble) { // from class: X.10Nj
                    @Override // X.AbstractC19277910Ni
                    public final void LJ() {
                        setPadding(DuxUnitExtensionKt.dp2px(16), DuxUnitExtensionKt.dp2px(9), DuxUnitExtensionKt.dp2px(16), DuxUnitExtensionKt.dp2px(9));
                        AbstractC1022410cbU baseBubble2 = getBaseBubble();
                        if ((baseBubble2 instanceof C1022620cbp) && baseBubble2 != null) {
                            int iDp2px = DuxUnitExtensionKt.dp2px(0);
                            View smartImageView = new SmartImageView(getContext());
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, new FrameLayout.LayoutParams(iDp2px, iDp2px, 16));
                            if (!Intrinsics.areEqual((Object) null, new AbstractC19278710Nq() { // from class: X.10Nr
                            }) && !Intrinsics.areEqual((Object) null, new AbstractC19278710Nq() { // from class: X.10Np
                            })) {
                                throw new NoWhenBranchMatchedException();
                            }
                            addView(smartImageView);
                            Context context2 = getContext();
                            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                            DuxTextView duxTextView = new DuxTextView(context2, null, 0);
                            duxTextView.setText((CharSequence) null);
                            duxTextView.setTextSpec(DuxTextView.TextSpec.H4);
                            duxTextView.setIncludeFontPadding(false);
                            duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView.getContext(), R.color.TextReverse));
                            duxTextView.setTypeface(duxTextView.getTypeface(), 1);
                            duxTextView.setTextAlignment(5);
                            duxTextView.setMaxLines(1);
                            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 16);
                            layoutParams.setMarginStart(iDp2px + DuxUnitExtensionKt.dp2px(8));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, layoutParams);
                            addView(duxTextView);
                        }
                    }

                    @Override // X.AbstractC19277910Ni, android.view.View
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
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.bub.bubblelayout.GifBubbleContentLayout", "com_ss_android_ugc_aweme_homepage_bubble_bubblelayout_GifBubbleContentLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context, baseBubble);
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(baseBubble, "baseBubble");
                    }
                };
            }
            if (baseBubble instanceof C1022170cb6) {
                return new AbstractC19277910Ni(context, baseBubble) { // from class: X.10Ne
                    @Override // X.AbstractC19277910Ni
                    public final void LJFF() {
                        super.LJFF();
                        if (HomepageBubbleAdaptLargeFontExp.LIZ()) {
                            setPadding(DuxUnitExtensionKt.dp2px(6), DuxUnitExtensionKt.dp2px(6), DuxUnitExtensionKt.dp2px(10), DuxUnitExtensionKt.dp2px(6));
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r9v0, types: [X.043h, android.view.View] */
                    @Override // X.AbstractC19277910Ni
                    public final void LJ() {
                        int i;
                        AbstractC1022410cbU baseBubble2 = getBaseBubble();
                        Intrinsics.checkNotNull(baseBubble2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.homepage.bubble.ability.LiveCircleTextBubble");
                        C1022170cb6 c1022170cb6 = (C1022170cb6) baseBubble2;
                        Context context2 = getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        ?? r9 = new ConstraintLayout(context2, null) { // from class: X.043h
                            public final SmartAvatarBorderView a;
                            public final LiveCircleView b;

                            public final SmartAvatarBorderView getAvatar() {
                                return this.a;
                            }

                            public final LiveCircleView getLiveCircleView() {
                                return this.b;
                            }

                            @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.bub.bubblelayout.LiveAtavarView", "com_ss_android_ugc_aweme_homepage_bubble_bubblelayout_LiveAtavarView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                    return zBooleanValue;
                                }
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context2, attributeSet);
                                Intrinsics.checkNotNullParameter(context2, "context");
                                ViewGroup.inflate(context2, R.layout.__res_0x7f0d158c, this);
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.avatar);
                                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                                this.a = (SmartAvatarBorderView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.o22);
                                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                                this.b = (LiveCircleView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                            }
                        };
                        SmartAvatarBorderView avatar = r9.getAvatar();
                        LiveCircleView liveCircleView = r9.getLiveCircleView();
                        if (HomepageBubbleAdaptLargeFontExp.LIZ()) {
                            int iLIZJ = AbstractC19277910Ni.LIZJ(28);
                            ViewGroup.LayoutParams layoutParams = liveCircleView.getLayoutParams();
                            if (layoutParams != null) {
                                layoutParams.width = iLIZJ;
                                layoutParams.height = iLIZJ;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(liveCircleView, layoutParams);
                            } else {
                                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                            }
                        }
                        C0YU2 c0yu2 = new C0YU2(true, avatar, null, liveCircleView);
                        C1920010zxE c1920010zxE = c1022170cb6.LJJ;
                        if (c1920010zxE == null) {
                            return;
                        }
                        Object c2226908hE = c1920010zxE.LIZJ;
                        if (c2226908hE == null && (c2226908hE = c1920010zxE.LIZIZ) == null) {
                            UrlStruct urlStruct = c1920010zxE.LIZ;
                            if (urlStruct != null) {
                                c2226908hE = new C2226908hE(urlStruct.getUriImpl(), urlStruct.getUrlListImpl());
                            } else {
                                return;
                            }
                        }
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(c2226908hE);
                        lightenImageRequestBuilderLoad.LJJIZ = false;
                        lightenImageRequestBuilderLoad.into(avatar);
                        if (LIZ()) {
                            i = R.drawable.__res_0x7f082414;
                        } else {
                            i = R.drawable.__res_0x7f082415;
                        }
                        lightenImageRequestBuilderLoad.placeholder(i);
                        lightenImageRequestBuilderLoad.display();
                        c0yu2.LJI();
                        addView(r9);
                        Context context3 = getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                        DuxTextView duxTextView = new DuxTextView(context3, null, 0);
                        duxTextView.setText(c1022170cb6.LJJI);
                        duxTextView.setIncludeFontPadding(false);
                        if (HomeTabBubbleStyleExpr.LIZJ()) {
                            duxTextView.setTextSize(2, 13.0f);
                        } else {
                            duxTextView.setTextSize(2, 14.0f);
                        }
                        duxTextView.setTypeface(HomeTabBubbleStyleExpr.LIZ().LIZ);
                        duxTextView.setTextAlignment(5);
                        duxTextView.setTextColor(getFontColor());
                        duxTextView.setMaxLines(1);
                        duxTextView.setText(C1345890l1E.LIZ(14, (String) duxTextView.getText(), "..."));
                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2, 16);
                        if (HomeTabBubbleStyleExpr.LIZJ()) {
                            layoutParams2.setMarginStart(DuxUnitExtensionKt.dp2px(28));
                        } else {
                            layoutParams2.setMarginStart(DuxUnitExtensionKt.dp2px(30));
                        }
                        layoutParams2.setMarginStart(liveCircleView.getLayoutParams().width + DuxUnitExtensionKt.dp2px(2));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, layoutParams2);
                        addView(duxTextView);
                    }

                    @Override // X.AbstractC19277910Ni, android.view.View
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
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.bub.bubblelayout.LiveCircleTextBubbleContentLayout", "com_ss_android_ugc_aweme_homepage_bubble_bubblelayout_LiveCircleTextBubbleContentLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context, baseBubble);
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(baseBubble, "baseBubble");
                    }
                };
            }
            if (baseBubble instanceof C10NL) {
                return new AbstractC19277910Ni(context, baseBubble) { // from class: X.10NJ
                    @Override // X.AbstractC19277910Ni
                    public final void LJ() {
                        final C10NL c10nl;
                        int iIntValue;
                        int iDp2px;
                        ViewGroup.MarginLayoutParams marginLayoutParams;
                        int iIntValue2;
                        int iIntValue3;
                        AbstractC1022410cbU baseBubble2 = getBaseBubble();
                        if ((baseBubble2 instanceof C10NL) && (c10nl = (C10NL) baseBubble2) != null) {
                            Integer num = c10nl.LJJI;
                            if (num != null) {
                                iIntValue = num.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            int iDp2px2 = -2;
                            if (iIntValue > 0) {
                                Integer num2 = c10nl.LJJI;
                                if (num2 != null) {
                                    iIntValue3 = num2.intValue();
                                } else {
                                    iIntValue3 = 0;
                                }
                                iDp2px = DuxUnitExtensionKt.dp2px(iIntValue3);
                            } else {
                                iDp2px = -2;
                            }
                            Integer num3 = c10nl.LJJIFFI;
                            if (num3 != null && num3.intValue() > 0) {
                                Integer num4 = c10nl.LJJIFFI;
                                if (num4 != null) {
                                    iIntValue2 = num4.intValue();
                                } else {
                                    iIntValue2 = 0;
                                }
                                iDp2px2 = DuxUnitExtensionKt.dp2px(iIntValue2);
                            }
                            SmartImageView smartImageView = new SmartImageView(getContext());
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, new FrameLayout.LayoutParams(iDp2px, iDp2px2, 16));
                            LJI(c10nl.LJJ, smartImageView, iDp2px, iDp2px2);
                            setPadding(0, 0, 0, 0);
                            addView(smartImageView);
                            if (c10nl.LJJIIJ != null) {
                                SmartImageView smartImageView2 = new SmartImageView(getContext());
                                float f = 28;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView2, new FrameLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 8388613));
                                ViewGroup.LayoutParams layoutParams = smartImageView2.getLayoutParams();
                                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                                    marginLayoutParams.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                    marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                }
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView2, new ACListenerS40S0100000_2(c10nl, 4576));
                                LJI(c10nl.LJJIIJ, smartImageView2, 0, 0);
                                addView(smartImageView2);
                            }
                            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.10NK
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    View view;
                                    ViewGroup.MarginLayoutParams marginLayoutParams2;
                                    Object parent = getParent();
                                    if ((parent instanceof DuxPopoverLayout) && (view = (View) parent) != null) {
                                        C10NL c10nl2 = c10nl;
                                        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                                        if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                                            marginLayoutParams2.setMarginStart(DuxUnitExtensionKt.dp2px(c10nl2.LJJII));
                                            marginLayoutParams2.setMarginEnd(DuxUnitExtensionKt.dp2px(c10nl2.LJJIII));
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams2);
                                        }
                                    }
                                }
                            });
                        }
                    }

                    @Override // X.AbstractC19277910Ni, android.view.View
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
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.bub.bubblelayout.SingleImageBubbleContentLayout", "com_ss_android_ugc_aweme_homepage_bubble_bubblelayout_SingleImageBubbleContentLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context, baseBubble);
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(baseBubble, "baseBubble");
                    }

                    public static void LJI(C1920010zxE c1920010zxE, SmartImageView smartImageView, int i, int i2) {
                        Integer num;
                        if (c1920010zxE != null) {
                            if (c1920010zxE.LIZJ != null) {
                                if (c1920010zxE != null && (num = c1920010zxE.LIZJ) != null) {
                                    smartImageView.setActualImageResource(num.intValue());
                                    return;
                                }
                                return;
                            }
                            if (c1920010zxE == null) {
                                return;
                            }
                            Object c2226908hE = c1920010zxE.LIZIZ;
                            if (c2226908hE == null) {
                                UrlStruct urlStruct = c1920010zxE.LIZ;
                                if (urlStruct == null) {
                                    return;
                                } else {
                                    c2226908hE = new C2226908hE(urlStruct.getUriImpl(), urlStruct.getUrlListImpl());
                                }
                            }
                            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(c2226908hE);
                            lightenImageRequestBuilderLoad.resize(i, i2);
                            lightenImageRequestBuilderLoad.LJJIZ = false;
                            lightenImageRequestBuilderLoad.into(smartImageView);
                            CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
                            builderNewBuilder.cornersRadius(DuxUnitExtensionKt.dp2px(4));
                            lightenImageRequestBuilderLoad.circle(builderNewBuilder.build());
                            lightenImageRequestBuilderLoad.display();
                        }
                    }
                };
            }
            if (!(baseBubble instanceof C1022090cay)) {
                return null;
            }
            LegouBizServiceDefault.LJJIJLIJ().LIZJ(context, baseBubble);
            return null;
        }
        new C08KL(context, baseBubble);
        throw null;
    }
}
