package X;

import O.O;
import Y.AUListenerS189S0100000_1;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.animation.Interpolator;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.animate.base.CubicBezierInterpolatorFactory;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import defpackage.v2;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.1BUj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2209901BUj extends AbstractRunnableC2209881BUh {
    public float A;
    public float B;
    public final float[] C;
    public AsyncContext _async_context;
    public CallbackRunnable _d_p;

    /* renamed from: t, reason: collision with root package name */
    public final C2209931BUm f4608t;
    public final Interpolator u;
    public final Paint v;
    public final Paint w;
    public float x;
    public float y;
    public final int z;

    public final void LIZJ() {
        Bitmap bitmap = getBitmap();
        if (bitmap == null) {
            return;
        }
        this.x = getTargetX() + (getTargetWidth() / 2.0f);
        this.y = getTargetY() + (getTargetHeight() / 2.0f);
        this.A = (getTargetX() + (getTargetWidth() / 2.0f)) - getStartX();
        this.B = ((getTargetY() - getTargetHeight()) - getStartY()) - (bitmap.getHeight() / 2);
        C2209931BUm c2209931BUm = this.f4608t;
        c2209931BUm.getClass();
        c2209931BUm.LIZJ = bitmap;
        c2209931BUm.LIZ(0.0f);
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            LIZJ();
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 37.0f);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1((Object) this, 376));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, getAnimatorListener());
            valueAnimatorOfFloat.setDuration(getDuration());
            valueAnimatorOfFloat.start();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.ho.ani3.fee361", "ru", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, O.C("FeedProductEnterMallAnimateView run ", e.getMessage()));
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.ho.ani3.fee361", "com_ss_android_ugc_aweme_commerce_sdk_mall_homepage_animate_FeedProductEnterMallAnimateView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2209901BUj(FragmentActivity context) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f4608t = new C2209931BUm();
        this.u = CubicBezierInterpolatorFactory.Type.EASE_OUT_CIRC.create();
        Paint paint = new Paint();
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.v = paint;
        float f = 30;
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        Paint paint2 = new Paint();
        paint2.setColor(-1);
        paint2.setMaskFilter(new BlurMaskFilter(iRoundToInt, BlurMaskFilter.Blur.OUTER));
        this.w = paint2;
        this.z = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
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
        getCanvasPaint().setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#CC000000"));
        this.C = new float[242];
    }

    public final void LIZIZ(float f) {
        Bitmap bitmap;
        SurfaceHolder holder;
        Canvas canvasLockCanvas;
        boolean z;
        float[] fArrLIZ;
        if (getSurfaceViewHasCreated() && (bitmap = getBitmap()) != null && (holder = getHolder()) != null && (canvasLockCanvas = holder.lockCanvas()) != null) {
            canvasLockCanvas.drawColor(0, PorterDuff.Mode.CLEAR);
            canvasLockCanvas.drawColor(getCanvasPaint().getColor());
            if (13.0f <= f && f <= 23.0f) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                float f2 = this.z * ((f - 13.0f) / 10.0f);
                canvasLockCanvas.drawCircle(this.x, this.y, f2, this.v);
                canvasLockCanvas.drawCircle(this.x, this.y, f2, this.w);
            } else if (f > 23.0f && f <= 37.0f) {
                float f3 = this.z * ((37.0f - f) / 14.0f);
                canvasLockCanvas.drawCircle(this.x, this.y, f3, this.v);
                canvasLockCanvas.drawCircle(this.x, this.y, f3, this.w);
            }
            if (f <= 20.0f) {
                Matrix matrix = new Matrix();
                if (0.0f <= f && f <= 10.0f) {
                    fArrLIZ = this.f4608t.LIZ(f / 10.0f);
                } else {
                    fArrLIZ = this.f4608t.LIZLLL;
                }
                Float targetScale = getTargetScale();
                if (0.0f <= f && f <= 20.0f) {
                    float f4 = f / 20.0f;
                    if (targetScale != null) {
                        targetScale.floatValue();
                        float initialScale = getInitialScale() + ((targetScale.floatValue() - getInitialScale()) * f4);
                        matrix.postScale(initialScale, this.u.getInterpolation(initialScale), (fArrLIZ[this.f4608t.LIZ / 2] - fArrLIZ[0]) / 2.0f, ArraysKt___ArraysKt.last(fArrLIZ));
                    }
                    matrix.postTranslate(getStartX() + (this.A * f4), getStartY() + ((this.B * f4) / 2));
                }
                if (10.0f <= f && f <= 20.0f) {
                    float f5 = (f - 10.0f) / 10.0f;
                    if (getTargetAlpha() != null) {
                        getBitmapPaint().setAlpha((int) (getInitialAlpha() + ((r0.intValue() - getInitialAlpha()) * f5)));
                    }
                }
                matrix.mapPoints(this.C, fArrLIZ);
                C2209931BUm c2209931BUm = this.f4608t;
                canvasLockCanvas.drawBitmapMesh(bitmap, c2209931BUm.LIZ, c2209931BUm.LIZIZ, this.C, 0, null, 0, getBitmapPaint());
            }
            LIZ(canvasLockCanvas);
        }
    }
}
