package X;

import O.O;
import android.animation.Animator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.animate.base.MallSurfaceViewExecutor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BUh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public abstract class AbstractRunnableC2209881BUh extends SurfaceView implements Runnable, SurfaceHolder.Callback {
    public AsyncContext _async_context;
    public CallbackRunnable _d_p;
    public final Paint a;
    public final Paint b;
    public float c;
    public float d;
    public int e;
    public int f;
    public int g;
    public int h;
    public long i;
    public volatile boolean j;
    public Bitmap k;
    public Integer l;

    /* renamed from: m, reason: collision with root package name */
    public int f4606m;
    public float n;
    public Float o;
    public int p;
    public int q;
    public Animator.AnimatorListener r;
    public final C2209911BUk s;

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder holder, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    public final Animator.AnimatorListener getAnimatorListener() {
        return this.s;
    }

    public final Bitmap getBitmap() {
        return this.k;
    }

    public final Paint getBitmapPaint() {
        return this.a;
    }

    public final Paint getCanvasPaint() {
        return this.b;
    }

    public final long getDuration() {
        return this.i;
    }

    public final int getInitialAlpha() {
        return this.f4606m;
    }

    public final float getInitialScale() {
        return this.n;
    }

    public final Animator.AnimatorListener getListener() {
        return this.r;
    }

    public final int getStartX() {
        return this.e;
    }

    public final int getStartY() {
        return this.f;
    }

    public final boolean getSurfaceViewHasCreated() {
        return this.j;
    }

    public final Integer getTargetAlpha() {
        return this.l;
    }

    public final int getTargetHeight() {
        return this.q;
    }

    public final Float getTargetScale() {
        return this.o;
    }

    public final int getTargetWidth() {
        return this.p;
    }

    public final int getTargetX() {
        return this.g;
    }

    public final int getTargetY() {
        return this.h;
    }

    public final float getViewPositionX() {
        return this.c;
    }

    public final float getViewPositionY() {
        return this.d;
    }

    public final void setBitmap(Bitmap bitmap) {
        this.k = bitmap;
    }

    public final void setDuration(long j) {
        this.i = j;
    }

    public final void setInitialAlpha(int i) {
        this.f4606m = i;
    }

    public final void setInitialScale(float f) {
        this.n = f;
    }

    public final void setListener(Animator.AnimatorListener animatorListener) {
        this.r = animatorListener;
    }

    public final void setStartX(int i) {
        this.e = i;
    }

    public final void setStartY(int i) {
        this.f = i;
    }

    public final void setSurfaceViewHasCreated(boolean z) {
        this.j = z;
    }

    public final void setTargetAlpha(Integer num) {
        this.l = num;
    }

    public final void setTargetHeight(int i) {
        this.q = i;
    }

    public final void setTargetScale(Float f) {
        this.o = f;
    }

    public final void setTargetWidth(int i) {
        this.p = i;
    }

    public final void setTargetX(int i) {
        this.g = i;
    }

    public final void setTargetY(int i) {
        this.h = i;
    }

    public final void setViewPositionX(float f) {
        this.c = f;
    }

    public final void setViewPositionY(float f) {
        this.d = f;
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.j = false;
    }

    public final void LIZ(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (!this.j) {
            return;
        }
        try {
            SurfaceHolder holder = getHolder();
            if (holder != null) {
                holder.unlockCanvasAndPost(canvas);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.ho.ani3.ba.mal46", "unl1can2andposaf1", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, O.C("MallAnimateViewAbs post canvas: ", e.getMessage()));
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.ho.ani3.ba.mal46", "com_ss_android_ugc_aweme_commerce_sdk_mall_homepage_animate_base_MallAnimateViewAbs_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder holder) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            Intrinsics.checkNotNullParameter(holder, "holder");
            MallSurfaceViewExecutor.b.getValue().execute(this);
            this.j = true;
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.1BUk] */
    public AbstractRunnableC2209881BUh(FragmentActivity context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new Paint();
        this.b = new Paint();
        this.f4606m = 255;
        this.n = 1.0f;
        this.s = new Animator.AnimatorListener() { // from class: X.1BUk
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                Animator.AnimatorListener listener = this.a.getListener();
                if (listener != null) {
                    listener.onAnimationCancel(animation);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                Animator.AnimatorListener listener = this.a.getListener();
                if (listener != null) {
                    listener.onAnimationRepeat(animation);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                Animator.AnimatorListener listener = this.a.getListener();
                if (listener != null) {
                    listener.onAnimationStart(animation);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                SurfaceHolder holder;
                Canvas canvasLockCanvas;
                Intrinsics.checkNotNullParameter(animation, "animation");
                AbstractRunnableC2209881BUh abstractRunnableC2209881BUh = this.a;
                if (abstractRunnableC2209881BUh.j && (holder = abstractRunnableC2209881BUh.getHolder()) != null && (canvasLockCanvas = holder.lockCanvas()) != null) {
                    canvasLockCanvas.drawColor(0, PorterDuff.Mode.CLEAR);
                    abstractRunnableC2209881BUh.LIZ(canvasLockCanvas);
                }
                Animator.AnimatorListener listener = this.a.getListener();
                if (listener != null) {
                    listener.onAnimationEnd(animation);
                }
            }
        };
    }
}
