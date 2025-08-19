package X;

import android.graphics.Canvas;
import android.text.Layout;
import android.text.Spanned;
import android.widget.TextView;

/* renamed from: X.1Emz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public abstract class AbstractC2295861Emz {
    public static int LIZ(Canvas canvas, CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            Layout layoutLIZIZ = C2294741ElB.LIZIZ(spanned);
            if (layoutLIZIZ != null) {
                return layoutLIZIZ.getWidth();
            }
            TextView textViewLIZ = C2295871En0.LIZ(spanned);
            if (textViewLIZ != null) {
                return (textViewLIZ.getWidth() - textViewLIZ.getPaddingLeft()) - textViewLIZ.getPaddingRight();
            }
        }
        return canvas.getWidth();
    }
}
