package X;

import android.os.Bundle;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sow, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1645790sow {
    public final String LIZ;
    public final Map<String, String> LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final Bundle LJFF;
    public final Map<String, String> LJI;
    public final boolean LJII;
    public final Map<String, String> LJIIIIZZ;
    public final InterfaceC1647860ssH LJIIIZ;
    public final String LJIIJ;
    public final boolean LJIIJJI;
    public final boolean LJIIL;
    public final String LJIILIIL;
    public final boolean LJIILJJIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1645790sow)) {
            return false;
        }
        C1645790sow c1645790sow = (C1645790sow) obj;
        return Intrinsics.areEqual(this.LIZ, c1645790sow.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1645790sow.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1645790sow.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1645790sow.LIZLLL) && Intrinsics.areEqual(this.LJ, c1645790sow.LJ) && Intrinsics.areEqual(this.LJFF, c1645790sow.LJFF) && Intrinsics.areEqual(this.LJI, c1645790sow.LJI) && this.LJII == c1645790sow.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c1645790sow.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1645790sow.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1645790sow.LJIIJ) && this.LJIIJJI == c1645790sow.LJIIJJI && this.LJIIL == c1645790sow.LJIIL && Intrinsics.areEqual(this.LJIILIIL, c1645790sow.LJIILIIL) && this.LJIILJJIL == c1645790sow.LJIILJJIL;
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        String str = this.LIZLLL;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LJ.hashCode()) * 31;
        Bundle bundle = this.LJFF;
        int iHashCode3 = (iHashCode2 + (bundle == null ? 0 : bundle.hashCode())) * 31;
        Map<String, String> map = this.LJI;
        int iHashCode4 = (((iHashCode3 + (map == null ? 0 : map.hashCode())) * 31) + (this.LJII ? 1231 : 1237)) * 31;
        Map<String, String> map2 = this.LJIIIIZZ;
        return ((((((((((((iHashCode4 + (map2 != null ? map2.hashCode() : 0)) * 31) + this.LJIIIZ.hashCode()) * 31) + this.LJIIJ.hashCode()) * 31) + (this.LJIIJJI ? 1231 : 1237)) * 31) + (this.LJIIL ? 1231 : 1237)) * 31) + this.LJIILIIL.hashCode()) * 31) + (this.LJIILJJIL ? 1231 : 1237);
    }

    public final String toString() {
        return "GiftItemShowCommonParams(uid=" + this.LIZ + ", sweepLightShowTimes=" + this.LIZIZ + ", tabName=" + this.LIZJ + ", showGiftScene=" + this.LIZLLL + ", connectionType=" + this.LJ + ", giftLogExtra=" + this.LJFF + ", ktvReportParams=" + this.LJI + ", pageTypeNeedSort=" + this.LJII + ", extraParams=" + this.LJIIIIZZ + ", uiStrategy=" + this.LJIIIZ + ", toUserStatus=" + this.LJIIJ + ", toMultiUsers=" + this.LJIIJJI + ", isGroupLiveCompetition=" + this.LJIIL + ", toUserType=" + this.LJIILIIL + ", asyncLogOpt=" + this.LJIILJJIL + ')';
    }

    public C1645790sow(String uid, Map<String, String> sweepLightShowTimes, String tabName, String str, String connectionType, Bundle bundle, Map<String, String> map, boolean z, Map<String, String> map2, InterfaceC1647860ssH uiStrategy, String toUserStatus, boolean z2, boolean z3, String toUserType, boolean z4) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(sweepLightShowTimes, "sweepLightShowTimes");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(connectionType, "connectionType");
        Intrinsics.checkNotNullParameter(uiStrategy, "uiStrategy");
        Intrinsics.checkNotNullParameter(toUserStatus, "toUserStatus");
        Intrinsics.checkNotNullParameter(toUserType, "toUserType");
        this.LIZ = uid;
        this.LIZIZ = sweepLightShowTimes;
        this.LIZJ = tabName;
        this.LIZLLL = str;
        this.LJ = connectionType;
        this.LJFF = bundle;
        this.LJI = map;
        this.LJII = z;
        this.LJIIIIZZ = map2;
        this.LJIIIZ = uiStrategy;
        this.LJIIJ = toUserStatus;
        this.LJIIJJI = z2;
        this.LJIIL = z3;
        this.LJIILIIL = toUserType;
        this.LJIILJJIL = z4;
    }
}
