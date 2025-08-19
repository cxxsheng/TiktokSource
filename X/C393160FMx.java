package X;

import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.RippleDrawable;
import androidx.core.view.ViewCompat;

/* renamed from: X.0FMx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C393160FMx extends RippleDrawable {
    public final boolean a;
    public C0FBA b;
    public Integer c;
    public boolean d;

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public final boolean isProjected() {
        return this.d;
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.Drawable
    public final Rect getDirtyBounds() {
        if (!this.a) {
            this.d = true;
        }
        Rect dirtyBounds = super.getDirtyBounds();
        this.d = false;
        return dirtyBounds;
    }

    public C393160FMx(boolean z) {
        ColorDrawable colorDrawable;
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(ViewCompat.MEASURED_STATE_MASK);
        if (z) {
            colorDrawable = new ColorDrawable(-1);
        } else {
            colorDrawable = null;
        }
        super(colorStateListValueOf, null, colorDrawable);
        this.a = z;
    }
}
