package com.bytedance.android.live.profit.format.voicechat.view;

import X.C0XNL;
import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.PathInterpolator;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AlphaMaskView extends View {
    public final float a;
    public float b;
    public Bitmap c;
    public final Paint d;
    public final Paint e;
    public final Paint f;
    public final Lazy g;
    public final Matrix h;
    public final Matrix i;
    public final RectF j;
    public boolean k;

    private final Bitmap getGradientBitmap() {
        return (Bitmap) this.g.getValue();
    }

    public final void LIZIZ() {
        Bitmap bitmap = this.c;
        if (bitmap == null) {
            return;
        }
        float width = getWidth();
        float height = getHeight();
        float width2 = bitmap.getWidth();
        float height2 = bitmap.getHeight();
        float fMax = Math.max(width / width2, height / height2);
        this.i.reset();
        this.i.postScale(fMax, fMax);
        float f = 2;
        this.i.postTranslate((width - (width2 * fMax)) / f, (height - (height2 * fMax)) / f);
    }

    public final void setResource(int i) {
        this.c = BitmapFactory.decodeResource(getResources(), i);
        if (getWidth() > 0 && getHeight() > 0) {
            LIZIZ();
        }
        invalidate();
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.pro9.for.voi1.v.AlphaMaskView", "com_bytedance_android_live_profit_format_voicechat_view_AlphaMaskView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Bitmap bitmap = this.c;
        if (bitmap != null) {
            if (!this.k) {
                this.d.setAlpha(255 - ((int) (this.b * 255)));
            }
            canvas.drawBitmap(bitmap, this.i, this.d);
        }
        float height = getHeight() * this.a;
        float height2 = getHeight() - ((getHeight() + height) * this.b);
        this.j.set(0.0f, height2, getWidth(), height2 + height);
        this.h.reset();
        this.h.setScale(getWidth(), (getHeight() * this.a) / getGradientBitmap().getHeight());
        this.h.postTranslate(0.0f, getHeight() - ((getHeight() + height) * this.b));
        canvas.drawBitmap(getGradientBitmap(), this.h, this.e);
        canvas.drawRect(0.0f, this.j.bottom - 1.0f, getWidth(), getHeight(), this.f);
    }

    public final Animator LIZ(long j, boolean z) {
        ValueAnimator valueAnimatorOfFloat;
        this.k = z;
        if (z) {
            valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        } else {
            valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        }
        valueAnimatorOfFloat.setDuration(j);
        valueAnimatorOfFloat.setInterpolator(new PathInterpolator(0.33f, 0.0f, 0.25f, 1.0f));
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1((Object) this, 34));
        return valueAnimatorOfFloat;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlphaMaskView(Context context, AttributeSet attributeSet) {
        BitmapDrawable bitmapDrawable;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = 0.4f;
        this.d = new Paint(1);
        Paint paint = new Paint(1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.e = paint;
        Paint paint2 = new Paint(1);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.f = paint2;
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(11));
        this.h = new Matrix();
        this.i = new Matrix();
        this.j = new RectF();
        this.k = true;
        Bitmap bitmap = null;
        setLayerType(2, null);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0408d2}, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
        if ((drawable instanceof BitmapDrawable) && (bitmapDrawable = (BitmapDrawable) drawable) != null) {
            bitmap = bitmapDrawable.getBitmap();
        }
        this.c = bitmap;
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i > 0 && i2 > 0 && this.c != null) {
            LIZIZ();
        }
        this.h.reset();
        this.h.postScale(getWidth(), (getHeight() * this.a) / getGradientBitmap().getHeight());
    }
}
