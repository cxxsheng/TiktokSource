package X;

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;

/* renamed from: X.18b9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21356418b9 extends ViewOutlineProvider {
    public float LIZ;
    public int LIZIZ;
    public int LIZJ;

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        int height = (view.getHeight() / 2) - (this.LIZJ / 2);
        int width = (view.getWidth() / 2) - (this.LIZIZ / 2);
        outline.setRoundRect(new Rect(width, height, this.LIZIZ + width, this.LIZJ + height), this.LIZ);
    }

    public C21356418b9(float f, int i, int i2) {
        this.LIZ = f;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
