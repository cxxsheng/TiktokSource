package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.behavior.ui.view.AndroidView;
import defpackage.v2;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zYy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1904970zYy extends AndroidView implements InterfaceC1429805bx {
    public boolean a;
    public LifecycleRegistry b;
    public Bitmap c;
    public Bitmap d;
    public boolean e;
    public boolean f;
    public Paint g;
    public RectF h;

    @Override // X.InterfaceC1429805bx
    public Lifecycle getLifecycleCompat() {
        return this.b;
    }

    public final boolean getMAutoPlay() {
        return this.a;
    }

    public final boolean getMIsShowLastFrame() {
        return this.e;
    }

    public final boolean getMIsShowPoster() {
        return this.f;
    }

    public final Bitmap getMLastFrame() {
        return this.d;
    }

    public final LifecycleRegistry getMLifecycleRegistry() {
        return this.b;
    }

    public final Paint getMPaint() {
        return this.g;
    }

    public final Bitmap getMPoster() {
        return this.c;
    }

    public final RectF getMRectF() {
        return this.h;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return getLifecycleCompat();
    }

    @Override // com.lynx.tasm.behavior.ui.view.AndroidView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.a) {
            this.b.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.view.AndroidView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
    }

    public final void setMAutoPlay(boolean z) {
        this.a = z;
    }

    public final void setMIsShowLastFrame(boolean z) {
        this.e = z;
    }

    public final void setMIsShowPoster(boolean z) {
        this.f = z;
    }

    public final void setMLastFrame(Bitmap bitmap) {
        this.d = bitmap;
    }

    public final void setMPoster(Bitmap bitmap) {
        this.c = bitmap;
    }

    public final void setMLifecycleRegistry(LifecycleRegistry lifecycleRegistry) {
        Intrinsics.checkNotNullParameter(lifecycleRegistry, "<set-?>");
        this.b = lifecycleRegistry;
    }

    public final void setMPaint(Paint paint) {
        Intrinsics.checkNotNullParameter(paint, "<set-?>");
        this.g = paint;
    }

    public final void setMRectF(RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "<set-?>");
        this.h = rectF;
    }

    public C1904970zYy(Context context) {
        super(context);
        setWillNotDraw(false);
        this.b = new LifecycleRegistry(this);
        this.g = new Paint();
        this.h = new RectF(0.0f, 0.0f, getWidth(), getHeight());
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.ly.ui.LynxAlphaVideoViewCompat", "com_bytedance_android_live_lynx_ui_LynxAlphaVideoViewCompat_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.c != null && this.d != null && this.f) {
            this.h.set(0.0f, 0.0f, getWidth(), getHeight());
            Bitmap bitmap = this.d;
            if (bitmap != null) {
                canvas.drawBitmap(bitmap, (Rect) null, this.h, this.g);
                return;
            }
            return;
        }
        if (this.d == null || !this.e) {
            return;
        }
        this.h.set(0.0f, 0.0f, getWidth(), getHeight());
        Bitmap bitmap2 = this.d;
        if (bitmap2 == null) {
            return;
        }
        canvas.drawBitmap(bitmap2, (Rect) null, this.h, this.g);
    }

    @Override // com.lynx.tasm.behavior.ui.view.AndroidView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Iterator<View> it = UtilityKotlinExtentionsKt.LJII(this).iterator();
        while (it.hasNext()) {
            it.next().measure(i, i2);
        }
    }
}
