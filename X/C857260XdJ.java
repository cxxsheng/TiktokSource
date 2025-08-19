package X;

import Y.AUListenerS205S0100000_20;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.LinearInterpolator;
import androidx.appcompat.graphics.drawable.DrawableWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XdJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C857260XdJ extends DrawableWrapper implements Animatable {
    public float a;
    public final ValueAnimator b;
    public boolean c;

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.c;
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.c = false;
        ValueAnimator valueAnimator = this.b;
        valueAnimator.removeAllUpdateListeners();
        valueAnimator.cancel();
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        ValueAnimator valueAnimator = this.b;
        valueAnimator.setInterpolator(new LinearInterpolator());
        valueAnimator.setDuration(1000L);
        valueAnimator.setRepeatMode(1);
        valueAnimator.setRepeatCount(-1);
        valueAnimator.addUpdateListener(new AUListenerS205S0100000_20(this, 0));
        this.b.start();
        this.c = true;
    }

    public C857260XdJ(Drawable drawable) {
        super(drawable);
        this.b = ValueAnimator.ofInt(0, 360);
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (getWrappedDrawable() == null) {
            return;
        }
        canvas.save();
        canvas.rotate(this.a, (getBounds().left + getBounds().right) / 2.0f, (getBounds().top + getBounds().bottom) / 2.0f);
        getWrappedDrawable().draw(canvas);
        canvas.restore();
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        super.onBoundsChange(bounds);
        if (bounds.width() < bounds.height()) {
            bounds.width();
            getWrappedDrawable().getIntrinsicWidth();
        } else {
            bounds.height();
            getWrappedDrawable().getIntrinsicHeight();
        }
    }
}
