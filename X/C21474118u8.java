package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18u8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21474118u8 {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final String LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;
    public final boolean LJIIIZ;
    public final boolean LJIIJ;
    public final long LJIIJJI;
    public final int LJIIL;
    public final C21474318uA LJIILIIL;
    public final C21476118uS LJIILJJIL;
    public final boolean LJIILL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21474118u8)) {
            return false;
        }
        C21474118u8 c21474118u8 = (C21474118u8) obj;
        return this.LIZ == c21474118u8.LIZ && this.LIZIZ == c21474118u8.LIZIZ && this.LIZJ == c21474118u8.LIZJ && this.LIZLLL == c21474118u8.LIZLLL && this.LJ == c21474118u8.LJ && Intrinsics.areEqual(this.LJFF, c21474118u8.LJFF) && this.LJI == c21474118u8.LJI && this.LJII == c21474118u8.LJII && this.LJIIIIZZ == c21474118u8.LJIIIIZZ && this.LJIIIZ == c21474118u8.LJIIIZ && this.LJIIJ == c21474118u8.LJIIJ && this.LJIIJJI == c21474118u8.LJIIJJI && this.LJIIL == c21474118u8.LJIIL && Intrinsics.areEqual(this.LJIILIIL, c21474118u8.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c21474118u8.LJIILJJIL) && this.LJIILL == c21474118u8.LJIILL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v13, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v15, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v17, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v19, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v21, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v42 */
    /* JADX WARN: Type inference failed for: r0v43 */
    /* JADX WARN: Type inference failed for: r0v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v8, types: [boolean] */
    public final int hashCode() {
        boolean z = this.LIZ;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        ?? r02 = this.LIZIZ;
        int i2 = r02;
        if (r02 != 0) {
            i2 = 1;
        }
        int i3 = (i + i2) * 31;
        ?? r03 = this.LIZJ;
        int i4 = r03;
        if (r03 != 0) {
            i4 = 1;
        }
        int i5 = (i3 + i4) * 31;
        ?? r04 = this.LIZLLL;
        int i6 = r04;
        if (r04 != 0) {
            i6 = 1;
        }
        int i7 = (i5 + i6) * 31;
        ?? r05 = this.LJ;
        int i8 = r05;
        if (r05 != 0) {
            i8 = 1;
        }
        int i9 = (i7 + i8) * 31;
        String str = this.LJFF;
        int iHashCode = (i9 + (str == null ? 0 : str.hashCode())) * 31;
        ?? r06 = this.LJI;
        int i10 = r06;
        if (r06 != 0) {
            i10 = 1;
        }
        int i11 = (iHashCode + i10) * 31;
        ?? r07 = this.LJII;
        int i12 = r07;
        if (r07 != 0) {
            i12 = 1;
        }
        int i13 = (i11 + i12) * 31;
        ?? r08 = this.LJIIIIZZ;
        int i14 = r08;
        if (r08 != 0) {
            i14 = 1;
        }
        int i15 = (i13 + i14) * 31;
        ?? r09 = this.LJIIIZ;
        int i16 = r09;
        if (r09 != 0) {
            i16 = 1;
        }
        int i17 = (i15 + i16) * 31;
        ?? r010 = this.LJIIJ;
        int i18 = r010;
        if (r010 != 0) {
            i18 = 1;
        }
        long j = this.LJIIJJI;
        return ((((((((((i17 + i18) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.LJIIL) * 31) + this.LJIILIIL.hashCode()) * 31) + this.LJIILJJIL.hashCode()) * 31) + (this.LJIILL ? 1 : 0);
    }

    public final String toString() {
        return "AdVideoPlayConfig(enableVideoPlayHttps=" + this.LIZ + ", enableMediaCodecAudio=" + this.LIZIZ + ", enableHardwareDecode=" + this.LIZJ + ", enableVolumeBalance=" + this.LIZLLL + ", enableH265=" + this.LJ + ", videoResolution=" + this.LJFF + ", enableVideoLog=" + this.LJI + ", enableVideoDebugLog=" + this.LJII + ", enableAsyncVideoDecode=" + this.LJIIIIZZ + ", enableFallbackExoFirst=" + this.LJIIIZ + ", enableVideoPreload=" + this.LJIIJ + ", videoPreloadSize=" + this.LJIIJJI + ", enableSRType=" + this.LJIIL + ", bmfSrConfig=" + this.LJIILIIL + ", volumeBalanceConfig=" + this.LJIILJJIL + ", enableCPPBYTEVC1CodecOpt=" + this.LJIILL + ')';
    }

    public C21474118u8() {
        this(false, false, true, false, false, "720p", false, false, false, false, false, 1024L, 0, new C21474318uA(0, 0, 0, 0, 0, 0, 0, null, 255, null), new C21476118uS(false, false, null), false);
    }

    public C21474118u8(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, String str, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, long j, int i, C21474318uA bmfSrConfig, C21476118uS volumeBalanceConfig, boolean z11) {
        Intrinsics.checkNotNullParameter(bmfSrConfig, "bmfSrConfig");
        Intrinsics.checkNotNullParameter(volumeBalanceConfig, "volumeBalanceConfig");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = z5;
        this.LJFF = str;
        this.LJI = z6;
        this.LJII = z7;
        this.LJIIIIZZ = z8;
        this.LJIIIZ = z9;
        this.LJIIJ = z10;
        this.LJIIJJI = j;
        this.LJIIL = i;
        this.LJIILIIL = bmfSrConfig;
        this.LJIILJJIL = volumeBalanceConfig;
        this.LJIILL = z11;
    }
}
