package com.bytedance.android.livesdk.chatroom.ui.pullrefresh;

import X.C1EI6;
import X.C1EUQ;
import X.C1EUS;
import X.C1EUT;
import X.C1EUU;
import X.C1EUZ;
import X.C2280101E6j;
import X.C2286251EUa;
import X.C2286281EUd;
import X.InterfaceC2279551E4g;
import X.InterfaceC2286271EUc;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Transformation;
import android.widget.Scroller;
import androidx.core.view.NestedScrollingChild;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.NestedScrollingParent;
import androidx.core.view.NestedScrollingParentHelper;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.livesdk.chatroom.ui.LiveDoubleColorBallAnimationView;
import com.bytedance.android.livesdk.chatroom.ui.pullrefresh.DoubleBallSwipeRefreshLayout;
import com.bytedance.android.livesdk.chatroom.ui.pullrefresh.MaterialProgressDrawable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes46.dex */
public class DoubleBallSwipeRefreshLayout extends ViewGroup implements NestedScrollingParent, NestedScrollingChild {
    public static final int[] I = {R.attr.enabled};
    public boolean A;
    public int B;
    public final int C;
    public final int D;
    public final C1EUS E;
    public final C1EUT F;
    public final C2280101E6j G;
    public final C2286251EUa H;
    public View a;
    public C1EUQ b;
    public boolean c;
    public final int d;
    public float e;
    public boolean f;
    public final Scroller g;
    public float h;
    public final NestedScrollingParentHelper i;
    public final NestedScrollingChildHelper j;
    public final int[] k;
    public final int[] l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f6358m;
    public final int n;
    public float o;
    public float p;
    public boolean q;
    public int r;
    public final DecelerateInterpolator s;

    /* renamed from: t, reason: collision with root package name */
    public LiveDoubleColorBallAnimationView f6359t;
    public final int u;
    public final int v;
    public MaterialProgressDrawable w;
    public C1EI6 x;
    public C1EUU y;
    public C1EUU z;

    public void setAnimationProgress(float f) {
    }

    public void setColorScheme(int... iArr) {
    }

    public void setOnChildScrollUpCallback(InterfaceC2279551E4g interfaceC2279551E4g) {
    }

    public void setOnSwipeChangeListener(InterfaceC2286271EUc interfaceC2286271EUc) {
    }

    public int getProgressCircleDiameter() {
        return this.B;
    }

    public int getProgressViewEndOffset() {
        return this.v;
    }

    public int getProgressViewStartOffset() {
        return this.u;
    }

