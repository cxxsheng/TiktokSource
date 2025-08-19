package X;

import android.animation.ObjectAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RotateDrawable;
import android.view.animation.LinearInterpolator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JEX, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JEX extends RotateDrawable {
    public final ObjectAnimator a;

    @Override // android.graphics.drawable.DrawableWrapper
    public final void setDrawable(Drawable drawable) {
        super.setDrawable(drawable);
    }

    @Override // android.graphics.drawable.RotateDrawable, android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (getDrawable() != null) {
            super.draw(canvas);
        }
    }

    public C0JEX(Drawable.Callback callback, Drawable actualDrawable) {
        Intrinsics.checkNotNullParameter(actualDrawable, "actualDrawable");
        setCallback(callback);
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(this, "level", 0, 10000);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfInt, "ofInt(this, \"level\", 0, 10000)");
        this.a = objectAnimatorOfInt;
        objectAnimatorOfInt.setInterpolator(new LinearInterpolator());
        super.setDrawable(actualDrawable);
    }
}
