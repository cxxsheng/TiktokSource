package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0F9o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C389690F9o implements InterfaceC389780F9x {
    public C389600F9f LIZ;

    @Override // X.InterfaceC389780F9x
    public final void dismiss(String str) {
        C389600F9f c389600F9f = null;
        if (str != null) {
            C389600F9f c389600F9f2 = this.LIZ;
            if (c389600F9f2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("panelParams");
                c389600F9f2 = null;
            }
            c389600F9f2.getClass();
            c389600F9f2.LJFF = str;
        }
        C389600F9f c389600F9f3 = this.LIZ;
        if (c389600F9f3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelParams");
        } else {
            c389600F9f = c389600F9f3;
        }
        C2219741BnV.LIZ(c389600F9f.LJIIIIZZ);
    }
}
