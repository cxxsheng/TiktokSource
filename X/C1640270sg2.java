package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sg2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1640270sg2 {
    public final long LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final boolean LJ;

    public C1640270sg2() {
        this(0, 0L, 0, null, false, 31);
    }

    public C1640270sg2(int i, long j, int i2, String path, boolean z, int i3) {
        j = (i3 & 1) != 0 ? 0L : j;
        path = (i3 & 2) != 0 ? "" : path;
        i = (i3 & 4) != 0 ? 0 : i;
        i2 = (i3 & 8) != 0 ? 0 : i2;
        z = (i3 & 16) != 0 ? false : z;
        Intrinsics.checkNotNullParameter(path, "path");
        this.LIZ = j;
        this.LIZIZ = path;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = z;
    }
}
