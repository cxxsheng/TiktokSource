package X;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SEU, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SEU implements C0SEV {
    public C0SEV a;

    @Override // X.C0SEV
    public final void LIZJ() {
        LIZLLL().LIZJ();
    }

    @Override // X.C0SEV
    public final void hide() {
        LIZLLL().hide();
    }

    public final C0SEV LIZLLL() {
        C0SEV c0sev = this.a;
        if (c0sev != null) {
            return c0sev;
        }
        Intrinsics.throwUninitializedPropertyAccessException("deleteView");
        return null;
    }

    @Override // X.C0SEV
    public final View getContentView() {
        return LIZLLL().getContentView();
    }

    @Override // X.C0SEV
    public final boolean isShowing() {
        return LIZLLL().isShowing();
    }

    @Override // X.C0SEV
    public final int LIZ(int i, int i2, boolean z, boolean z2) {
        return LIZLLL().LIZ(i, i2, z, z2);
    }

    @Override // X.C0SEV
    public final int LIZIZ(int i, int i2, boolean z, boolean z2) {
        return LIZLLL().LIZIZ(i, i2, z, z2);
    }
}
