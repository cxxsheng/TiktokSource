package X;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;

/* renamed from: X.0DF2, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DF2 extends LayerDrawable {
    public final Drawable a;
    public final Drawable b;
    public final boolean c;

    public final void LIZ(float f) {
        Drawable drawable;
        if (f >= 0.0f && f <= 1.0f) {
            Drawable drawable2 = this.a;
            if (drawable2 != null) {
                drawable2.setAlpha((int) ((1 - f) * 255));
            }
            if (!this.c && (drawable = this.b) != null) {
                drawable.setAlpha((int) (f * 255));
            }
        }
    }

    public C0DF2(Drawable drawable, Drawable drawable2) {
        super(new Drawable[]{drawable2, drawable});
        this.a = drawable;
        this.b = drawable2;
        this.c = true;
        LIZ(0.0f);
    }
}
