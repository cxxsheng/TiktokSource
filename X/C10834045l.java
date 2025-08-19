package X;

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;

/* renamed from: X.045l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C10834045l extends ViewOutlineProvider {
    public final float LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        outline.setRoundRect(new Rect(0, 0, this.LIZIZ, (int) (this.LIZJ + this.LIZ)), this.LIZ);
    }

    public C10834045l(float f, int i, int i2) {
        this.LIZ = f;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
