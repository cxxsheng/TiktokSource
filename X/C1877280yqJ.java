package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;

/* renamed from: X.0yqJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1877280yqJ {
    public static Drawable LIZ(Context context, int i) throws Resources.NotFoundException {
        if (context == null) {
            return null;
        }
        Drawable drawable = context.getResources().getDrawable(i);
        if (!(drawable instanceof BitmapDrawable)) {
            return drawable;
        }
        BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
        int intrinsicWidth = bitmapDrawable.getIntrinsicWidth();
        int i2 = context.getResources().getDisplayMetrics().densityDpi;
        if (intrinsicWidth != 0) {
            bitmapDrawable.setTargetDensity((((108 * i2) * i2) / bitmapDrawable.getIntrinsicWidth()) / 480);
        }
        return drawable;
    }
}
