package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import androidx.core.view.ViewCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.controller.AbstractDraweeControllerBuilder;
import com.lynx.tasm.ui.image.FrescoImageView;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0Wn1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C837800Wn1 extends FrescoImageView {
    public float a;
    public float b;
    public final Paint c;
    public final RectF d;
    public final RectF e;
    public LinearGradient f;
    public LinearGradient g;

    @Override // com.lynx.tasm.ui.image.FrescoImageView, com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    @Override // com.lynx.tasm.ui.image.FrescoImageView, com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.hy.xe.eco56.ECAlphaGradientImageView", "com_bytedance_android_ec_hybrid_xelement_ecomimage_ECAlphaGradientImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.lynx.tasm.ui.image.FrescoImageView, android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        Rect bounds;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (getDrawable() == null) {
            return;
        }
        canvas.save();
        Matrix imageMatrix = getImageMatrix();
        if (imageMatrix != null) {
            canvas.concat(imageMatrix);
        }
        Drawable drawable = getDrawable();
        if (drawable != null && (bounds = drawable.getBounds()) != null) {
            if (this.a != 0.0f) {
                this.e.set(bounds);
                this.e.bottom = bounds.top + (bounds.height() * this.a);
                RectF rectF = this.e;
                Paint paint = this.c;
                paint.setShader(LJI(rectF, false));
                canvas.drawRect(rectF, paint);
            }
            if (this.b != 0.0f) {
                this.d.set(bounds);
                this.d.top = bounds.bottom - (bounds.height() * this.b);
                RectF rectF2 = this.d;
                Paint paint2 = this.c;
                paint2.setShader(LJI(rectF2, true));
                canvas.drawRect(rectF2, paint2);
            }
        }
        canvas.restore();
    }

    public final LinearGradient LJI(RectF rectF, boolean z) {
        float f;
        if (z) {
            LinearGradient linearGradient = this.g;
            if (linearGradient != null) {
                Intrinsics.checkNotNull(linearGradient);
                return linearGradient;
            }
        } else {
            LinearGradient linearGradient2 = this.f;
            if (linearGradient2 != null) {
                Intrinsics.checkNotNull(linearGradient2);
                return linearGradient2;
            }
        }
        float f2 = 0.0f;
        if (z) {
            f = 0.0f;
            f2 = 1.0f;
        } else {
            f = 1.0f;
        }
        float f3 = rectF.left;
        float f4 = 255;
        LinearGradient linearGradient3 = new LinearGradient(f3, rectF.top, f3, rectF.bottom, (RangesKt___RangesKt.coerceAtMost(255, RangesKt___RangesKt.coerceAtLeast(0, (int) (f * f4))) << 24) + ViewCompat.MEASURED_SIZE_MASK, (RangesKt___RangesKt.coerceAtMost(255, RangesKt___RangesKt.coerceAtLeast(0, (int) (f2 * f4))) << 24) + ViewCompat.MEASURED_SIZE_MASK, Shader.TileMode.CLAMP);
        if (z) {
            this.g = linearGradient3;
            return linearGradient3;
        }
        this.f = linearGradient3;
        return linearGradient3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C837800Wn1(Context context, AbstractDraweeControllerBuilder abstractDraweeControllerBuilder, Object obj) {
        super(context, abstractDraweeControllerBuilder, null, obj);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint(1);
        paint.setDither(true);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.XOR));
        this.c = paint;
        this.d = new RectF();
        this.e = new RectF();
        setLayerType(1, null);
    }
}
