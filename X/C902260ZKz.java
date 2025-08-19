package X;

import java.util.ArrayList;

/* renamed from: X.0ZKz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C902260ZKz {
    public C902210ZKu LIZ;
    public final ArrayList<C902210ZKu> LIZIZ = new ArrayList<>();
    public boolean LIZJ = false;
    public boolean LIZLLL = false;
    public boolean LJ = false;
    public final boolean LJFF = C0ZL5.LIZIZ();
    public final boolean LJI = C0ZL5.LIZ.LIZJ();
    public final boolean LJII = C0ZLN.LIZ.getValue().LIZ;

    public final boolean LIZ() {
        if (this.LJI) {
            return this.LJII;
        }
        return C0ZLN.LIZ.getValue().LIZ;
    }

    public final void LIZIZ(boolean z, boolean z2) {
        if (!LIZ()) {
            return;
        }
        if (z) {
            this.LIZLLL = true;
        }
        if (z2) {
            this.LJ = true;
        }
        if (this.LIZLLL && this.LJ && !this.LIZJ) {
            this.LIZJ = true;
            this.LIZLLL = false;
            this.LJ = false;
            this.LIZIZ.clear();
            C902210ZKu c902210ZKu = this.LIZ;
            if (c902210ZKu != null) {
                c902210ZKu.LIZLLL = System.currentTimeMillis();
                this.LIZIZ.add(this.LIZ);
                this.LIZ = null;
            }
        }
    }
}
