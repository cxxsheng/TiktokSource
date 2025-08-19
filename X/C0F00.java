package X;

import android.content.Context;
import android.widget.EdgeEffect;

/* renamed from: X.0F00, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F00 extends EdgeEffect {
    public final float LIZ;
    public float LIZIZ;

    @Override // android.widget.EdgeEffect
    public final void onRelease() {
        this.LIZIZ = 0.0f;
        super.onRelease();
    }

    @Override // android.widget.EdgeEffect
    public final void onAbsorb(int i) {
        this.LIZIZ = 0.0f;
        super.onAbsorb(i);
    }

    @Override // android.widget.EdgeEffect
    public final void onPull(float f) {
        this.LIZIZ = 0.0f;
        super.onPull(f);
    }

    public C0F00(Context context) {
        super(context);
        this.LIZ = 1 * C389460F8r.LIZ(context).a;
    }

    @Override // android.widget.EdgeEffect
    public final void onPull(float f, float f2) {
        this.LIZIZ = 0.0f;
        super.onPull(f, f2);
    }
}
