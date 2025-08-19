package X;

import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YB0, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YB0 extends GradientDrawable {
    public Rect LIZ;

    @Override // android.graphics.drawable.GradientDrawable, android.graphics.drawable.Drawable
    public final boolean getPadding(Rect padding) {
        Intrinsics.checkNotNullParameter(padding, "padding");
        Rect rect = this.LIZ;
        if (rect != null) {
            padding.set(rect);
            return true;
        }
        return super.getPadding(padding);
    }

    public final void LIZ(int i, int i2, int i3, int i4) {
        if (Build.VERSION.SDK_INT >= 29) {
            setPadding(i, i2, i3, i4);
            return;
        }
        if (this.LIZ == null) {
            this.LIZ = new Rect();
        }
        Rect rect = this.LIZ;
        if (rect != null) {
            rect.left = i;
            rect.top = i2;
            rect.right = i3;
            rect.bottom = i4;
        }
        invalidateSelf();
    }
}
