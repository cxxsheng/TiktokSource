package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import java.util.Set;

/* renamed from: X.14Uf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20315014Uf {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final C20315314Ui LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final C14UX LJ;
    public final String LJFF;
    public final Set<String> LJI;
    public final boolean LJII;

    public C20315014Uf() {
        throw null;
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), this.LIZJ, Integer.valueOf(this.LIZLLL), this.LJ, this.LJFF, this.LJI, Boolean.valueOf(this.LJII)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20315014Uf) {
            return CheckNpe.checkEqual(((C20315014Uf) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EventConfig:%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C20315014Uf(C20315314Ui c20315314Ui, int i, int i2, C14UX c14ux, String str, Set set, boolean z, int i3) {
        String str2;
        i = (i3 & 2) != 0 ? 1 : i;
        if ((i3 & 4) != 0) {
            str2 = "";
        } else {
            str2 = null;
        }
        i2 = (i3 & 8) != 0 ? 0 : i2;
        c14ux = (i3 & 16) != 0 ? null : c14ux;
        str = (i3 & 32) != 0 ? null : str;
        set = (i3 & 64) != 0 ? null : set;
        z = (i3 & 128) != 0 ? false : z;
        this.LIZ = c20315314Ui;
        this.LIZIZ = i;
        this.LIZJ = str2;
        this.LIZLLL = i2;
        this.LJ = c14ux;
        this.LJFF = str;
        this.LJI = set;
        this.LJII = z;
    }
}
