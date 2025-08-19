package X;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gYv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class C1174580gYv implements InterfaceC1177850geC {
    public final View LIZ;
    public float LIZIZ;
    public float LIZJ;
    public float LIZLLL;

    public float LIZIZ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1177850geC
    public View getTargetView() {
        return this.LIZ;
    }

    public C1174580gYv(View targetView) {
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        this.LIZ = targetView;
        this.LIZLLL = 1.0f;
    }

    @Override // X.InterfaceC1177850geC
    public void LIZ(float f) {
        getTargetView().setTranslationY((this.LIZIZ * this.LIZLLL) + f);
        this.LIZJ = f;
    }

    @Override // X.InterfaceC1177850geC
    public final void setOffset(float f) {
        this.LIZIZ = f;
        LIZ(LIZIZ());
    }

    @Override // X.InterfaceC1177850geC
    public final void setScale(float f) {
        if (f > 0.0f) {
            this.LIZLLL = f;
            LIZ(LIZIZ());
        }
    }
}
