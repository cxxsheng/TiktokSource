package X;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableContainer;
import android.graphics.drawable.InsetDrawable;

/* renamed from: X.1CIT, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1CIT {
    public static int LIZ(Drawable drawable) {
        return drawable.getAlpha();
    }

    public static Drawable LIZJ(InsetDrawable insetDrawable) {
        return insetDrawable.getDrawable();
    }

    public static boolean LIZLLL(Drawable drawable) {
        return drawable.isAutoMirrored();
    }

    public static void LJ(Drawable drawable, boolean z) {
        drawable.setAutoMirrored(z);
    }

    public static Drawable LIZIZ(DrawableContainer.DrawableContainerState drawableContainerState, int i) {
        return drawableContainerState.getChild(i);
    }
}
