package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G4p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C413880G4p {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final boolean LJFF;
    public final int LJI;
    public final boolean LJII;
    public final Map<String, String> LJIIIIZZ;

    public C413880G4p() {
        throw null;
    }

    public C413880G4p(String category, int i, int i2, int i3, int i4, boolean z, Map map, int i5) {
        String version;
        i = (i5 & 2) != 0 ? 0 : i;
        i2 = (i5 & 4) != 0 ? 0 : i2;
        i3 = (i5 & 8) != 0 ? 0 : i3;
        if ((i5 & 16) != 0) {
            version = "";
        } else {
            version = null;
        }
        i4 = (i5 & 64) != 0 ? 0 : i4;
        z = (i5 & 128) != 0 ? false : z;
        map = (i5 & 256) != 0 ? null : map;
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(version, "version");
        this.LIZ = category;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = version;
        this.LJFF = false;
        this.LJI = i4;
        this.LJII = z;
        this.LJIIIIZZ = map;
    }
}
