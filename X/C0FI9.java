package X;

import kotlin.ULong;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FI9, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FI9 {
    public final C0FID LIZ;
    public final long LIZIZ;
    public final C387540F1h LIZJ;
    public final C0FD4 LIZLLL;
    public final C0FIK LJ;
    public final C0FOV LJFF;
    public final String LJI;
    public final long LJII;
    public final C369730EUu LJIIIIZZ;
    public final C0FIZ LJIIIZ;
    public final C0FIV LJIIJ;
    public final long LJIIJJI;
    public final C0FIX LJIIL;
    public final C0FD6 LJIILIIL;
    public final AbstractC390430FCk LJIILJJIL;

    public final long LIZ() {
        return this.LIZ.LIZ();
    }

    public final int hashCode() {
        int iHashCode;
        int i;
        int i2;
        int i3;
        int iHashCode2;
        int iHashCode3;
        int iFloatToIntBits;
        int iHashCode4;
        int iHashCode5;
        int i4;
        int iHashCode6;
        long jLIZ = LIZ();
        int i5 = C0FBA.LJIIIIZZ;
        int iM2052hashCodeimpl = ULong.m2052hashCodeimpl(jLIZ) * 31;
        C0F22 brush = this.LIZ.getBrush();
        int iHashCode7 = 0;
        if (brush != null) {
            iHashCode = brush.hashCode();
        } else {
            iHashCode = 0;
        }
        int iFloatToIntBits2 = (((((iM2052hashCodeimpl + iHashCode) * 31) + Float.floatToIntBits(this.LIZ.getAlpha())) * 31) + C0FIR.LIZLLL(this.LIZIZ)) * 31;
        C387540F1h c387540F1h = this.LIZJ;
        if (c387540F1h != null) {
            i = c387540F1h.a;
        } else {
            i = 0;
        }
        int i6 = (iFloatToIntBits2 + i) * 31;
        C0FD4 c0fd4 = this.LIZLLL;
        if (c0fd4 != null) {
            i2 = c0fd4.LIZ;
        } else {
            i2 = 0;
        }
        int i7 = (i6 + i2) * 31;
        C0FIK c0fik = this.LJ;
        if (c0fik != null) {
            i3 = c0fik.LIZ;
        } else {
            i3 = 0;
        }
        int i8 = (i7 + i3) * 31;
        C0FOV c0fov = this.LJFF;
        if (c0fov != null) {
            iHashCode2 = c0fov.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i9 = (i8 + iHashCode2) * 31;
        String str = this.LJI;
        if (str != null) {
            iHashCode3 = str.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int iLIZLLL = (((i9 + iHashCode3) * 31) + C0FIR.LIZLLL(this.LJII)) * 31;
        C369730EUu c369730EUu = this.LJIIIIZZ;
        if (c369730EUu != null) {
            iFloatToIntBits = Float.floatToIntBits(c369730EUu.LIZ);
        } else {
            iFloatToIntBits = 0;
        }
        int i10 = (iLIZLLL + iFloatToIntBits) * 31;
        C0FIZ c0fiz = this.LJIIIZ;
        if (c0fiz != null) {
            iHashCode4 = c0fiz.hashCode();
        } else {
            iHashCode4 = 0;
        }
        int i11 = (i10 + iHashCode4) * 31;
        C0FIV c0fiv = this.LJIIJ;
        if (c0fiv != null) {
            iHashCode5 = c0fiv.hashCode();
        } else {
            iHashCode5 = 0;
        }
        int iM2052hashCodeimpl2 = (((i11 + iHashCode5) * 31) + ULong.m2052hashCodeimpl(this.LJIIJJI)) * 31;
        C0FIX c0fix = this.LJIIL;
        if (c0fix != null) {
            i4 = c0fix.LIZ;
        } else {
            i4 = 0;
        }
        int i12 = (iM2052hashCodeimpl2 + i4) * 31;
        C0FD6 c0fd6 = this.LJIILIIL;
        if (c0fd6 != null) {
            iHashCode6 = c0fd6.hashCode();
        } else {
            iHashCode6 = 0;
        }
        int i13 = (i12 + iHashCode6) * 31 * 31;
        AbstractC390430FCk abstractC390430FCk = this.LJIILJJIL;
        if (abstractC390430FCk != null) {
            iHashCode7 = abstractC390430FCk.hashCode();
        }
        return i13 + iHashCode7;
    }

    public final String toString() {
        return "SpanStyle(color=" + ((Object) C0FBA.LJII(LIZ())) + ", brush=" + this.LIZ.getBrush() + ", alpha=" + this.LIZ.getAlpha() + ", fontSize=" + ((Object) C0FIR.LJ(this.LIZIZ)) + ", fontWeight=" + this.LIZJ + ", fontStyle=" + this.LIZLLL + ", fontSynthesis=" + this.LJ + ", fontFamily=" + this.LJFF + ", fontFeatureSettings=" + this.LJI + ", letterSpacing=" + ((Object) C0FIR.LJ(this.LJII)) + ", baselineShift=" + this.LJIIIIZZ + ", textGeometricTransform=" + this.LJIIIZ + ", localeList=" + this.LJIIJ + ", background=" + ((Object) C0FBA.LJII(this.LJIIJJI)) + ", textDecoration=" + this.LJIIL + ", shadow=" + this.LJIILIIL + ", platformStyle=null, drawStyle=" + this.LJIILJJIL + ')';
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0FI9)) {
            return false;
        }
        C0FI9 c0fi9 = (C0FI9) obj;
        if (LIZIZ(c0fi9) && LIZJ(c0fi9)) {
            return true;
        }
        return false;
    }

    public final boolean LIZJ(C0FI9 c0fi9) {
        if (!Intrinsics.areEqual(this.LIZ, c0fi9.LIZ) || !Intrinsics.areEqual(this.LJIIL, c0fi9.LJIIL) || !Intrinsics.areEqual(this.LJIILIIL, c0fi9.LJIILIIL) || !Intrinsics.areEqual(this.LJIILJJIL, c0fi9.LJIILJJIL)) {
            return false;
        }
        return true;
    }

    public final boolean LIZIZ(C0FI9 c0fi9) {
        if (this == c0fi9) {
            return true;
        }
        if (!C0FIR.LIZ(this.LIZIZ, c0fi9.LIZIZ) || !Intrinsics.areEqual(this.LIZJ, c0fi9.LIZJ) || !Intrinsics.areEqual(this.LIZLLL, c0fi9.LIZLLL) || !Intrinsics.areEqual(this.LJ, c0fi9.LJ) || !Intrinsics.areEqual(this.LJFF, c0fi9.LJFF) || !Intrinsics.areEqual(this.LJI, c0fi9.LJI) || !C0FIR.LIZ(this.LJII, c0fi9.LJII) || !Intrinsics.areEqual(this.LJIIIIZZ, c0fi9.LJIIIIZZ) || !Intrinsics.areEqual(this.LJIIIZ, c0fi9.LJIIIZ) || !Intrinsics.areEqual(this.LJIIJ, c0fi9.LJIIJ)) {
            return false;
        }
        long j = this.LJIIJJI;
        long j2 = c0fi9.LJIIJJI;
        int i = C0FBA.LJIIIIZZ;
        if (ULong.m2047equalsimpl0(j, j2) && Intrinsics.areEqual((Object) null, (Object) null)) {
            return true;
        }
        return false;
    }

    public C0FI9(C0FID c0fid, long j, C387540F1h c387540F1h, C0FD4 c0fd4, C0FIK c0fik, C0FOV c0fov, String str, long j2, C369730EUu c369730EUu, C0FIZ c0fiz, C0FIV c0fiv, long j3, C0FIX c0fix, C0FD6 c0fd6, AbstractC390430FCk abstractC390430FCk) {
        this.LIZ = c0fid;
        this.LIZIZ = j;
        this.LIZJ = c387540F1h;
        this.LIZLLL = c0fd4;
        this.LJ = c0fik;
        this.LJFF = c0fov;
        this.LJI = str;
        this.LJII = j2;
        this.LJIIIIZZ = c369730EUu;
        this.LJIIIZ = c0fiz;
        this.LJIIJ = c0fiv;
        this.LJIIJJI = j3;
        this.LJIIL = c0fix;
        this.LJIILIIL = c0fd6;
        this.LJIILJJIL = abstractC390430FCk;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0FI9(long j, long j2, C387540F1h c387540F1h, C0FD4 c0fd4, C0FIK c0fik, C0FOV c0fov, String str, long j3, C369730EUu c369730EUu, C0FIZ c0fiz, C0FIV c0fiv, long j4, C0FIX c0fix, C0FD6 c0fd6, AbstractC390430FCk abstractC390430FCk) {
        this(C0FIG.LIZ(j), j2, c387540F1h, c0fd4, c0fik, c0fov, str, j3, c369730EUu, c0fiz, c0fiv, j4, c0fix, c0fd6, abstractC390430FCk);
        C0FID.LIZ.getClass();
    }

    public C0FI9(long j, long j2, C387540F1h c387540F1h, C0FD4 c0fd4, C0FIK c0fik, C0FOV c0fov, String str, long j3, C369730EUu c369730EUu, C0FIZ c0fiz, C0FIV c0fiv, long j4, C0FIX c0fix, C0FD6 c0fd6, int i) {
        this((i & 1) != 0 ? C0FBA.LJII : j, (i & 2) != 0 ? C0FIR.LIZJ : j2, (i & 4) != 0 ? null : c387540F1h, (i & 8) != 0 ? null : c0fd4, (i & 16) != 0 ? null : c0fik, (i & 32) != 0 ? null : c0fov, (i & 64) != 0 ? null : str, (i & 128) != 0 ? C0FIR.LIZJ : j3, (i & 256) != 0 ? null : c369730EUu, (i & 512) != 0 ? null : c0fiz, (i & 1024) != 0 ? null : c0fiv, (i & 2048) != 0 ? C0FBA.LJII : j4, (i & 4096) != 0 ? null : c0fix, (i & 8192) != 0 ? null : c0fd6, (AbstractC390430FCk) null);
    }
}
