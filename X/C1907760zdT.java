package X;

import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableContainer;
import android.graphics.drawable.StateListDrawable;
import android.view.View;

/* renamed from: X.0zdT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1907760zdT {
    public static boolean LIZ(View view) {
        if (view.getVisibility() == 0 && view.getAlpha() >= 0.05d && view.getScaleX() >= 0.01d && view.getScaleY() >= 0.01d) {
            return false;
        }
        return true;
    }

    public static int LIZIZ(Drawable drawable) {
        while (drawable instanceof StateListDrawable) {
            drawable = ((DrawableContainer) drawable).getCurrent();
        }
        if (drawable != null) {
            if (drawable instanceof ColorDrawable) {
                int color = ((ColorDrawable) drawable).getColor();
                if (Color.alpha(color) >= 5) {
                    int iRed = Color.red(color);
                    int iGreen = Color.green(color);
                    int iBlue = Color.blue(color);
                    if (iRed > 240 && iGreen > 240 && iBlue > 240) {
                        return 2;
                    }
                    return 1;
                }
                return 0;
            }
            return 1;
        }
        return 0;
    }
}
