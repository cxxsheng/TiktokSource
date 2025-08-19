package X;

import O.O;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0obZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1483740obZ {
    public int LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public final String LJFF;
    public final boolean LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;

    public C1483740obZ() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1483740obZ)) {
            return false;
        }
        C1483740obZ c1483740obZ = (C1483740obZ) obj;
        return this.LIZ == c1483740obZ.LIZ && Intrinsics.areEqual(this.LIZIZ, c1483740obZ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1483740obZ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1483740obZ.LIZLLL) && Intrinsics.areEqual(this.LJ, c1483740obZ.LJ) && Intrinsics.areEqual(this.LJFF, c1483740obZ.LJFF) && this.LJI == c1483740obZ.LJI && Intrinsics.areEqual(this.LJII, c1483740obZ.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1483740obZ.LJIIIIZZ) && this.LJIIIZ == c1483740obZ.LJIIIZ && this.LJIIJ == c1483740obZ.LJIIJ;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode5 = (((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31) + (this.LJI ? 1231 : 1237)) * 31;
        String str6 = this.LJII;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIIIIZZ;
        return ((((iHashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31) + (this.LJIIJ ? 1231 : 1237);
    }

    public final String toString() {
        return O.C("AppInfo(appId=", Integer.valueOf(this.LIZ), ", appName=", this.LIZIZ, ", versionCode=", this.LIZJ, ", versionName=", this.LIZLLL, ", channel=", this.LJ, ", language=", this.LJFF, ", isTeenMode=", Boolean.valueOf(this.LJI), ", appTheme=", this.LJII, ", updateVersionCode=", this.LJIIIIZZ, ", isVsFullScreen=", Boolean.valueOf(this.LJIIIZ), ", isDouyinLightMode=", Boolean.valueOf(this.LJIIJ), ')');
    }

    public C1483740obZ(int i) {
        this.LIZ = 0;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = false;
        this.LJII = null;
        this.LJIIIIZZ = null;
        this.LJIIIZ = false;
        this.LJIIJ = false;
    }
}