    @Override // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public int getNestedScrollAxes() {
        return this.i.getNestedScrollAxes();
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean hasNestedScrollingParent() {
        return this.j.hasNestedScrollingParent();
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean isNestedScrollingEnabled() {
        return this.j.isNestedScrollingEnabled();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LIZLLL();
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final void stopNestedScroll() {
        this.j.stopNestedScroll();
    }

    public final void LIZ() {
        if (this.a == null) {
            for (int i = 0; i < getChildCount(); i++) {
                View childAt = getChildAt(i);
                if (!childAt.equals(this.f6359t)) {
                    this.a = childAt;
                    return;
                }
            }
        }
    }

    public final void LIZLLL() {
        LIZIZ(true);
        this.w.stop();
        setColorViewAlpha(255);
    }

    @Override // android.view.View
    public final void computeScroll() {
        if (this.g.computeScrollOffset()) {
            scrollTo(this.g.getCurrX(), this.g.getCurrY());
            invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
    }

    public void setDistanceToTriggerSync(int i) {
        this.e = i;
    }

    public void setDoNotCatchException(boolean z) {
        this.f = z;
    }

    public void setOnRefreshListener(C1EUQ c1euq) {
        this.b = c1euq;
    }

    public void setProgressBackgroundColor(int i) {
        setProgressBackgroundColorSchemeResource(i);
    }

    private void setColorViewAlpha(int i) {
        this.w.b.LJIJJ = i;
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public void setNestedScrollingEnabled(boolean z) {
        this.j.setNestedScrollingEnabled(z);
    }

    public void setProgressBackgroundColorSchemeColor(int i) {
        this.w.b.LJIL = i;
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean startNestedScroll(int i) {
        return this.j.startNestedScroll(i);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (!z) {
            LIZLLL();
        }
    }

    public void setProgressBackgroundColorSchemeResource(int i) {
        setProgressBackgroundColorSchemeColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), i));
    }

    public final void LJFF(float f) {
        float f2 = this.p;
        float f3 = f - f2;
        int i = this.d;
        if (f3 > i && !this.q) {
            this.o = f2 + i;
            this.q = true;
            this.w.b.LJIJJ = 76;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onStopNestedScroll(View view) {
        this.i.onStopNestedScroll(view);
        this.f6358m = false;
        float f = this.h;
        if (f > 0.0f) {
            LIZIZ(f);
            this.h = 0.0f;
        }
        stopNestedScroll();
    }

    public void setColorSchemeColors(int... iArr) {
        LIZ();
        MaterialProgressDrawable materialProgressDrawable = this.w;
        C2286281EUd c2286281EUd = materialProgressDrawable.b;
        c2286281EUd.LJIIIZ = iArr;
        c2286281EUd.LIZIZ(0);
        materialProgressDrawable.b.LIZIZ(0);
    }

    public void setColorSchemeResources(int... iArr) {
        Context context = getContext();
        int[] iArr2 = new int[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            iArr2[i] = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, iArr[i]);
        }
        setColorSchemeColors(iArr2);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.1EI6, android.view.animation.Animation] */
    public void setRefreshing(boolean z) {
        if (z && this.c != z) {
            this.c = z;
            this.A = false;
            C1EUS c1eus = this.E;
            this.w.b.LJIJJ = 255;
            ?? r2 = new Animation() { // from class: X.1EI6
                @Override // android.view.animation.Animation
                public final void applyTransformation(float f, Transformation transformation) {
                    DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = this.a;
                    doubleBallSwipeRefreshLayout.scrollTo(0, (int) (doubleBallSwipeRefreshLayout.e * f));
                }
            };
            this.x = r2;
            r2.setDuration(this.n);
            if (c1eus != null) {
                c1eus.onAnimationEnd(this.x);
            }
            this.f6359t.startAnimate();
            this.g.startScroll(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), 0, (int) (-this.e));
            return;
        }
        LJ(z, false);
    }

    public void setSize(int i) {
        if (i != 0 && i != 1) {
            return;
        }
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        if (i == 0) {
            this.B = (int) (displayMetrics.density * 56.0f);
        } else {
            this.B = (int) (displayMetrics.density * 40.0f);
        }
        this.w.LIZJ(i);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.1EUX] */
    public final void LIZIZ(float f) {
        if (f > this.e) {
            LJ(true, true);
            return;
        }
        this.c = false;
        MaterialProgressDrawable materialProgressDrawable = this.w;
        C2286281EUd c2286281EUd = materialProgressDrawable.b;
        c2286281EUd.LJ = 0.0f;
        c2286281EUd.LIZ();
        C2286281EUd c2286281EUd2 = materialProgressDrawable.b;
        c2286281EUd2.LJFF = 0.0f;
        c2286281EUd2.LIZ();
        final ?? r1 = new Animation.AnimationListener() { // from class: X.1EUX
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                this.a.getClass();
                final DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = this.a;
                doubleBallSwipeRefreshLayout.getClass();
                Animation animation2 = new Animation() { // from class: X.1EUY
                    @Override // android.view.animation.Animation
                    public final void applyTransformation(float f2, Transformation transformation) {
                        doubleBallSwipeRefreshLayout.setAnimationProgress(1.0f - f2);
                    }
                };
                doubleBallSwipeRefreshLayout.getClass();
                animation2.setDuration(150L);
            }
        };
        final C2286251EUa c2286251EUa = this.H;
        c2286251EUa.getClass();
        Animation.AnimationListener animationListener = new Animation.AnimationListener() { // from class: X.1EUW
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
                Animation.AnimationListener animationListener2 = r1;
                if (animationListener2 != null) {
                    animationListener2.onAnimationRepeat(animation);
                }
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
                Animation.AnimationListener animationListener2 = r1;
                if (animationListener2 != null) {
                    animationListener2.onAnimationStart(animation);
                }
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                Animation.AnimationListener animationListener2 = r1;
                if (animationListener2 != null) {
                    animationListener2.onAnimationEnd(animation);
                }
                c2286251EUa.LIZIZ(true);
            }
        };
        LIZIZ(false);
        reset();
        setDuration(200L);
        setInterpolator(this.s);
        animationListener.onAnimationEnd(this.F);
        C2286281EUd c2286281EUd3 = this.w.b;
        if (c2286281EUd3.LJIILJJIL) {
            c2286281EUd3.LJIILJJIL = false;
            c2286281EUd3.LIZ();
        }
        this.g.startScroll(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), 0, -GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), Math.abs(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) * 2));
        invalidate();
        this.f6359t.stopAnimate();
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0061  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            r6.LIZ()
            int r2 = androidx.core.view.MotionEventCompat.getActionMasked(r7)
            boolean r0 = r6.isEnabled()
            r3 = 0
            if (r0 == 0) goto L44
            android.view.View r0 = r6.a
            r1 = -1
            boolean r0 = androidx.core.view.ViewCompat.canScrollVertically(r0, r1)
            if (r0 != 0) goto L44
            boolean r0 = r6.c
            if (r0 != 0) goto L44
            boolean r0 = r6.f6358m
            if (r0 != 0) goto L44
            if (r2 == 0) goto L66
            r0 = 1
            if (r2 == r0) goto L61
            r0 = 2
            if (r2 == r0) goto L4f
            r0 = 3
            if (r2 == r0) goto L61
            r0 = 6
            if (r2 != r0) goto L42
            int r2 = androidx.core.view.MotionEventCompat.getActionIndex(r7)
            int r1 = r7.getPointerId(r2)
            int r0 = r6.r
            if (r1 != r0) goto L42
            if (r2 != 0) goto L3c
            r3 = 1
        L3c:
            int r0 = r7.getPointerId(r3)
            r6.r = r0
        L42:
            boolean r3 = r6.q
        L44:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            if (r0 == 0) goto L9a
            boolean r5 = r0.booleanValue()
            goto L7b
        L4f:
            int r0 = r6.r
            if (r0 == r1) goto L44
            int r0 = r7.findPointerIndex(r0)
            if (r0 < 0) goto L44
            float r0 = r7.getY(r0)
            r6.LJFF(r0)
            goto L42
        L61:
            r6.q = r3
            r6.r = r1
            goto L42
        L66:
            int r0 = r7.getPointerId(r3)
            r6.r = r0
            r6.q = r3
            int r0 = r7.findPointerIndex(r0)
            if (r0 < 0) goto L44
            float r0 = r7.getY(r0)
            r6.p = r0
            goto L42
        L7b:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L8d
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L8d
            if (r0 == 0) goto L99
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L8d
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L8d
            if (r0 == 0) goto L99
            defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> L8d
            return r5
        L8d:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.li.ch.ui.pul1.dou16"
            java.lang.String r0 = "com_bytedance_android_livesdk_chatroom_ui_pullrefresh_DoubleBallSwipeRefreshLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L99:
            return r5
        L9a:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.ui.pullrefresh.DoubleBallSwipeRefreshLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0081  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            int r1 = androidx.core.view.MotionEventCompat.getActionMasked(r7)
            boolean r0 = r6.isEnabled()
            r3 = 0
            if (r0 == 0) goto L45
            android.view.View r0 = r6.a
            r2 = -1
            boolean r0 = androidx.core.view.ViewCompat.canScrollVertically(r0, r2)
            if (r0 != 0) goto L45
            boolean r0 = r6.c
            if (r0 != 0) goto L45
            boolean r0 = r6.f6358m
            if (r0 != 0) goto L45
            r0 = 1
            if (r1 == 0) goto L9d
            r4 = 1056964608(0x3f000000, float:0.5)
            if (r1 == r0) goto L81
            r0 = 2
            if (r1 == r0) goto L5d
            r0 = 3
            if (r1 == r0) goto L81
            r0 = 5
            if (r1 == r0) goto L50
            r0 = 6
            if (r1 != r0) goto L44
            int r2 = androidx.core.view.MotionEventCompat.getActionIndex(r7)
            int r1 = r7.getPointerId(r2)
            int r0 = r6.r
            if (r1 != r0) goto L44
            if (r2 != 0) goto L3e
            r3 = 1
        L3e:
            int r0 = r7.getPointerId(r3)
            r6.r = r0
        L44:
            r3 = 1
        L45:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            if (r0 == 0) goto Lc5
            boolean r5 = r0.booleanValue()
            goto La6
        L50:
            int r0 = androidx.core.view.MotionEventCompat.getActionIndex(r7)
            if (r0 < 0) goto L45
            int r0 = r7.getPointerId(r0)
            r6.r = r0
            goto L44
        L5d:
            int r0 = r6.r
            int r0 = r7.findPointerIndex(r0)
            if (r0 < 0) goto L45
            float r2 = r7.getY(r0)
            r6.LJFF(r2)
            boolean r0 = r6.q
            if (r0 == 0) goto L44
            float r0 = r6.o
            float r2 = r2 - r0
            float r2 = r2 * r4
            r1 = 0
            int r0 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r0 <= 0) goto L7d
            r6.LIZJ(r2)
            goto L44
        L7d:
            r6.LIZJ(r1)
            goto L45
        L81:
            int r0 = r6.r
            int r1 = r7.findPointerIndex(r0)
            if (r1 < 0) goto L45
            boolean r0 = r6.q
            if (r0 == 0) goto L9a
            float r1 = r7.getY(r1)
            float r0 = r6.o
            float r1 = r1 - r0
            float r1 = r1 * r4
            r6.q = r3
            r6.LIZIZ(r1)
        L9a:
            r6.r = r2
            goto L45
        L9d:
            int r0 = r7.getPointerId(r3)
            r6.r = r0
            r6.q = r3
            goto L44
        La6:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Lb8
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Lb8
            if (r0 == 0) goto Lc4
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Lb8
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Lb8
            if (r0 == 0) goto Lc4
            defpackage.v2.LIZJ(r5, r7, r6)     // Catch: java.lang.Exception -> Lb8
            return r5
        Lb8:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.li.ch.ui.pul1.dou16"
            java.lang.String r0 = "com_bytedance_android_livesdk_chatroom_ui_pullrefresh_DoubleBallSwipeRefreshLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        Lc4:
            return r5
        Lc5:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.ui.pullrefresh.DoubleBallSwipeRefreshLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Type inference failed for: r0v25, types: [X.1EUU, android.view.animation.Animation] */
    /* JADX WARN: Type inference failed for: r0v52, types: [X.1EUU, android.view.animation.Animation] */
    public final void LIZJ(float f) {
        C1EUU c1euu;
        C1EUU c1euu2;
        C2286281EUd c2286281EUd = this.w.b;
        if (!c2286281EUd.LJIILJJIL) {
            c2286281EUd.LJIILJJIL = true;
            c2286281EUd.LIZ();
        }
        float f2 = f / this.e;
        float fMax = (((float) Math.max(Math.min(1.0f, Math.abs(f2)) - 0.4d, 0.0d)) * 5.0f) / 3.0f;
        float fAbs = Math.abs(f) - this.e;
        float f3 = this.v;
        double dMax = Math.max(0.0f, Math.min(fAbs, f3 * 2.0f) / f3) / 4.0f;
        float fPow = ((float) (dMax - Math.pow(dMax, 2.0d))) * 2.0f;
        if (f < this.e) {
            final int i = 76;
            if (this.w.b.LJIJJ > 76 && ((c1euu2 = this.y) == null || !c1euu2.hasStarted() || c1euu2.hasEnded())) {
                final int i2 = this.w.b.LJIJJ;
                ?? r0 = new Animation() { // from class: X.1EUU
                    @Override // android.view.animation.Animation
                    public final void applyTransformation(float f4, Transformation transformation) {
                        MaterialProgressDrawable materialProgressDrawable = this.c.w;
                        materialProgressDrawable.b.LJIJJ = (int) (i2 + ((i - r2) * f4));
                    }
                };
                r0.setDuration(300L);
                this.y = r0;
            }
        } else {
            final int i3 = 255;
            if (this.w.b.LJIJJ < 255 && ((c1euu = this.z) == null || !c1euu.hasStarted() || c1euu.hasEnded())) {
                final int i4 = this.w.b.LJIJJ;
                ?? r02 = new Animation() { // from class: X.1EUU
                    @Override // android.view.animation.Animation
                    public final void applyTransformation(float f4, Transformation transformation) {
                        MaterialProgressDrawable materialProgressDrawable = this.c.w;
                        materialProgressDrawable.b.LJIJJ = (int) (i4 + ((i3 - r2) * f4));
                    }
                };
                r02.setDuration(300L);
                this.z = r02;
            }
        }
        float fAtan = (float) Math.atan(f2);
        scrollTo(0, (int) ((-this.e) * fAtan));
        this.f6359t.setProgress(Math.max(0.0f, Math.min(1.0f, fAtan - 0.5f)));
        MaterialProgressDrawable materialProgressDrawable = this.w;
        float fMin = Math.min(0.8f, fMax * 0.8f);
        C2286281EUd c2286281EUd2 = materialProgressDrawable.b;
        c2286281EUd2.LJ = 0.0f;
        c2286281EUd2.LIZ();
        C2286281EUd c2286281EUd3 = materialProgressDrawable.b;
        c2286281EUd3.LJFF = fMin;
        c2286281EUd3.LIZ();
        MaterialProgressDrawable materialProgressDrawable2 = this.w;
        float fMin2 = Math.min(1.0f, fMax);
        C2286281EUd c2286281EUd4 = materialProgressDrawable2.b;
        if (fMin2 != c2286281EUd4.LJIILLIIL) {
            c2286281EUd4.LJIILLIIL = fMin2;
            c2286281EUd4.LIZ();
        }
        C2286281EUd c2286281EUd5 = this.w.b;
        c2286281EUd5.LJI = (((fMax * 0.4f) - 0.25f) + (fPow * 2.0f)) * 0.5f;
        c2286281EUd5.LIZ();
        LIZIZ(false);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedPreFling(float f, float f2) {
        return this.j.dispatchNestedPreFling(f, f2);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.a == null) {
            LIZ();
        }
        View view = this.a;
        if (view == null) {
            return;
        }
        try {
            view.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824));
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.pul1.dou16", "omea", "java/lang/IllegalStateException", ProfileManager.VERSION);
            if (this.f) {
                throw e;
            }
        }
        this.f6359t.measure(View.MeasureSpec.makeMeasureSpec(this.D, 1073741824), View.MeasureSpec.makeMeasureSpec(this.D, 1073741824));
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.1EUT] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.1E6j] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.1EUa] */
    public DoubleBallSwipeRefreshLayout(Context context, AttributeSet attributeSet) throws SecurityException {
        super(context, attributeSet);
        this.e = -1.0f;
        this.k = new int[2];
        this.l = new int[2];
        this.r = -1;
        this.E = new C1EUS(this);
        this.F = new Animation() { // from class: X.1EUT
            @Override // android.view.animation.Animation
            public final void applyTransformation(float f, Transformation transformation) {
                this.a.getClass();
                Math.abs(this.a.u);
                float f2 = 1.0f - f;
                C2286281EUd c2286281EUd = this.a.w.b;
                if (f2 != c2286281EUd.LJIILLIIL) {
                    c2286281EUd.LJIILLIIL = f2;
                    c2286281EUd.LIZ();
                }
            }
        };
        this.G = new Animation() { // from class: X.1E6j
            @Override // android.view.animation.Animation
            public final void applyTransformation(float f, Transformation transformation) {
                this.a.getClass();
            }
        };
        this.H = new C1EUZ() { // from class: X.1EUa
            @Override // X.C1EUZ
            public final void LIZ() {
            }
        };
        this.d = ViewConfiguration.get(context).getScaledTouchSlop();
        this.g = new Scroller(context, new AccelerateDecelerateInterpolator());
        this.n = getResources().getInteger(R.integer.config_mediumAnimTime);
        setWillNotDraw(false);
        this.s = new DecelerateInterpolator(2.0f);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        float f = displayMetrics.density;
        this.B = (int) (40.0f * f);
        this.C = (int) (f * 56.0f);
        this.D = (int) (f * 32.0f);
        MaterialProgressDrawable materialProgressDrawable = new MaterialProgressDrawable(getContext(), this);
        this.w = materialProgressDrawable;
        materialProgressDrawable.b.LJIL = -328966;
        ViewCompat.setChildrenDrawingOrderEnabled(this, true);
        int i = (int) (displayMetrics.density * 56.0f);
        this.v = i;
        this.e = i;
        this.i = new NestedScrollingParentHelper(this);
        this.j = new NestedScrollingChildHelper(this);
        setNestedScrollingEnabled(true);
        this.u = -this.B;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, I);
        setEnabled(typedArrayObtainStyledAttributes.getBoolean(0, true));
        typedArrayObtainStyledAttributes.recycle();
        this.f6359t = new LiveDoubleColorBallAnimationView(getContext());
        if (LiveInfraSettingKeys.LIVE_ANIMATION_LEAK.getValue().doubleColorBall) {
            this.f6359t.setStartAnimationAfterAttach(false);
        }
        addView(this.f6359t);
    }

    public final void LJ(boolean z, boolean z2) {
        getClass();
        if (this.c != z) {
            this.A = z2;
            LIZ();
            this.c = z;
            if (z) {
                C1EUS c1eus = this.E;
                LIZIZ(false);
                reset();
                setDuration(200L);
                setInterpolator(this.s);
                this.f6359t.setCycleBias(1);
                this.f6359t.startAnimate();
                this.g.startScroll(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), 0, (-GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this)) - this.C, Math.abs(((-GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this)) - this.C) * 2));
                invalidate();
                if (c1eus != null) {
                    c1eus.onAnimationEnd(this.F);
                    return;
                }
                return;
            }
            this.g.forceFinished(true);
            this.g.startScroll(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), 0, -GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), Math.abs(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) * 2));
            invalidate();
            this.f6359t.stopAnimate();
        }
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedFling(float f, float f2, boolean z) {
        return this.j.dispatchNestedFling(f, f2, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return dispatchNestedPreFling(f, f2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        this.i.onNestedScrollAccepted(view, view2, i);
        startNestedScroll(i & 2);
        this.h = 0.0f;
        this.f6358m = true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        if (isEnabled() && !this.c && (i & 2) != 0) {
            return true;
        }
        return false;
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return this.j.dispatchNestedPreScroll(i, i2, iArr, iArr2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        return dispatchNestedFling(f, f2, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        if (i2 > 0) {
            float f = this.h;
            if (f > 0.0f) {
                float f2 = i2;
                if (f2 > f) {
                    iArr[1] = i2 - ((int) f);
                    this.h = 0.0f;
                } else {
                    this.h = f - f2;
                    iArr[1] = i2;
                }
                LIZJ(this.h);
            }
        }
        int[] iArr2 = this.k;
        if (dispatchNestedPreScroll(i - iArr[0], i2 - iArr[1], iArr2, null)) {
            iArr[0] = iArr[0] + iArr2[0];
            iArr[1] = iArr[1] + iArr2[1];
        }
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return this.j.dispatchNestedScroll(i, i2, i3, i4, iArr);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        dispatchNestedScroll(i, i2, i3, i4, this.l);
        if (i4 + this.l[1] < 0 && !ViewCompat.canScrollVertically(this.a, -1)) {
            float fAbs = this.h + Math.abs(r6);
            this.h = fAbs;
            LIZJ(fAbs);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) throws Exception {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() == 0) {
            return;
        }
        if (this.a == null) {
            LIZ();
        }
        View view = this.a;
        if (view == null) {
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        try {
            view.layout(paddingLeft, paddingTop, ((measuredWidth - getPaddingLeft()) - getPaddingRight()) + paddingLeft, ((measuredHeight - getPaddingTop()) - getPaddingBottom()) + paddingTop);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.pul1.dou16", "olay", "java/lang/Exception", ProfileManager.VERSION);
            if (this.f) {
                throw e;
            }
        }
        int measuredWidth2 = this.f6359t.getMeasuredWidth();
        int i5 = (measuredWidth - measuredWidth2) / 2;
        this.f6359t.layout(i5, -((this.C + this.f6359t.getMeasuredHeight()) / 2), measuredWidth2 + i5, 0);
    }
}
