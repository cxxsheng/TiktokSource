package X;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gdn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class C1177600gdn implements InterfaceC1177850geC {
    public final View LIZ;
    public int LIZIZ;
    public Float LIZJ;
    public float LIZLLL;
    public float LJ;
    public float LJFF;

    public float LIZIZ() {
        return this.LIZLLL;
    }

    public float LIZJ() {
        return this.LJ;
    }

    @Override // X.InterfaceC1177850geC
    public View getTargetView() {
        return this.LIZ;
    }

    public C1177600gdn(View targetView) {
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        this.LIZ = targetView;
        this.LJFF = 1.0f;
    }

    @Override // X.InterfaceC1177850geC
    public void setOffset(float f) {
        this.LIZLLL = f;
        LIZ(LIZJ());
    }

    @Override // X.InterfaceC1177850geC
    public final void setScale(float f) {
        if (f > 0.0f) {
            this.LJFF = f;
            LIZ(LIZJ());
        }
    }

    @Override // X.InterfaceC1177850geC
    public void LIZ(float f) {
        float fLIZIZ = (LIZIZ() * this.LJFF) + f;
        Float f2 = this.LIZJ;
        if (f2 != null) {
            if (Math.abs(fLIZIZ) >= Math.abs(f2.floatValue())) {
                return;
            }
        }
        getTargetView().setTranslationY(fLIZIZ);
        this.LJ = f;
    }
}
