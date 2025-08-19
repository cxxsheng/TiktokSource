package X;

import java.util.ArrayList;

/* renamed from: X.1B0H, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B0H {
    public final C1440650nU4 LIZ;

    public final String LIZJ() {
        return this.LIZ.LJ();
    }

    public C1B0H(String str) {
        this.LIZ = new C1440650nU4(str);
    }

    public final void LIZ(int i, String str) {
        this.LIZ.LIZIZ(str, i);
        C2249061Cth.LIZLLL();
        C1B0I c1b0i = C2249061Cth.LJFF.LIZ;
        if (c1b0i.LIZ == null) {
            c1b0i.LIZ = new ArrayList<>();
        }
        c1b0i.LIZ.add(str);
    }

    public final void LIZIZ(String str, String str2) {
        this.LIZ.LIZLLL(str, str2);
        C2249061Cth.LIZLLL();
        C1B0I c1b0i = C2249061Cth.LJFF.LIZ;
        if (c1b0i.LIZJ == null) {
            c1b0i.LIZJ = new ArrayList<>();
        }
        c1b0i.LIZJ.add(str);
    }
}
