package androidx.core.graphics.drawable;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Outline;
import android.graphics.Rect;
import android.view.Gravity;

/* loaded from: classes14.dex */
public final class RoundedBitmapDrawableFactory {
    public static RoundedBitmapDrawable create(final Resources resources, final Bitmap bitmap) {
        return new RoundedBitmapDrawable(resources, bitmap) { // from class: X.0X5Q
            @Override // android.graphics.drawable.Drawable
            public final void getOutline(Outline outline) {
                LIZIZ();
                outline.setRoundRect(this.LJII, this.LJI);
            }

            @Override // androidx.core.graphics.drawable.RoundedBitmapDrawable
            public final void LIZ(int i, int i2, int i3, Rect rect, Rect rect2) {
                Gravity.apply(i, i2, i3, rect, rect2, 0);
            }
        };
    }
}
