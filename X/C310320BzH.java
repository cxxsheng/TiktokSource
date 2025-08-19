package X;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BzH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C310320BzH {
    public final String LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final String LJI;
    public final IRoom LJII;
    public final String LJIIIIZZ;
    public final Long LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;
    public final Long LJIIL;
    public final String LJIILIIL;
    public final Map<String, String> LJIILJJIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C310320BzH)) {
            return false;
        }
        C310320BzH c310320BzH = (C310320BzH) obj;
        return Intrinsics.areEqual(this.LIZ, c310320BzH.LIZ) && this.LIZIZ == c310320BzH.LIZIZ && this.LIZJ == c310320BzH.LIZJ && Intrinsics.areEqual(this.LIZLLL, c310320BzH.LIZLLL) && this.LJ == c310320BzH.LJ && this.LJFF == c310320BzH.LJFF && Intrinsics.areEqual(this.LJI, c310320BzH.LJI) && Intrinsics.areEqual(this.LJII, c310320BzH.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c310320BzH.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c310320BzH.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c310320BzH.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c310320BzH.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c310320BzH.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c310320BzH.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c310320BzH.LJIILJJIL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((((((((((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + this.LIZLLL.hashCode()) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + this.LJI.hashCode()) * 31;
        IRoom iRoom = this.LJII;
        int iHashCode2 = (iHashCode + (iRoom == null ? 0 : iRoom.hashCode())) * 31;
        String str2 = this.LJIIIIZZ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.LJIIIZ;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        String str3 = this.LJIIJ;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJIIJJI;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Long l2 = this.LJIIL;
        int iHashCode7 = (iHashCode6 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str5 = this.LJIILIIL;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Map<String, String> map = this.LJIILJJIL;
        return iHashCode8 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "LogParamsWithPk(connectionType=" + this.LIZ + ", applySource=" + this.LIZIZ + ", isAutoJoin=" + this.LIZJ + ", linkCnt=" + this.LIZLLL + ", isFollowApply=" + this.LJ + ", isCameraOpen=" + this.LJFF + ", isQuickInvite=" + this.LJI + ", room=" + this.LJII + ", functionType=" + this.LJIIIIZZ + ", waitTime=" + this.LJIIIZ + ", overType=" + this.LJIIJ + ", breakPage=" + this.LJIIJJI + ", connectionDuration=" + this.LJIIL + ", cameraDuration=" + this.LJIILIIL + ", logMap=" + this.LJIILJJIL + ')';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C310320BzH(String str, int i, boolean z, String str2, boolean z2, boolean z3, String str3, IRoom iRoom, String str4, Long l, Map map, int i2) {
        String str5;
        Long l2;
        Map map2 = map;
        Long l3 = l;
        String str6 = (i2 & 256) != 0 ? null : str4;
        l3 = (i2 & 512) != 0 ? null : l3;
        if ((i2 & 1024) != 0) {
            str5 = "";
        } else {
            str5 = null;
        }
        String str7 = (i2 & 2048) == 0 ? null : "";
        if ((i2 & 4096) != 0) {
            l2 = 0L;
        } else {
            l2 = null;
        }
        this(str, i, z, str2, z2, z3, str3, iRoom, str6, l3, str5, str7, l2, null, (i2 & 16384) != 0 ? null : map2);
    }

    public C310320BzH(String str, int i, boolean z, String linkCnt, boolean z2, boolean z3, String isQuickInvite, IRoom iRoom, String str2, Long l, String str3, String str4, Long l2, String str5, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(linkCnt, "linkCnt");
        Intrinsics.checkNotNullParameter(isQuickInvite, "isQuickInvite");
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = z;
        this.LIZLLL = linkCnt;
        this.LJ = z2;
        this.LJFF = z3;
        this.LJI = isQuickInvite;
        this.LJII = iRoom;
        this.LJIIIIZZ = str2;
        this.LJIIIZ = l;
        this.LJIIJ = str3;
        this.LJIIJJI = str4;
        this.LJIIL = l2;
        this.LJIILIIL = str5;
        this.LJIILJJIL = map;
    }
}
