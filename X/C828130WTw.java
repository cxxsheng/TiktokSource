package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WTw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C828130WTw {
    public final boolean LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final Long LJIIIZ;
    public final int LJIIJ;
    public final boolean LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C828130WTw)) {
            return false;
        }
        C828130WTw c828130WTw = (C828130WTw) obj;
        return this.LIZ == c828130WTw.LIZ && Intrinsics.areEqual(this.LIZIZ, c828130WTw.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c828130WTw.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c828130WTw.LIZLLL) && Intrinsics.areEqual(this.LJ, c828130WTw.LJ) && Intrinsics.areEqual(this.LJFF, c828130WTw.LJFF) && Intrinsics.areEqual(this.LJI, c828130WTw.LJI) && Intrinsics.areEqual(this.LJII, c828130WTw.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c828130WTw.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c828130WTw.LJIIIZ) && this.LJIIJ == c828130WTw.LJIIJ && this.LJIIJJI == c828130WTw.LJIIJJI;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJI;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJII;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJIIIIZZ;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Long l = this.LJIIIZ;
        return ((((iHashCode8 + (l != null ? l.hashCode() : 0)) * 31) + this.LJIIJ) * 31) + (this.LJIIJJI ? 1231 : 1237);
    }

    public final String toString() {
        return "GameIntroCardInfo(show=" + this.LIZ + ", icon=" + this.LIZIZ + ", backImage=" + this.LIZJ + ", appName=" + this.LIZLLL + ", title=" + this.LJ + ", description=" + this.LJFF + ", btnText=" + this.LJI + ", backColor=" + this.LJII + ", url=" + this.LJIIIIZZ + ", duration=" + this.LJIIIZ + ", manualCloseTime=" + this.LJIIJ + ", autoLaunch=" + this.LJIIJJI + ')';
    }

    public static C828130WTw LIZ(C828130WTw c828130WTw, String str, String str2, String str3, int i, int i2) {
        boolean z;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        int i3 = i;
        String str9 = str3;
        String str10 = str2;
        String str11 = str;
        boolean z2 = false;
        if ((i2 & 1) != 0) {
            z = c828130WTw.LIZ;
        } else {
            z = false;
        }
        if ((i2 & 2) != 0) {
            str11 = c828130WTw.LIZIZ;
        }
        Long l = null;
        if ((i2 & 4) != 0) {
            str4 = c828130WTw.LIZJ;
        } else {
            str4 = null;
        }
        if ((i2 & 8) != 0) {
            str10 = c828130WTw.LIZLLL;
        }
        if ((i2 & 16) != 0) {
            str5 = c828130WTw.LJ;
        } else {
            str5 = null;
        }
        if ((i2 & 32) != 0) {
            str6 = c828130WTw.LJFF;
        } else {
            str6 = null;
        }
        if ((i2 & 64) != 0) {
            str7 = c828130WTw.LJI;
        } else {
            str7 = null;
        }
        if ((i2 & 128) != 0) {
            str8 = c828130WTw.LJII;
        } else {
            str8 = null;
        }
        if ((i2 & 256) != 0) {
            str9 = c828130WTw.LJIIIIZZ;
        }
        if ((i2 & 512) != 0) {
            l = c828130WTw.LJIIIZ;
        }
        if ((i2 & 1024) != 0) {
            i3 = c828130WTw.LJIIJ;
        }
        if ((i2 & 2048) != 0) {
            z2 = c828130WTw.LJIIJJI;
        }
        c828130WTw.getClass();
        return new C828130WTw(z, str11, str4, str10, str5, str6, str7, str8, str9, l, i3, z2);
    }

    public C828130WTw(boolean z, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Long l, int i, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = str6;
        this.LJII = str7;
        this.LJIIIIZZ = str8;
        this.LJIIIZ = l;
        this.LJIIJ = i;
        this.LJIIJJI = z2;
    }
}
