package com.bytedance.android.ec.core.sku;

import X.C0XNL;
import X.RunnableC351130Diu;
import Y.AUListenerS163S0300000_7;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.sku.CommonMarqueeView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public final class CommonMarqueeView extends FrameLayout {
    public boolean a;
    public int b;
    public int c;
    public int d;
    public float e;
    public Function1<? super View, Unit> f;
    public boolean g;
    public int h;
    public final TransmitHandler i;
    public final RunnableC351130Diu j;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CommonMarqueeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LIZLLL();
    }

    public final void LIZLLL() {
        QmiHandler.removeCallbacks2(this.i, this.j);
        this.g = false;
    }

    public final void LIZJ() {
        if (getChildCount() > 1 && !this.g) {
            this.g = true;
            LIZ();
            this.i.postDelayed(this.j, (long) this.e);
        }
    }

    public final void LIZ() {
        int i = 0;
        for (Object obj : ViewKt.getChildren(this)) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            View view = (View) obj;
            int i3 = this.h;
            if (i != i3 && i != i3 % getChildCount()) {
                view.setVisibility(8);
            } else {
                view.setVisibility(0);
                view.setTranslationY(0.0f);
            }
            i = i2;
        }
    }

    public final void LIZIZ() {
        int width;
        if (getChildCount() > 1) {
            final int childCount = (this.h + 1) % getChildCount();
            View childAt = getChildAt(this.h % getChildCount());
            View childAt2 = getChildAt(childCount);
            if (this.a && childAt.getTop() != 0) {
                childAt.setTranslationY(0.0f);
            }
            int i = 0;
            for (Object obj : ViewKt.getChildren(this)) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                View view = (View) obj;
                int i3 = this.h;
                if (i != i3 && i != (i3 + 1) % getChildCount()) {
                    view.setVisibility(8);
                } else {
                    view.setVisibility(0);
                }
                i = i2;
            }
            int[] iArr = new int[2];
            iArr[0] = 0;
            if (this.a) {
                width = childAt.getHeight();
            } else {
                width = childAt.getWidth();
            }
            iArr[1] = width + this.b;
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(iArr);
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new Animator.AnimatorListener() { // from class: X.0Div
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.h = childCount;
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    CommonMarqueeView commonMarqueeView = this.a;
                    Function1<? super View, Unit> function1 = commonMarqueeView.f;
                    if (function1 != null) {
                        View childAt3 = commonMarqueeView.getChildAt(commonMarqueeView.h);
                        Intrinsics.checkNotNullExpressionValue(childAt3, "getChildAt(...)");
                        function1.invoke(childAt3);
                    }
                }
            });
            valueAnimatorOfInt.setDuration(this.c);
            valueAnimatorOfInt.addUpdateListener(new AUListenerS163S0300000_7(this, childAt, childAt2, 0));
            valueAnimatorOfInt.start();
        }
    }

    public final void setInterval(int i) {
        this.d = i;
    }

    public final void setItemSpacing(int i) {
        this.b = i;
    }

    public final void setOnViewExposedListener(Function1<? super View, Unit> function1) {
        this.f = function1;
    }

    public final void setOrientation(boolean z) {
        this.a = z;
    }

    public final void setScrollDuration(int i) {
        this.c = i;
    }

    public final void setStartDelay(float f) {
        this.e = f;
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.sk.CommonMarqueeView", "com_bytedance_android_ec_core_sku_CommonMarqueeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int childCount = getChildCount();
        int iMax = 0;
        int iMax2 = 0;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            measureChild(childAt, i, i2);
            iMax = Math.max(iMax, childAt.getMeasuredWidth());
            iMax2 = Math.max(iMax2, childAt.getMeasuredHeight());
        }
        setMeasuredDimension(iMax + getPaddingLeft() + getPaddingRight(), iMax2 + getPaddingTop() + getPaddingBottom());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0Diu] */
    public CommonMarqueeView(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        this.a = true;
        this.b = 20;
        this.c = 400;
        this.d = 3000;
        this.e = 3000.0f;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new FrameLayout.LayoutParams(-1, -1));
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CommonMarqueeView_<init>_mainLooperHandler");
        this.i = transmitHandler;
        this.j = new Runnable() { // from class: X.0Diu
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    this.a.LIZIZ();
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.e.co.sk.CommonMarqueeView$carouselRunnable$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                this.a.i.postDelayed(this, r0.d);
            }
        };
    }
}
