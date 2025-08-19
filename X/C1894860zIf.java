package X;

import java.util.ArrayList;
import java.util.Locale;

/* renamed from: X.0zIf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1894860zIf {
    public final C1894850zIe LIZ;

    public final boolean LIZ() {
        return this.LIZ.LIZIZ();
    }

    public final String toString() {
        return String.format(Locale.US, "%s@%s[cancellationRequested=%s]", C1894860zIf.class.getName(), Integer.toHexString(hashCode()), Boolean.toString(this.LIZ.LIZIZ()));
    }

    public C1894860zIf(C1894850zIe c1894850zIe) {
        this.LIZ = c1894850zIe;
    }

    public final void LIZIZ(Runnable runnable) {
        C1894850zIe c1894850zIe = this.LIZ;
        synchronized (c1894850zIe.a) {
            c1894850zIe.LIZJ();
            C1894870zIg c1894870zIg = new C1894870zIg(c1894850zIe, runnable);
            if (c1894850zIe.d) {
                c1894870zIg.LIZ();
            } else {
                ((ArrayList) c1894850zIe.b).add(c1894870zIg);
            }
        }
    }
}
