package X;

import O.O;
import Y.AUListenerS189S0100000_1;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.animation.Interpolator;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1BUi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2209891BUi extends AbstractRunnableC2209881BUh {
    public float A;
    public float B;
    public boolean C;
    public AsyncContext _async_context;
    public CallbackRunnable _d_p;

    /* renamed from: t, reason: collision with root package name */
    public final Interpolator f4607t;
    public final Interpolator u;
    public final Interpolator v;
    public float w;
    public float x;
    public float y;
    public float z;

    @Override // java.lang.Runnable
    public final void run() {
        try {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            setViewPositionX(getStartX());
            setViewPositionY(getStartY());
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1((Object) this, 375));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, getAnimatorListener());
            valueAnimatorOfFloat.setDuration(getDuration());
            valueAnimatorOfFloat.start();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.ho.ani3.fee308", "ru", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, O.C("FeedProductCardDislikeAnimateView run: ", e.getMessage()));
        }
    }

    public final void setTopTab(boolean z) {
        this.C = z;
    }

    @Override // X.AbstractRunnableC2209881BUh, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.ho.ani3.fee308", "com_ss_android_ugc_aweme_commerce_sdk_mall_homepage_animate_FeedProductCardDislikeAnimateView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2209891BUi(FragmentActivity context) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.65f, 0.0f, 0.35f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(interpolatorCreate, "create(...)");
        this.f4607t = interpolatorCreate;
        Interpolator interpolatorCreate2 = PathInterpolatorCompat.create(0.33f, 1.0f, 0.68f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(interpolatorCreate2, "create(...)");
        this.u = interpolatorCreate2;
        Interpolator interpolatorCreate3 = PathInterpolatorCompat.create(0.4f, 0.0f, 0.2f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(interpolatorCreate3, "create(...)");
        this.v = interpolatorCreate3;
        SurfaceHolder holder = getHolder();
        if (holder != null) {
            CallbackContextCarrier.captureAndSet(this);
            holder.addCallback(this);
        }
        setZOrderOnTop(true);
        SurfaceHolder holder2 = getHolder();
        if (holder2 != null) {
            holder2.setFormat(-3);
        }
    }

    public final void LIZIZ(float f) {
        Bitmap bitmap;
        SurfaceHolder holder;
        Canvas canvasLockCanvas;
        if (getSurfaceViewHasCreated() && (bitmap = getBitmap()) != null && (holder = getHolder()) != null && (canvasLockCanvas = holder.lockCanvas()) != null) {
            canvasLockCanvas.drawColor(0, PorterDuff.Mode.CLEAR);
            Rect rect = new Rect();
            RectF rectF = new RectF();
            if (0.16666667f <= f && f <= 0.8333333f) {
                float interpolation = this.v.getInterpolation((f - 0.16666667f) / 0.6666666f);
                float f2 = this.y;
                float f3 = this.w;
                this.A = ((f2 - f3) * interpolation) + f3;
                float f4 = this.z;
                float f5 = this.x;
                this.B = ((f4 - f5) * interpolation) + f5;
            }
            Float targetScale = getTargetScale();
            if (targetScale != null) {
                float initialScale = getInitialScale() + ((targetScale.floatValue() - getInitialScale()) * this.u.getInterpolation(f));
                rect.left = 0;
                rect.right = bitmap.getWidth();
                rect.top = 0;
                rect.bottom = bitmap.getHeight();
                rectF.left = this.A - ((bitmap.getWidth() / 2) * initialScale);
                rectF.right = this.A + ((bitmap.getWidth() / 2) * initialScale);
                rectF.top = this.B - ((bitmap.getHeight() / 2) * initialScale);
                rectF.bottom = this.B + ((bitmap.getHeight() / 2) * initialScale);
            }
            if (getTargetAlpha() != null) {
                getBitmapPaint().setAlpha((int) (getInitialAlpha() + ((r0.intValue() - getInitialAlpha()) * this.f4607t.getInterpolation(f))));
            }
            canvasLockCanvas.drawBitmap(bitmap, rect, rectF, getBitmapPaint());
            LIZ(canvasLockCanvas);
        }
    }
}
