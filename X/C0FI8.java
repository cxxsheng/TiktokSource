package X;

import androidx.core.view.ViewCompat;
import kotlin.ULong;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FI8, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FI8 {
    public static final C0FI8 LIZLLL = new C0FI8(0, 0, null, 0, ViewCompat.MEASURED_SIZE_MASK);
    public final C0FI9 LIZ;
    public final C0FIA LIZIZ;
    public final C0FHX LIZJ;

    public final long LIZIZ() {
        return this.LIZ.LIZ();
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2 = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        C0FHX c0fhx = this.LIZJ;
        if (c0fhx != null) {
            iHashCode = c0fhx.hashCode();
        } else {
            iHashCode = 0;
        }
        return iHashCode2 + iHashCode;
    }

    public final String toString() {
        return "TextStyle(color=" + ((Object) C0FBA.LJII(LIZIZ())) + ", brush=" + this.LIZ.LIZ.getBrush() + ", alpha=" + this.LIZ.LIZ.getAlpha() + ", fontSize=" + ((Object) C0FIR.LJ(this.LIZ.LIZIZ)) + ", fontWeight=" + this.LIZ.LIZJ + ", fontStyle=" + this.LIZ.LIZLLL + ", fontSynthesis=" + this.LIZ.LJ + ", fontFamily=" + this.LIZ.LJFF + ", fontFeatureSettings=" + this.LIZ.LJI + ", letterSpacing=" + ((Object) C0FIR.LJ(this.LIZ.LJII)) + ", baselineShift=" + this.LIZ.LJIIIIZZ + ", textGeometricTransform=" + this.LIZ.LJIIIZ + ", localeList=" + this.LIZ.LJIIJ + ", background=" + ((Object) C0FBA.LJII(this.LIZ.LJIIJJI)) + ", textDecoration=" + this.LIZ.LJIIL + ", shadow=" + this.LIZ.LJIILIIL + ", drawStyle=" + this.LIZ.LJIILJJIL + ", textAlign=" + ((Object) C0FJK.LIZ(this.LIZIZ.LIZ)) + ", textDirection=" + ((Object) C391970FIi.LIZ(this.LIZIZ.LIZIZ)) + ", lineHeight=" + ((Object) C0FIR.LJ(this.LIZIZ.LIZJ)) + ", textIndent=" + this.LIZIZ.LIZLLL + ", platformStyle=" + this.LIZJ + ", lineHeightStyle=" + this.LIZIZ.LJFF + ", lineBreak=" + ((Object) C0FJZ.LIZ(this.LIZIZ.LJI)) + ", hyphens=" + ((Object) C0FIL.LIZ(this.LIZIZ.LJII)) + ", textMotion=" + this.LIZIZ.LJIIIIZZ + ')';
    }

    public final boolean LIZJ(C0FI8 c0fi8) {
        if (this != c0fi8) {
            if (Intrinsics.areEqual(this.LIZIZ, c0fi8.LIZIZ) && this.LIZ.LIZIZ(c0fi8.LIZ)) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0FI8)) {
            return false;
        }
        C0FI8 c0fi8 = (C0FI8) obj;
        if (Intrinsics.areEqual(this.LIZ, c0fi8.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0fi8.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0fi8.LIZJ)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0FI8(C0FI9 c0fi9, C0FIA c0fia) {
        C0FHX c0fhx;
        c0fi9.getClass();
        C391920FId c391920FId = c0fia.LJ;
        if (c391920FId == null) {
            c0fhx = null;
        } else {
            c0fhx = new C0FHX(c391920FId);
        }
        this(c0fi9, c0fia, c0fhx);
    }

    public C0FI8(C0FI9 c0fi9, C0FIA c0fia, C0FHX c0fhx) {
        this.LIZ = c0fi9;
        this.LIZIZ = c0fia;
        this.LIZJ = c0fhx;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0FI8(long j, long j2, C387540F1h c387540F1h, long j3, int i) {
        long j4;
        int i2;
        int i3;
        int i4;
        long j5 = j3;
        C387540F1h c387540F1h2 = c387540F1h;
        long j6 = j2;
        long j7 = (i & 1) != 0 ? C0FBA.LJII : j;
        j6 = (i & 2) != 0 ? C0FIR.LIZJ : j6;
        c387540F1h2 = (i & 4) != 0 ? null : c387540F1h2;
        if ((i & 128) != 0) {
            j4 = C0FIR.LIZJ;
        } else {
            j4 = 0;
        }
        j5 = (i & 2048) != 0 ? C0FBA.LJII : j5;
        if ((32768 & i) != 0) {
            i2 = Integer.MIN_VALUE;
        } else {
            i2 = 0;
        }
        if ((65536 & i) != 0) {
            i3 = Integer.MIN_VALUE;
        } else {
            i3 = 0;
        }
        long j8 = (131072 & i) != 0 ? C0FIR.LIZJ : 0L;
        int i5 = 2097152 & i;
        if ((i & 4194304) != 0) {
            i4 = Integer.MIN_VALUE;
        } else {
            i4 = 0;
        }
        this(new C0FI9(j7, j6, c387540F1h2, (C0FD4) null, (C0FIK) null, (C0FOV) null, (String) null, j4, (C369730EUu) null, (C0FIZ) null, (C0FIV) null, j5, (C0FIX) null, (C0FD6) null, (AbstractC390430FCk) null), new C0FIA(i2, i3, j8, null, null, null, 0, i4, null), null);
    }

    public static C0FI8 LIZLLL(int i, int i2, long j, long j2, long j3, long j4, C0FI8 c0fi8, C0FOV c0fov, C0FD4 c0fd4, C387540F1h c387540F1h, C0FIX c0fix) {
        long j5;
        int i3;
        int i4;
        long j6 = j4;
        int i5 = i;
        long j7 = j2;
        C0FOV c0fov2 = c0fov;
        long j8 = j3;
        C387540F1h c387540F1h2 = c387540F1h;
        C0FD4 c0fd42 = c0fd4;
        long j9 = j;
        if ((i2 & 1) != 0) {
            j9 = C0FBA.LJII;
        }
        if ((i2 & 2) != 0) {
            j7 = C0FIR.LIZJ;
        }
        C0FIX c0fix2 = null;
        if ((i2 & 4) != 0) {
            c387540F1h2 = null;
        }
        if ((i2 & 8) != 0) {
            c0fd42 = null;
        }
        if ((i2 & 32) != 0) {
            c0fov2 = null;
        }
        if ((i2 & 128) != 0) {
            j8 = C0FIR.LIZJ;
        }
        if ((i2 & 2048) != 0) {
            j5 = C0FBA.LJII;
        } else {
            j5 = 0;
        }
        if ((i2 & 4096) == 0) {
            c0fix2 = c0fix;
        }
        if ((32768 & i2) != 0) {
            i5 = Integer.MIN_VALUE;
        }
        if ((65536 & i2) != 0) {
            i3 = Integer.MIN_VALUE;
        } else {
            i3 = 0;
        }
        if ((131072 & i2) != 0) {
            j6 = C0FIR.LIZJ;
        }
        int i6 = 1048576 & i2;
        if ((i2 & 2097152) != 0) {
            i4 = Integer.MIN_VALUE;
        } else {
            i4 = 0;
        }
        C0FI9 c0fi9LIZ = C0FI7.LIZ(c0fi8.LIZ, j9, null, Float.NaN, j7, c387540F1h2, c0fd42, null, c0fov2, null, j8, null, null, null, j5, c0fix2, null, null);
        C0FIA c0fiaLIZ = C0FIB.LIZ(c0fi8.LIZIZ, i5, i3, j6, null, null, null, 0, i4, null);
        if (c0fi8.LIZ == c0fi9LIZ && c0fi8.LIZIZ == c0fiaLIZ) {
            return c0fi8;
        }
        return new C0FI8(c0fi9LIZ, c0fiaLIZ);
    }

    public static C0FI8 LIZ(int i, long j, long j2, long j3, C0FHX c0fhx, C0FI8 c0fi8, C0FOV c0fov, C0FD4 c0fd4, C387540F1h c387540F1h, C369730EUu c369730EUu, C0FD0 c0fd0) {
        long jLIZ;
        C0FIK c0fik;
        String str;
        C0FIZ c0fiz;
        C0FIV c0fiv;
        C0FIX c0fix;
        C0FD6 c0fd6;
        AbstractC390430FCk abstractC390430FCk;
        int i2;
        int i3;
        C0FIC c0fic;
        int i4;
        C392020FIn c392020FIn;
        C0FID c0fidLIZ;
        C391920FId c391920FId;
        C0FD0 c0fd02 = c0fd0;
        C0FHX c0fhx2 = c0fhx;
        C0FOV c0fov2 = c0fov;
        long j4 = j3;
        long j5 = j2;
        C387540F1h c387540F1h2 = c387540F1h;
        C369730EUu c369730EUu2 = c369730EUu;
        C0FD4 c0fd42 = c0fd4;
        long j6 = j;
        long j7 = 0;
        if ((i & 1) != 0) {
            jLIZ = c0fi8.LIZ.LIZ();
        } else {
            jLIZ = 0;
        }
        if ((i & 2) != 0) {
            j6 = c0fi8.LIZ.LIZIZ;
        }
        if ((i & 4) != 0) {
            c387540F1h2 = c0fi8.LIZ.LIZJ;
        }
        if ((i & 8) != 0) {
            c0fd42 = c0fi8.LIZ.LIZLLL;
        }
        if ((i & 16) != 0) {
            c0fik = c0fi8.LIZ.LJ;
        } else {
            c0fik = null;
        }
        if ((i & 32) != 0) {
            c0fov2 = c0fi8.LIZ.LJFF;
        }
        if ((i & 64) != 0) {
            str = c0fi8.LIZ.LJI;
        } else {
            str = null;
        }
        if ((i & 128) != 0) {
            j5 = c0fi8.LIZ.LJII;
        }
        if ((i & 256) != 0) {
            c369730EUu2 = c0fi8.LIZ.LJIIIIZZ;
        }
        if ((i & 512) != 0) {
            c0fiz = c0fi8.LIZ.LJIIIZ;
        } else {
            c0fiz = null;
        }
        if ((i & 1024) != 0) {
            c0fiv = c0fi8.LIZ.LJIIJ;
        } else {
            c0fiv = null;
        }
        if ((i & 2048) != 0) {
            j7 = c0fi8.LIZ.LJIIJJI;
        }
        if ((i & 4096) != 0) {
            c0fix = c0fi8.LIZ.LJIIL;
        } else {
            c0fix = null;
        }
        if ((i & 8192) != 0) {
            c0fd6 = c0fi8.LIZ.LJIILIIL;
        } else {
            c0fd6 = null;
        }
        if ((i & 16384) != 0) {
            abstractC390430FCk = c0fi8.LIZ.LJIILJJIL;
        } else {
            abstractC390430FCk = null;
        }
        int i5 = 0;
        if ((32768 & i) != 0) {
            i2 = c0fi8.LIZIZ.LIZ;
        } else {
            i2 = 0;
        }
        if ((65536 & i) != 0) {
            i3 = c0fi8.LIZIZ.LIZIZ;
        } else {
            i3 = 0;
        }
        if ((131072 & i) != 0) {
            j4 = c0fi8.LIZIZ.LIZJ;
        }
        if ((262144 & i) != 0) {
            c0fic = c0fi8.LIZIZ.LIZLLL;
        } else {
            c0fic = null;
        }
        if ((524288 & i) != 0) {
            c0fhx2 = c0fi8.LIZJ;
        }
        if ((1048576 & i) != 0) {
            c0fd02 = c0fi8.LIZIZ.LJFF;
        }
        if ((2097152 & i) != 0) {
            i4 = c0fi8.LIZIZ.LJI;
        } else {
            i4 = 0;
        }
        if ((4194304 & i) != 0) {
            i5 = c0fi8.LIZIZ.LJII;
        }
        if ((i & 8388608) != 0) {
            c392020FIn = c0fi8.LIZIZ.LJIIIIZZ;
        } else {
            c392020FIn = null;
        }
        c0fi8.getClass();
        if (ULong.m2047equalsimpl0(jLIZ, c0fi8.LIZ.LIZ())) {
            c0fidLIZ = c0fi8.LIZ.LIZ;
        } else {
            C0FID.LIZ.getClass();
            c0fidLIZ = C0FIG.LIZ(jLIZ);
        }
        C0FI9 c0fi9 = new C0FI9(c0fidLIZ, j6, c387540F1h2, c0fd42, c0fik, c0fov2, str, j5, c369730EUu2, c0fiz, c0fiv, j7, c0fix, c0fd6, abstractC390430FCk);
        if (c0fhx2 != null) {
            c391920FId = c0fhx2.LIZ;
        } else {
            c391920FId = null;
        }
        return new C0FI8(c0fi9, new C0FIA(i2, i3, j4, c0fic, c391920FId, c0fd02, i4, i5, c392020FIn), c0fhx2);
    }
}
