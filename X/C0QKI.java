package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QKI, reason: invalid class name */
/* loaded from: classes8.dex */
public abstract class C0QKI implements InterfaceC1445080nbD {
    public abstract InterfaceC1453890npQ LIZLLL();

    public InterfaceC638270Oty LJ(Class c, Object caller) {
        Intrinsics.checkNotNullParameter(caller, "caller");
        Intrinsics.checkNotNullParameter(c, "c");
        return LIZLLL().getService(c);
    }
}
