package X;

import android.graphics.drawable.Drawable;
import androidx.core.graphics.drawable.DrawableCompat;

/* renamed from: X.047H, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C047H {
    public static final Drawable LIZ(int i, Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        Drawable drawableMutate = drawable.mutate();
        DrawableCompat.setTint(drawableMutate.mutate(), i);
        return drawableMutate;
    }
}
