package X;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.05Me, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1381705Me extends View {
    public final int[] a;
    public final int b;
    public final float[] c;
    public LinearGradient d;
    public final Paint e;
    public final int f;
    public int g;
    public int h;
    public ObjectAnimator i;
    public ViewTreeObserverOnPreDrawListenerC1381605Md j;
    public boolean k;

    public final void LIZJ() {
        ViewTreeObserverOnPreDrawListenerC1381605Md viewTreeObserverOnPreDrawListenerC1381605Md = this.j;
        if (viewTreeObserverOnPreDrawListenerC1381605Md != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(getViewTreeObserver(), viewTreeObserverOnPreDrawListenerC1381605Md);
        }
        ObjectAnimator objectAnimator = this.i;
        if (objectAnimator != null) {
            objectAnimator.end();
        }
        this.k = false;
    }

    private final Animator getShimmerAnimation() {
        LIZ();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "translationX", this.g * (-1.0f), getWidth() * 1.0f);
        objectAnimatorOfFloat.setDuration(1200L);
        objectAnimatorOfFloat.setRepeatCount(-1);
        this.i = objectAnimatorOfFloat;
        Intrinsics.checkNotNull(objectAnimatorOfFloat);
        return objectAnimatorOfFloat;
    }

    public final void LIZ() {
        if (this.g <= 0) {
            this.g = this.f + ((int) (((float) Math.tan(Math.toRadians(this.b))) * getHeight()));
        }
        if (this.h <= 0) {
            this.h = getHeight();
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.05Md] */
    public final void LIZIZ() {
        if (this.k && getVisibility() == 0) {
            return;
        }
        if (getWidth() == 0) {
            this.j = new ViewTreeObserver.OnPreDrawListener() { // from class: X.05Md
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(this.a.getViewTreeObserver(), this);
                    this.a.LIZIZ();
                    OnPreDrawLancet.cancelCount = 0;
                    return true;
                }
            };
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(getViewTreeObserver(), this.j);
        } else {
            this.k = true;
            getShimmerAnimation().start();
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 0) {
            LIZIZ();
        } else {
            LIZJ();
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.ab.ECSearchABSkeletonShimmerView", "com_ss_android_ugc_aweme_search_common_ab_ECSearchABSkeletonShimmerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1381705Me(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new int[]{1447971, 85334051, 1447971};
        float[] fArr = {0.0f, 0.5f, 1.0f};
        this.c = fArr;
        this.e = new Paint();
        this.b = 20;
        fArr[1] = 0.5f;
        this.f = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 210, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.05HI
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.a.LIZIZ();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.a.LIZJ();
            }
        });
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        LIZ();
        if (this.d == null) {
            float fCos = ((float) Math.cos(Math.toRadians(this.b))) * this.f;
            LinearGradient linearGradient = new LinearGradient(0.0f, getHeight(), ((float) Math.cos(Math.toRadians(this.b))) * fCos, (((float) Math.sin(Math.toRadians(this.b))) * fCos) + getHeight(), this.a, this.c, Shader.TileMode.CLAMP);
            this.d = linearGradient;
            this.e.setShader(linearGradient);
        }
        canvas.drawRect(0.0f, 0.0f, this.g, this.h, this.e);
    }
}
