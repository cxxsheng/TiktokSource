package com.bytedance.android.livesdk.chatroom.replay.cache.ui.customui;

import X.C0X26;
import X.C0XNL;
import Y.AUListenerS205S0100000_20;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public class SwipeMenuLayout extends ViewGroup {
    public static boolean u;
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public View g;
    public final PointF h;
    public boolean i;
    public final PointF j;
    public boolean k;
    public SwipeMenuLayout l;

    /* renamed from: m, reason: collision with root package name */
    public VelocityTracker f6287m;
    public C0X26 n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public ValueAnimator s;

    /* renamed from: t, reason: collision with root package name */
    public ValueAnimator f6288t;

    public SwipeMenuLayout getViewCache() {
        return this.l;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        SwipeMenuLayout swipeMenuLayout = this.l;
        if (this == swipeMenuLayout) {
            swipeMenuLayout.LIZIZ();
            this.l = null;
        }
        super.onDetachedFromWindow();
    }

    public final void LIZ() {
        ValueAnimator valueAnimator = this.f6288t;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f6288t.cancel();
        }
        ValueAnimator valueAnimator2 = this.s;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            this.s.cancel();
        }
    }

    @Override // android.view.View
    public final boolean performLongClick() {
        if (Math.abs(getScrollX()) > this.a) {
            return false;
        }
        return super.performLongClick();
    }

    public final void LIZIZ() {
        this.l = null;
        View view = this.g;
        if (view != null) {
            view.setLongClickable(true);
        }
        LIZ();
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(getScrollX(), 0);
        this.f6288t = valueAnimatorOfInt;
        if (valueAnimatorOfInt != null) {
            valueAnimatorOfInt.addUpdateListener(new AUListenerS205S0100000_20(this, 9));
            this.f6288t.setInterpolator(new AccelerateInterpolator());
            TimonTransmit.android_animation_Animator_addListener(this.f6288t, new AnimatorListenerAdapter() { // from class: X.0X25
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    this.a.getClass();
                }
            });
            this.f6288t.setDuration(300L).start();
        }
    }

    public final void LIZJ() {
        int i;
        this.l = this;
        View view = this.g;
        if (view != null) {
            view.setLongClickable(false);
        }
        LIZ();
        int[] iArr = new int[2];
        iArr[0] = getScrollX();
        if (this.r) {
            i = this.e;
        } else {
            i = -this.e;
        }
        iArr[1] = i;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(iArr);
        this.s = valueAnimatorOfInt;
        if (valueAnimatorOfInt != null) {
            valueAnimatorOfInt.addUpdateListener(new AUListenerS205S0100000_20(this, 8));
            this.s.setInterpolator(new OvershootInterpolator());
            TimonTransmit.android_animation_Animator_addListener(this.s, new AnimatorListenerAdapter() { // from class: X.0X24
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    this.a.getClass();
                    C0X26 c0x26 = this.a.n;
                    if (c0x26 != null) {
                        c0x26.onShow();
                    }
                }
            });
            this.s.setDuration(300L).start();
        }
    }

    public void setShowListener(C0X26 c0x26) {
        this.n = c0x26;
    }

    public void setSwipeEnable(boolean z) {
        this.o = z;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.ca.ui.customui.SwipeMenuLayout", "com_bytedance_android_livesdk_chatroom_replay_cache_ui_customui_SwipeMenuLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007c  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            boolean r0 = r6.o
            if (r0 == 0) goto L7c
            int r1 = r7.getAction()
            r2 = 1
            if (r1 == r2) goto L2d
            r0 = 2
            if (r1 != r0) goto L77
            float r1 = r7.getRawX()
            android.graphics.PointF r0 = r6.j
            float r0 = r0.x
            float r1 = r1 - r0
            float r1 = java.lang.Math.abs(r1)
            int r0 = r6.a
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L77
        L22:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            if (r0 == 0) goto La0
            boolean r5 = r0.booleanValue()
            goto L81
        L2d:
            boolean r0 = r6.r
            if (r0 == 0) goto L53
            int r1 = r6.getScrollX()
            int r0 = r6.a
            if (r1 <= r0) goto L72
            float r3 = r7.getX()
            int r1 = r6.getWidth()
            int r0 = r6.getScrollX()
            int r1 = r1 - r0
            float r0 = (float) r1
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 >= 0) goto L72
            boolean r0 = r6.i
            if (r0 == 0) goto L22
            r6.LIZIZ()
            goto L22
        L53:
            int r0 = r6.getScrollX()
            int r1 = -r0
            int r0 = r6.a
            if (r1 <= r0) goto L72
            float r1 = r7.getX()
            int r0 = r6.getScrollX()
            int r0 = -r0
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L72
            boolean r0 = r6.i
            if (r0 == 0) goto L22
            r6.LIZIZ()
            goto L22
        L72:
            boolean r0 = r6.k
            if (r0 == 0) goto L77
            goto L22
        L77:
            boolean r0 = r6.q
            if (r0 == 0) goto L7c
            goto L22
        L7c:
            boolean r2 = super.onInterceptTouchEvent(r7)
            goto L22
        L81:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L93
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L93
            if (r0 == 0) goto L9f
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L93
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L93
            if (r0 == 0) goto L9f
            defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> L93
            return r5
        L93:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.li.ch.rep2.ca.ui.customui.SwipeMenuLayout"
            java.lang.String r0 = "com_bytedance_android_livesdk_chatroom_replay_cache_ui_customui_SwipeMenuLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L9f:
            return r5
        La0:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.replay.cache.ui.customui.SwipeMenuLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00a4  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchTouchEvent(android.view.MotionEvent r6) {
        /*
            Method dump skipped, instructions count: 349
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.replay.cache.ui.customui.SwipeMenuLayout.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwipeMenuLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.h = new PointF();
        this.i = true;
        this.j = new PointF();
        this.a = ViewConfiguration.get(context).getScaledTouchSlop();
        this.b = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        this.o = true;
        this.p = true;
        this.r = true;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040754, R.attr.__res_0x7f04082b, R.attr.__res_0x7f040d2c}, 0, 0);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            if (index == 2) {
                this.o = typedArrayObtainStyledAttributes.getBoolean(index, true);
            } else if (index == 0) {
                this.p = typedArrayObtainStyledAttributes.getBoolean(index, true);
            } else if (index == 1) {
                this.r = typedArrayObtainStyledAttributes.getBoolean(index, true);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z;
        super.onMeasure(i, i2);
        setClickable(true);
        this.e = 0;
        this.d = 0;
        int childCount = getChildCount();
        if (View.MeasureSpec.getMode(i2) != 1073741824) {
            z = true;
        } else {
            z = false;
        }
        int measuredWidth = 0;
        boolean z2 = false;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            childAt.setClickable(true);
            if (childAt.getVisibility() != 8) {
                measureChild(childAt, i, i2);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
                this.d = Math.max(this.d, childAt.getMeasuredHeight());
                if (z && marginLayoutParams.height == -1) {
                    z2 = true;
                }
                if (i3 > 0) {
                    this.e += childAt.getMeasuredWidth();
                } else {
                    this.g = childAt;
                    measuredWidth = childAt.getMeasuredWidth();
                }
            }
        }
        setMeasuredDimension(getPaddingLeft() + getPaddingRight() + measuredWidth, this.d + getPaddingTop() + getPaddingBottom());
        this.f = (this.e * 4) / 10;
        if (z2) {
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt2 = getChildAt(i4);
                if (childAt2.getVisibility() != 8) {
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) childAt2.getLayoutParams();
                    if (marginLayoutParams2.height == -1) {
                        int i5 = marginLayoutParams2.width;
                        marginLayoutParams2.width = childAt2.getMeasuredWidth();
                        measureChildWithMargins(childAt2, i, 0, iMakeMeasureSpec, 0);
                        marginLayoutParams2.width = i5;
                    }
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingLeft2 = getPaddingLeft();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                if (i5 == 0 || this.r) {
                    childAt.layout(paddingLeft, getPaddingTop(), childAt.getMeasuredWidth() + paddingLeft, getPaddingTop() + childAt.getMeasuredHeight());
                    int measuredWidth = childAt.getMeasuredWidth();
                    paddingLeft += measuredWidth;
                } else {
                    childAt.layout(paddingLeft2 - childAt.getMeasuredWidth(), getPaddingTop(), paddingLeft2, getPaddingTop() + childAt.getMeasuredHeight());
                    paddingLeft2 -= childAt.getMeasuredWidth();
                }
            }
        }
    }
}
