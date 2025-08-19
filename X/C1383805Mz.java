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
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.05Mz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1383805Mz extends View {
    public int a;
    public final float[] b;
    public LinearGradient c;
    public final Paint d;
    public final int e;
    public int f;
    public int g;
    public ObjectAnimator h;
    public C05N0 i;
    public boolean j;

    public final int getShimmerColor() {
        return this.a;
    }

    public final void LIZJ() {
        C05N0 c05n0 = this.i;
        if (c05n0 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(getViewTreeObserver(), c05n0);
        }
        ObjectAnimator objectAnimator = this.h;
        if (objectAnimator != null) {
            objectAnimator.end();
        }
        this.j = false;
    }

    private final Animator getShimmerAnimation() {
        LIZ();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "translationX", this.f * (-1.0f), getWidth() * 1.0f);
        objectAnimatorOfFloat.setDuration(1000L);
        objectAnimatorOfFloat.setRepeatCount(-1);
        this.h = objectAnimatorOfFloat;
        Intrinsics.checkNotNull(objectAnimatorOfFloat);
        return objectAnimatorOfFloat;
    }

    public final void LIZ() {
        if (this.f <= 0) {
            this.f = this.e + ((int) (((float) Math.tan(Math.toRadians(0))) * getHeight()));
        }
        if (this.g <= 0) {
            this.g = getHeight();
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.05N0] */
    public final void LIZIZ() {
        if (this.j && getVisibility() == 0) {
            return;
        }
        if (getWidth() == 0) {
            this.i = new ViewTreeObserver.OnPreDrawListener() { // from class: X.05N0
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(this.a.getViewTreeObserver(), this);
                    this.a.LIZIZ();
                    OnPreDrawLancet.cancelCount = 0;
                    return true;
                }
            };
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(getViewTreeObserver(), this.i);
        } else {
            this.j = true;
            getShimmerAnimation().start();
        }
    }

    public final void setShimmerColor(int i) {
        this.a = i;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cha2.ui.loa5.DetailShimmerView", "com_ss_android_ugc_aweme_challenge_ui_loading_DetailShimmerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1383805Mz(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = UserPublishActiveness.INVALID_VALUE;
        this.b = new float[]{0.0f, 0.5f, 1.0f};
        this.d = new Paint();
        this.e = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, CameraPositionSearchWaitTime.DEFAULT, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.05N1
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
        if (this.c == null) {
            double d = 0;
            float fCos = ((float) Math.cos(Math.toRadians(d))) * this.e;
            float height = getHeight();
            float fCos2 = ((float) Math.cos(Math.toRadians(d))) * fCos;
            float height2 = getHeight() + (((float) Math.sin(Math.toRadians(d))) * fCos);
            int i = this.a;
            LinearGradient linearGradient = new LinearGradient(0.0f, height, fCos2, height2, new int[]{i & ViewCompat.MEASURED_SIZE_MASK, i, i & ViewCompat.MEASURED_SIZE_MASK}, this.b, Shader.TileMode.CLAMP);
            this.c = linearGradient;
            this.d.setShader(linearGradient);
        }
        canvas.drawRect(0.0f, 0.0f, this.f, this.g, this.d);
    }
}
