package com.bytedance.android.livesdk.gift.platform.business.effect.giftview;

import X.C0XNL;
import X.C1478970oTs;
import X.C1621630sBy;
import X.C21210417sh;
import X.C21210517si;
import X.C21211217sp;
import X.C21211617st;
import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class GiftEffectInfoDraggableView extends FrameLayout {
    public boolean a;
    public int b;
    public int c;
    public int d;
    public final Lazy e;
    public int f;
    public final C21211617st g;
    public C1478970oTs h;
    public final C21211217sp i;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GiftEffectInfoDraggableView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final boolean getDraggable() {
        return this.a;
    }

    public final int getTopMarginPx() {
        return this.b;
    }

    public final int getStatusBarHeight() {
        return ((Number) this.e.getValue()).intValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f = getContext().getResources().getConfiguration().orientation;
    }

    public final void setDraggable(boolean z) {
        this.a = z;
    }

    public final void setTopMarginPx(int i) {
        this.b = i;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        int i;
        super.onConfigurationChanged(configuration);
        if (configuration != null) {
            i = configuration.orientation;
        } else {
            i = 1;
        }
        if (this.f != i) {
            C21210517si.LJ(this, new C1478970oTs(0.0f, this.b));
            this.c = C1621630sBy.LJIJ();
            this.d = C1621630sBy.LJIILLIIL();
            this.f = i;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent ev) {
        boolean zOnInterceptTouchEvent;
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (this.a) {
            C21211617st c21211617st = this.g;
            c21211617st.getClass();
            int action = ev.getAction();
            zOnInterceptTouchEvent = true;
            if (action != 0) {
                if (action == 2 && C21210417sh.LIZ(C21210517si.LIZJ(ev), c21211617st.LIZIZ) >= c21211617st.LIZ) {
                    c21211617st.LIZJ = C21210517si.LIZJ(ev);
                    C21211217sp c21211217sp = c21211617st.LIZLLL.i;
                    if (c21211217sp != null) {
                        GiftEffectInfoDraggableView giftEffectInfoDraggableView = c21211217sp.LIZ;
                        giftEffectInfoDraggableView.h = C21210517si.LIZ(giftEffectInfoDraggableView);
                    }
                    C21211217sp c21211217sp2 = c21211617st.LIZLLL.i;
                    if (c21211217sp2 != null) {
                        c21211217sp2.LIZ(C21210417sh.LIZIZ(C21210517si.LIZJ(ev), c21211617st.LIZIZ));
                    }
                }
            } else {
                c21211617st.LIZLLL.getParent().requestDisallowInterceptTouchEvent(true);
                c21211617st.LIZIZ = C21210517si.LIZJ(ev);
            }
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(ev);
        } else {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(ev);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, ev, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.ef.gif11.GiftEffectInfoDraggableView", "com_bytedance_android_livesdk_gift_platform_business_effect_giftview_GiftEffectInfoDraggableView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0074  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            boolean r0 = r6.a
            if (r0 == 0) goto L74
            X.17st r4 = r6.g
            r4.getClass()
            int r3 = r7.getAction()
            r2 = 1
            if (r3 == 0) goto L56
            r1 = 0
            if (r3 == r2) goto L4c
            r0 = 2
            if (r3 == r0) goto L32
            r0 = 3
            if (r3 != r0) goto L74
            com.bytedance.android.livesdk.gift.platform.business.effect.giftview.GiftEffectInfoDraggableView r0 = r4.LIZLLL
            android.view.ViewParent r0 = r0.getParent()
            r0.requestDisallowInterceptTouchEvent(r1)
        L27:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            if (r0 == 0) goto L98
            boolean r5 = r0.booleanValue()
            goto L79
        L32:
            X.0oTs r1 = X.C21210517si.LIZJ(r7)
            X.0oTs r0 = r4.LIZJ
            X.0oTs r1 = X.C21210417sh.LIZIZ(r1, r0)
            X.0oTs r0 = X.C21210517si.LIZJ(r7)
            r4.LIZJ = r0
            com.bytedance.android.livesdk.gift.platform.business.effect.giftview.GiftEffectInfoDraggableView r0 = r4.LIZLLL
            X.17sp r0 = r0.i
            if (r0 == 0) goto L27
            r0.LIZ(r1)
            goto L27
        L4c:
            com.bytedance.android.livesdk.gift.platform.business.effect.giftview.GiftEffectInfoDraggableView r0 = r4.LIZLLL
            android.view.ViewParent r0 = r0.getParent()
            r0.requestDisallowInterceptTouchEvent(r1)
            goto L27
        L56:
            X.0oTs r0 = X.C21210517si.LIZJ(r7)
            r4.LIZJ = r0
            com.bytedance.android.livesdk.gift.platform.business.effect.giftview.GiftEffectInfoDraggableView r0 = r4.LIZLLL
            android.view.ViewParent r0 = r0.getParent()
            r0.requestDisallowInterceptTouchEvent(r2)
            com.bytedance.android.livesdk.gift.platform.business.effect.giftview.GiftEffectInfoDraggableView r0 = r4.LIZLLL
            X.17sp r0 = r0.i
            if (r0 == 0) goto L27
            com.bytedance.android.livesdk.gift.platform.business.effect.giftview.GiftEffectInfoDraggableView r1 = r0.LIZ
            X.0oTs r0 = X.C21210517si.LIZ(r1)
            r1.h = r0
            goto L27
        L74:
            boolean r2 = super.onTouchEvent(r7)
            goto L27
        L79:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L8b
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L8b
            if (r0 == 0) goto L97
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L8b
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L8b
            if (r0 == 0) goto L97
            defpackage.v2.LIZJ(r5, r7, r6)     // Catch: java.lang.Exception -> L8b
            return r5
        L8b:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.li.gi.pla.bu.ef.gif11.GiftEffectInfoDraggableView"
            java.lang.String r0 = "com_bytedance_android_livesdk_gift_platform_business_effect_giftview_GiftEffectInfoDraggableView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L97:
            return r5
        L98:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.effect.giftview.GiftEffectInfoDraggableView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GiftEffectInfoDraggableView(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        this.c = C1621630sBy.LJIJ();
        this.d = C1621630sBy.LJIILLIIL();
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(76));
        this.f = 1;
        this.g = new C21211617st(this);
        this.h = new C1478970oTs(0.0f, 0.0f);
        this.i = new C21211217sp(this);
    }
}
