package X;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import androidx.core.view.ViewCompat;

/* renamed from: X.0wvc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1803690wvc extends Drawable {
    public float LIZIZ;
    public float LIZJ;
    public final Paint LIZ = new Paint(1);
    public int LIZLLL = -1;
    public int LJ = ViewCompat.MEASURED_STATE_MASK;

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.LIZ.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        if (i != this.LIZ.getAlpha()) {
            this.LIZ.setAlpha(i);
            invalidateSelf();
        }
    }
}
