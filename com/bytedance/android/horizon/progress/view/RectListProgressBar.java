package com.bytedance.android.horizon.progress.view;

import X.C0XNL;
import X.C1660600tCp;
import X.C1667440tNr;
import X.InterfaceC1076310e0Q;
import X.InterfaceC1661340tE1;
import X.RunnableC1667450tNs;
import Y.ACListenerS7S0101000_2;
import Y.AUListenerS21S0101000_2;
import Y.AUListenerS2S0102000_2;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.Scroller;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class RectListProgressBar extends LinearLayout implements InterfaceC1661340tE1 {
    public float A;
    public InterfaceC1076310e0Q B;
    public boolean C;
    public boolean D;
    public final RunnableC1667450tNs E;
    public int a;
    public final Context b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public final float i;
    public float j;
    public C1660600tCp k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f5546m;
    public float n;
    public int o;
    public int p;
    public boolean q;
    public Function1<? super Boolean, Unit> r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final Scroller f5547t;
    public StyleEdgeTransparentView u;
    public MaskState v;
    public boolean w;
    public final int x;
    public final int y;
    public float z;

    public enum MaskState {
        NONE,
        ONLY_LEFT,
        ONLY_RIGHT,
        BOTH_SIDES
    }

    public RectListProgressBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
    }

    @Override // X.InterfaceC1661340tE1
    public View getRealView() {
        return this;
    }

    @Override // X.InterfaceC1661340tE1, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
    }

    @Override // X.InterfaceC1661340tE1, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
    }

    @Override // X.InterfaceC1661340tE1, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
    }

    public final Function1<Boolean, Unit> getOnProgressBarSelected() {
        return this.r;
    }

    public int getPosition() {
        return this.c;
    }

    public final boolean getShouldTriggerProgressbar() {
        return this.w;
    }

    public final void LJFF() {
        this.f = 0;
        this.g = RangesKt___RangesKt.coerceAtMost(this.e - 1, getChildCount() - 1);
    }

    public final void LIZLLL() {
        int childCount = getChildCount();
        int i = 0;
        while (i < childCount) {
            View child = getChildAt(i);
            Intrinsics.checkNotNullExpressionValue(child, "child");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("图片");
            i++;
            sb.append(i);
            sb.append("，按钮");
            child.setContentDescription(StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC1661340tE1
    public final void reset() {
        this.c = 0;
        this.o = 0;
        this.p = 0;
        this.j = this.i;
        if (this.f5546m) {
            this.s = false;
            this.h = 0;
            this.a = 0;
            LJFF();
            scrollTo(0, 0);
        }
        h0(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
    }

    @Override // android.view.View
    public final void computeScroll() {
        if (this.s && this.f5546m) {
            if (this.f5547t.computeScrollOffset()) {
                scrollTo(this.f5547t.getCurrX(), this.f5547t.getCurrY());
                postInvalidate();
                return;
            }
            int i = (int) (this.f * (this.o + this.j));
            int iMin = Math.min(this.h, i);
            scrollTo(iMin, 0);
            this.a = iMin - i;
            LIZIZ();
            return;
        }
        super.computeScroll();
    }

    public final void LIZIZ() {
        MaskState maskState;
        StyleEdgeTransparentView styleEdgeTransparentView;
        MaskState maskState2 = this.v;
        int i = this.c;
        if (this.s && this.f5546m) {
            if (i >= getChildCount() - 5) {
                maskState = MaskState.ONLY_LEFT;
            } else if (i >= this.e - 5) {
                maskState = MaskState.BOTH_SIDES;
            } else {
                maskState = MaskState.ONLY_RIGHT;
            }
        } else {
            maskState = MaskState.NONE;
        }
        this.v = maskState;
        if ((maskState2 != maskState || this.a != 0) && (styleEdgeTransparentView = this.u) != null) {
            int i2 = C1667440tNr.LIZ[maskState.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 == 4) {
                            styleEdgeTransparentView.b = styleEdgeTransparentView.j;
                            styleEdgeTransparentView.invalidate();
                        }
                    } else {
                        styleEdgeTransparentView.b = styleEdgeTransparentView.i | styleEdgeTransparentView.h;
                        styleEdgeTransparentView.invalidate();
                    }
                } else {
                    styleEdgeTransparentView.b = styleEdgeTransparentView.i;
                    styleEdgeTransparentView.invalidate();
                }
            } else {
                styleEdgeTransparentView.b = styleEdgeTransparentView.h;
                styleEdgeTransparentView.invalidate();
            }
            C1660600tCp c1660600tCp = this.k;
            if (c1660600tCp != null) {
                float f = c1660600tCp.LIZJ;
                if (f >= 0.0f) {
                    styleEdgeTransparentView.setLeftDrawSize(f);
                    styleEdgeTransparentView.setRightDrawSize(f);
                    return;
                }
            }
            styleEdgeTransparentView.setLeftDrawSize((this.o + this.j) - this.a);
            styleEdgeTransparentView.setRightDrawSize((this.o + this.j) * 3);
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    public final void setClickEnabled(boolean z) {
        this.q = z;
    }

    public final void setIsTouchable(boolean z) {
        this.D = z;
    }

    public final void setOnProgressBarSelected(Function1<? super Boolean, Unit> function1) {
        this.r = function1;
    }

    public final void setShouldTriggerProgressbar(boolean z) {
        this.w = z;
    }

    @Override // X.InterfaceC1661340tE1
    public void setPosition(int i) {
        hB(i, 0.0f, true, 300L);
        hB(i, 1.0f, true, 300L);
    }

    public final void setProgressBarConfig(C1660600tCp c1660600tCp) {
        boolean z;
        this.k = c1660600tCp;
        if (c1660600tCp != null && (z = c1660600tCp.LIZIZ)) {
            this.f5546m = z;
        }
    }

    public void setProgressBarGestureListener(InterfaceC1076310e0Q listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.B = listener;
        setClickable(true);
    }

    public final void setMaskView(View view) {
        if (view instanceof StyleEdgeTransparentView) {
            StyleEdgeTransparentView styleEdgeTransparentView = (StyleEdgeTransparentView) view;
            this.u = styleEdgeTransparentView;
            if (styleEdgeTransparentView != null) {
                styleEdgeTransparentView.b = styleEdgeTransparentView.j;
                styleEdgeTransparentView.invalidate();
            }
        }
    }

    public final void h0(int i) {
        float f;
        float f2;
        int childCount = getChildCount();
        this.d = i;
        if (i > this.c) {
            for (int i2 = 0; i2 < i; i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof RectProgressBar) {
                    if (i2 < i) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.0f;
                    }
                    ((RectProgressBar) childAt).LIZIZ(f2, false);
                }
            }
            return;
        }
        while (true) {
            childCount--;
            if (childCount >= 0) {
                View childAt2 = getChildAt(childCount);
                if (childAt2 instanceof RectProgressBar) {
                    if (childCount >= i) {
                        f = 0.0f;
                    } else {
                        f = 1.0f;
                    }
                    ((RectProgressBar) childAt2).LIZIZ(f, false);
                }
            } else {
                return;
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean zOnInterceptTouchEvent;
        if (this.D) {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        } else {
            zOnInterceptTouchEvent = false;
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.hor.progress.v.RectListProgressBar", "com_bytedance_android_horizon_progress_view_RectListProgressBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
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
                CatcherTrace.reportThrowable(e, "c.b.a.hor.progress.v.RectListProgressBar", "com_bytedance_android_horizon_progress_view_RectListProgressBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(int r8) {
        /*
            r7 = this;
            if (r8 > 0) goto L3
            return
        L3:
            float r0 = r7.i
            r7.j = r0
            int r2 = r7.getMeasuredWidth()
            if (r2 > 0) goto Le
            return
        Le:
            int r0 = r7.getMeasuredHeight()
            r7.p = r0
            float r6 = (float) r2
            float r4 = r7.j
            int r0 = r8 + (-1)
            float r5 = (float) r0
            float r0 = r4 * r5
            float r1 = r6 - r0
            float r0 = (float) r8
            float r1 = r1 / r0
            int r3 = (int) r1
            r7.o = r3
            r0 = 0
            r7.s = r0
            float r0 = (float) r3
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 < 0) goto L36
            float r1 = (float) r3
            float r0 = r7.n
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 >= 0) goto L6e
            boolean r0 = r7.f5546m
            if (r0 == 0) goto L6e
        L36:
            boolean r0 = r7.f5546m
            r4 = 1
            if (r0 == 0) goto L7f
            float r0 = (float) r3
            float r1 = r7.n
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 >= 0) goto L7f
            int r3 = (int) r1
            r7.o = r3
            float r0 = r7.i
            int r0 = (int) r0
            float r2 = (float) r0
            r7.j = r2
            r7.s = r4
            float r1 = r6 + r2
            float r0 = (float) r3
            float r0 = r0 + r2
            float r1 = r1 / r0
            int r0 = (int) r1
            r7.e = r0
            int r3 = r3 * r8
            float r0 = (float) r3
            float r2 = r2 * r5
            float r0 = r0 + r2
            float r0 = r0 - r6
            int r0 = (int) r0
            r7.h = r0
            r7.LJFF()
            int r2 = r7.d
            int r1 = r7.c
            if (r2 == r1) goto L72
            X.0tNt r0 = new X.0tNt
            r0.<init>()
            t.TimonTransmit.android_view_View_post(r7, r0)
        L6e:
            r7.LIZIZ()
            return
        L72:
            boolean r0 = r7.l
            if (r0 == 0) goto L6e
            X.0tNp r0 = new X.0tNp
            r0.<init>()
            t.TimonTransmit.android_view_View_post(r7, r0)
            goto L6e
        L7f:
            int r0 = r8 * 2
            int r0 = r0 - r4
            int r2 = r2 / r0
            int r0 = r2 + 1
            r7.o = r0
            float r0 = (float) r0
            r7.j = r0
            goto L6e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.horizon.progress.view.RectListProgressBar.LIZ(int):void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        InterfaceC1076310e0Q interfaceC1076310e0Q = this.B;
        if (interfaceC1076310e0Q != null && interfaceC1076310e0Q.LJLI()) {
            int actionMasked = ev.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                        if (actionMasked != 3) {
                            if (this.C || super.dispatchTouchEvent(ev)) {
                                return true;
                            }
                            return false;
                        }
                    } else {
                        float fAbs = Math.abs(ev.getRawX() - this.z);
                        if (this.D && fAbs > this.x && Math.abs(ev.getRawY() - this.A) < fAbs) {
                            this.w = true;
                        }
                        if (fAbs > this.x && this.w) {
                            if (!this.D) {
                                return false;
                            }
                            InterfaceC1076310e0Q interfaceC1076310e0Q2 = this.B;
                            if (interfaceC1076310e0Q2 != null) {
                                interfaceC1076310e0Q2.onMove(ev);
                            }
                            this.C = true;
                        }
                        super.dispatchTouchEvent(ev);
                        return this.C;
                    }
                }
                if (this.C) {
                    InterfaceC1076310e0Q interfaceC1076310e0Q3 = this.B;
                    if (interfaceC1076310e0Q3 != null) {
                        ev.getActionMasked();
                        interfaceC1076310e0Q3.LJIILIIL(ev);
                    }
                    Handler handler = getHandler();
                    if (handler != null) {
                        QmiHandler.removeCallbacks2(handler, this.E);
                    }
                }
                this.w = false;
                if (this.C || super.dispatchTouchEvent(ev)) {
                    return true;
                }
                return false;
            }
            this.z = ev.getRawX();
            this.A = ev.getRawY();
            InterfaceC1076310e0Q interfaceC1076310e0Q4 = this.B;
            if (interfaceC1076310e0Q4 != null) {
                interfaceC1076310e0Q4.onDown(ev);
            }
            Handler handler2 = getHandler();
            if (handler2 != null) {
                handler2.postDelayed(this.E, this.y);
            }
            this.C = false;
            return super.dispatchTouchEvent(ev);
        }
        return super.dispatchTouchEvent(ev);
    }

    @Override // X.InterfaceC1661340tE1
    public final void show(final int i) {
        View childAt;
        int childCount = getChildCount();
        if (childCount == i) {
            return;
        }
        if (childCount > 0 && !this.l) {
            if (childCount < i) {
                int childCount2 = getChildCount();
                if (i > childCount2) {
                    if (this.f5546m) {
                        this.c = 0;
                    }
                    View childAt2 = getChildAt(childCount2 - 1);
                    if (childAt2 != null) {
                        for (int i2 = childCount2; i2 < i; i2++) {
                            addView(LIZJ(i2, i));
                        }
                        LIZ(i);
                        ViewGroup.LayoutParams layoutParams = childAt2.getLayoutParams();
                        if (layoutParams != null) {
                            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                            int i3 = (int) this.j;
                            layoutParams2.rightMargin = i3;
                            layoutParams2.setMarginEnd(i3);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(childAt2, layoutParams2);
                            float measuredWidth = childAt2.getMeasuredWidth();
                            float f = this.o;
                            ValueAnimator valueAnimatorOfFloat = ObjectAnimator.ofFloat(measuredWidth, f);
                            Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat, "ObjectAnimator.ofFloat(originalWidth, targetWidth)");
                            valueAnimatorOfFloat.addUpdateListener(new AUListenerS21S0101000_2(this, childCount2, 0));
                            ValueAnimator valueAnimatorOfFloat2 = ObjectAnimator.ofFloat(0.0f, f);
                            Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat2, "ObjectAnimator.ofFloat(0F, targetWidth)");
                            valueAnimatorOfFloat2.addUpdateListener(new AUListenerS2S0102000_2(this, childCount2, i, 0));
                            AnimatorSet animatorSet = new AnimatorSet();
                            animatorSet.play(valueAnimatorOfFloat).with(valueAnimatorOfFloat2);
                            animatorSet.start();
                            return;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    }
                    return;
                }
                return;
            }
            final int childCount3 = getChildCount();
            if (i < childCount3 && (childAt = getChildAt(i - 1)) != null) {
                if (this.f5546m) {
                    this.c = 0;
                }
                LIZ(i);
                ViewGroup.LayoutParams layoutParams3 = childAt.getLayoutParams();
                if (layoutParams3 != null) {
                    LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
                    layoutParams4.rightMargin = 0;
                    layoutParams4.setMarginEnd(0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(childAt, layoutParams4);
                    float measuredWidth2 = childAt.getMeasuredWidth();
                    ValueAnimator valueAnimatorOfFloat3 = ObjectAnimator.ofFloat(measuredWidth2, this.o);
                    Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat3, "ObjectAnimator.ofFloat(originalWidth, targetWidth)");
                    valueAnimatorOfFloat3.addUpdateListener(new AUListenerS21S0101000_2(this, i, 1));
                    ValueAnimator valueAnimatorOfFloat4 = ObjectAnimator.ofFloat(measuredWidth2, 0.0f);
                    Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat4, "ObjectAnimator.ofFloat(originalWidth, 0F)");
                    valueAnimatorOfFloat4.addUpdateListener(new AUListenerS2S0102000_2(this, i, childCount3, 1));
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    animatorSet2.play(valueAnimatorOfFloat4).with(valueAnimatorOfFloat3);
                    TimonTransmit.android_animation_Animator_addListener(animatorSet2, new Animator.AnimatorListener() { // from class: X.0tNq
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            int i4 = childCount3 - 1;
                            int i5 = i;
                            if (i4 < i5) {
                                return;
                            }
                            while (true) {
                                View childAt3 = this.a.getChildAt(i4);
                                if (childAt3 != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.a, childAt3);
                                }
                                if (i4 != i5) {
                                    i4--;
                                } else {
                                    return;
                                }
                            }
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            int i4 = childCount3 - 1;
                            int i5 = i;
                            if (i4 < i5) {
                                return;
                            }
                            while (true) {
                                View childAt3 = this.a.getChildAt(i4);
                                if (childAt3 != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.a, childAt3);
                                }
                                if (i4 != i5) {
                                    i4--;
                                } else {
                                    return;
                                }
                            }
                        }
                    });
                    animatorSet2.start();
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            }
            return;
        }
        reset();
        LIZ(i);
        for (int i4 = 0; i4 < i; i4++) {
            addView(LIZJ(i4, i));
        }
    }

    public final RectProgressBar LIZJ(int i, int i2) {
        Context mContext = this.b;
        Intrinsics.checkNotNullExpressionValue(mContext, "mContext");
        RectProgressBar rectProgressBar = new RectProgressBar(mContext);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        layoutParams.width = this.o;
        if (i < i2 - 1) {
            int i3 = (int) this.j;
            layoutParams.rightMargin = i3;
            layoutParams.setMarginEnd(i3);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(rectProgressBar, layoutParams);
        C1660600tCp c1660600tCp = this.k;
        if (c1660600tCp != null) {
            rectProgressBar.setProgressBarConfig(c1660600tCp);
        }
        if (this.q) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(rectProgressBar, new ACListenerS7S0101000_2(i, this, 3));
        }
        return rectProgressBar;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int childCount = getChildCount();
        if (childCount > 0) {
            LIZ(childCount);
            int i3 = 0;
            do {
                View childAt = getChildAt(i3);
                if (childAt != null) {
                    ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                    if (layoutParams != null) {
                        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                        layoutParams2.height = this.p;
                        layoutParams2.width = this.o;
                        if (i3 < childCount - 1) {
                            float f = this.j;
                            layoutParams2.rightMargin = (int) f;
                            layoutParams2.setMarginEnd((int) f);
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(childAt, layoutParams2);
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    }
                }
                i3++;
            } while (i3 < childCount);
            this.l = false;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.0tNs] */
    public RectListProgressBar(Context ctx, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        super(ctx, attributeSet, 0);
        this.b = getContext();
        Resources resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem();
        Intrinsics.checkNotNullExpressionValue(resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem, "Resources.getSystem()");
        float fApplyDimension = TypedValue.applyDimension(1, 3.0f, resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem.getDisplayMetrics());
        this.i = fApplyDimension;
        this.j = fApplyDimension;
        this.l = true;
        this.f5546m = true;
        Resources resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem();
        Intrinsics.checkNotNullExpressionValue(resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem2, "Resources.getSystem()");
        this.n = Math.max(3.0f, TypedValue.applyDimension(1, 3.0f, resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem2.getDisplayMetrics()));
        this.f5547t = new Scroller(ctx);
        this.v = MaskState.NONE;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        Intrinsics.checkNotNullExpressionValue(viewConfiguration, "ViewConfiguration.get(context)");
        this.x = viewConfiguration.getScaledTouchSlop();
        this.y = ViewConfiguration.getLongPressTimeout();
        this.D = true;
        this.E = new Runnable() { // from class: X.0tNs
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC1076310e0Q interfaceC1076310e0Q = this.a.B;
                if (interfaceC1076310e0Q != null) {
                    interfaceC1076310e0Q.onLongPress();
                }
                this.a.C = true;
            }
        };
    }

    public final void LJ(int i, int i2, boolean z) {
        int iMax;
        if (this.s && this.f5546m) {
            int childCount = getChildCount() - 1;
            int i3 = i2 - i;
            if (i3 > 0) {
                iMax = Math.min(Math.max(0, (i2 - this.g) + 5), childCount - this.g);
            } else {
                if (i3 < 0) {
                    iMax = Math.max(-this.f, Math.min(0, (i2 - this.g) + 5));
                }
                this.c = i2;
            }
            if (iMax != 0) {
                this.f += iMax;
                this.g += iMax;
                float f = (this.o + this.j) * iMax;
                if (z) {
                    int scrollX = (int) f;
                    if (i2 == 0) {
                        LJFF();
                        scrollTo(0, 0);
                    } else {
                        int scrollX2 = getScrollX() + scrollX;
                        int i4 = this.h;
                        if (scrollX2 > i4) {
                            scrollX = i4 - getScrollX();
                        }
                        this.f5547t.startScroll(getScrollX(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), scrollX, 0);
                        invalidate();
                    }
                } else {
                    scrollTo(this.h, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
                }
            }
            this.c = i2;
        }
    }

    @Override // X.InterfaceC1661340tE1
    public final void hB(int i, float f, boolean z, long j) {
        this.d = i;
        if (this.c != i) {
            if (f == 1.0f) {
                setPosition(i);
            } else {
                h0(i);
            }
            LJ(this.c, i, true);
            this.c = i;
            hB(i, 0.0f, true, 300L);
            hB(i, f, true, 300L);
        } else {
            int childCount = getChildCount();
            for (int i2 = i + 1; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof RectProgressBar) {
                    ((RectProgressBar) childAt).LIZIZ(0.0f, false);
                }
            }
            for (int i3 = 0; i3 < i; i3++) {
                View childAt2 = getChildAt(i3);
                if (childAt2 instanceof RectProgressBar) {
                    ((RectProgressBar) childAt2).LIZIZ(1.0f, false);
                }
            }
            int childCount2 = getChildCount();
            if (i >= 0 && childCount2 > i) {
                View childAt3 = getChildAt(i);
                if (childAt3 instanceof RectProgressBar) {
                    RectProgressBar rectProgressBar = (RectProgressBar) childAt3;
                    rectProgressBar.setAnimationInterval(j);
                    rectProgressBar.LIZIZ(f, z);
                }
            }
        }
        this.c = i;
    }
}
