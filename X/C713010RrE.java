package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RrE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C713010RrE {
    public final boolean LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final String LJ;
    public final C713000RrD LJFF;

    public C713010RrE(boolean z, int i, boolean z2, boolean z3, String lensModelPath, C713000RrD hdrLensNightInfo) {
        Intrinsics.checkNotNullParameter(lensModelPath, "lensModelPath");
        Intrinsics.checkNotNullParameter(hdrLensNightInfo, "hdrLensNightInfo");
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = z2;
        this.LIZLLL = z3;
        this.LJ = lensModelPath;
        this.LJFF = hdrLensNightInfo;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C713010RrE(boolean z, int i, boolean z2, String str, C713000RrD c713000RrD, int i2) {
        boolean z3;
        C713000RrD c713000RrD2 = c713000RrD;
        String str2 = str;
        boolean z4 = z2;
        if ((i2 & 4) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this(z, i, z3, (i2 & 8) != 0 ? false : z4, (i2 & 16) != 0 ? "" : str2, (i2 & 32) != 0 ? new C713000RrD("", false, "", false, false, 0, 0) : c713000RrD2);
    }
}
