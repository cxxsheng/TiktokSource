package X;

import androidx.fragment.app.Fragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N7R, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N7R {
    public final Fragment LIZ;
    public C0N6B LIZIZ;
    public C0N6T LIZJ;
    public InterfaceC582760Mmd LIZLLL;
    public C0N68 LJ;
    public InterfaceC583500Mnp LJFF;

    public final C0N68 LIZ() {
        if (this.LJ == null) {
            this.LJ = (C0N68) C615020NxZ.LIZIZ(C0N68.class, this.LIZ);
        }
        return this.LJ;
    }

    public final C0N6T LIZIZ() {
        if (this.LIZJ == null) {
            this.LIZJ = (C0N6T) C615020NxZ.LIZIZ(C0N6T.class, this.LIZ);
        }
        return this.LIZJ;
    }

    public final C0N6B LIZJ() {
        if (this.LIZIZ == null) {
            this.LIZIZ = (C0N6B) C615020NxZ.LIZIZ(C0N6B.class, this.LIZ);
        }
        return this.LIZIZ;
    }

    public C0N7R(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = fragment;
    }
}
