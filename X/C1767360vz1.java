package X;

import java.lang.ref.WeakReference;

/* renamed from: X.0vz1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1767360vz1 {
    public static WeakReference<InterfaceC1767380vz3> LIZ;

    public static void LIZ(Throwable th) {
        InterfaceC1767380vz3 interfaceC1767380vz3;
        WeakReference<InterfaceC1767380vz3> weakReference = LIZ;
        if (weakReference != null && (interfaceC1767380vz3 = weakReference.get()) != null) {
            interfaceC1767380vz3.onException(th);
        }
    }
}
