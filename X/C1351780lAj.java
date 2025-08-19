package X;

import android.view.View;

/* renamed from: X.0lAj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1351780lAj {
    public final View LIZ;
    public final Float LIZIZ;
    public final Integer LIZJ;

    public final void LIZ() {
        Float f;
        View view = this.LIZ;
        if (view != null && (f = this.LIZIZ) != null && this.LIZJ != null) {
            view.setAlpha(f.floatValue());
            this.LIZ.setVisibility(this.LIZJ.intValue());
        }
    }

    public C1351780lAj(View view, Float f, Integer num) {
        this.LIZ = view;
        this.LIZIZ = f;
        this.LIZJ = num;
    }
}
