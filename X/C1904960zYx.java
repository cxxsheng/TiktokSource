package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.behavior.ui.view.AndroidView;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zYx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1904960zYx extends AndroidView implements LifecycleOwner {
    public boolean a;
    public boolean b;
    public LifecycleRegistry c;
    public Bitmap d;
    public Bitmap e;
    public boolean f;
    public boolean g;
    public Paint h;
    public RectF i;

    @Override // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return this.c;
    }

    public final boolean getMAutoPlay() {
        return this.a;
    }

    public final boolean getMIgnoreAttachStatus() {
        return this.b;
    }

    public final boolean getMIsShowLastFrame() {
        return this.f;
    }

    public final boolean getMIsShowPoster() {
        return this.g;
    }

    public final Bitmap getMLastFrame() {
        return this.e;
    }

    public final LifecycleRegistry getMLifecycleRegistry() {
        return this.c;
    }

    public final Paint getMPaint() {
        return this.h;
    }

    public final Bitmap getMPoster() {
        return this.d;
    }

    public final RectF getMRectF() {
        return this.i;
    }

    @Override // com.lynx.tasm.behavior.ui.view.AndroidView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.b) {
            return;
        }
        this.c.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
    }

    @Override // com.lynx.tasm.behavior.ui.view.AndroidView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!this.b && this.a) {
            this.c.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
        }
    }

    public final void setMAutoPlay(boolean z) {
        this.a = z;
    }

    public final void setMIgnoreAttachStatus(boolean z) {
        this.b = z;
    }

    public final void setMIsShowLastFrame(boolean z) {
        this.f = z;
    }

    public final void setMIsShowPoster(boolean z) {
        this.g = z;
    }

    public final void setMLastFrame(Bitmap bitmap) {
        this.e = bitmap;
    }

    public final void setMPoster(Bitmap bitmap) {
        this.d = bitmap;
    }

    public final void setMLifecycleRegistry(LifecycleRegistry lifecycleRegistry) {
        Intrinsics.checkNotNullParameter(lifecycleRegistry, "<set-?>");
        this.c = lifecycleRegistry;
    }

    public final void setMPaint(Paint paint) {
        Intrinsics.checkNotNullParameter(paint, "<set-?>");
        this.h = paint;
    }

    public final void setMRectF(RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "<set-?>");
        this.i = rectF;
    }

    public C1904960zYx(Context context) {
        new LinkedHashMap();
        super(context);
        setWillNotDraw(false);
        this.c = new LifecycleRegistry(this);
        this.h = new Paint();
        this.i = new RectF(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override // com.lynx.tasm.behavior.ui.view.AndroidView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.ie.xe.alp1.LynxAlphaVideoView", "com_bytedance_ies_xelement_alphavideo_LynxAlphaVideoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.d != null && this.g) {
            this.i.set(0.0f, 0.0f, getWidth(), getHeight());
            Intrinsics.checkNotNull(canvas);
            Bitmap bitmap = this.d;
            Intrinsics.checkNotNull(bitmap);
            canvas.drawBitmap(bitmap, (Rect) null, this.i, this.h);
            return;
        }
        if (this.e == null || !this.f) {
            return;
        }
        this.i.set(0.0f, 0.0f, getWidth(), getHeight());
        Intrinsics.checkNotNull(canvas);
        Bitmap bitmap2 = this.e;
        Intrinsics.checkNotNull(bitmap2);
        canvas.drawBitmap(bitmap2, (Rect) null, this.i, this.h);
    }
}
