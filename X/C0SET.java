package X;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SET, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SET implements C0SEW {
    public C0SEW a;

    @Override // X.C0SEW
    public final void hide() {
        LIZJ().hide();
    }

    public final C0SEW LIZJ() {
        C0SEW c0sew = this.a;
        if (c0sew != null) {
            return c0sew;
        }
        Intrinsics.throwUninitializedPropertyAccessException("deleteView");
        return null;
    }

    @Override // X.C0SEW
    public final View getContentView() {
        return LIZJ().getContentView();
    }

    @Override // X.C0SEW
    public final int LIZ(int i, int i2, boolean z, boolean z2) {
        return LIZJ().LIZ(i, i2, z, z2);
    }

    @Override // X.C0SEW
    public final int LIZIZ(int i, int i2, boolean z, boolean z2) {
        return LIZJ().LIZIZ(i, i2, z, z2);
    }
}
