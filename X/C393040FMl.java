package X;

import android.view.ViewStructure;

/* renamed from: X.0FMl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C393040FMl {
    public static final C393040FMl LIZ = new C393040FMl();

    public final int LIZ(ViewStructure viewStructure, int i) {
        return viewStructure.addChildCount(i);
    }

    public final ViewStructure LIZIZ(ViewStructure viewStructure, int i) {
        return viewStructure.newChild(i);
    }

    public final void LIZLLL(ViewStructure viewStructure, int i, String str, String str2, String str3) {
        viewStructure.setId(i, str, str2, str3);
    }

    public final void LIZJ(ViewStructure viewStructure, int i, int i2, int i3, int i4, int i5, int i6) {
        viewStructure.setDimens(i, i2, i3, i4, i5, i6);
    }
}
