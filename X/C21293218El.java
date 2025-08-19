package X;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18El, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21293218El {
    public final String LIZ;
    public boolean LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public Long LJ;
    public Boolean LJFF;
    public Boolean LJI;
    public List<C1BOY> LJII;
    public List<C1BOY> LJIIIIZZ;
    public List<C1BOY> LJIIIZ;
    public List<C1BOY> LJIIJ;
    public List<String> LJIIJJI;
    public String LJIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21293218El)) {
            return false;
        }
        C21293218El c21293218El = (C21293218El) obj;
        return Intrinsics.areEqual(this.LIZ, c21293218El.LIZ) && this.LIZIZ == c21293218El.LIZIZ && Intrinsics.areEqual(this.LIZJ, c21293218El.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c21293218El.LIZLLL) && Intrinsics.areEqual(this.LJ, c21293218El.LJ) && Intrinsics.areEqual(this.LJFF, c21293218El.LJFF) && Intrinsics.areEqual(this.LJI, c21293218El.LJI) && Intrinsics.areEqual(this.LJII, c21293218El.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c21293218El.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c21293218El.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c21293218El.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c21293218El.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c21293218El.LJIIL);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        Long l = this.LJ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Boolean bool = this.LJFF;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LJI;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        List<C1BOY> list = this.LJII;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        List<C1BOY> list2 = this.LJIIIIZZ;
        int iHashCode6 = (iHashCode5 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<C1BOY> list3 = this.LJIIIZ;
        int iHashCode7 = (iHashCode6 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<C1BOY> list4 = this.LJIIJ;
        int iHashCode8 = (iHashCode7 + (list4 == null ? 0 : list4.hashCode())) * 31;
        List<String> list5 = this.LJIIJJI;
        int iHashCode9 = (iHashCode8 + (list5 == null ? 0 : list5.hashCode())) * 31;
        String str = this.LJIIL;
        return iHashCode9 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "FetchDataRequestParam(reason=" + this.LIZ + ", isRetry=" + this.LIZIZ + ", uid=" + this.LIZJ + ", secUid=" + this.LIZLLL + ", editedTimestamp=" + this.LJ + ", isEditedTabs=" + this.LJFF + ", isEditedBottomTabs=" + this.LJI + ", tabs=" + this.LJII + ", showingTabs=" + this.LJIIIIZZ + ", userTabs=" + this.LJIIIZ + ", preList=" + this.LJIIJ + ", editRecordList=" + this.LJIIJJI + ", replacedBottom2Tab=" + this.LJIIL + ')';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C21293218El(String str, Long l, Boolean bool, Boolean bool2, List list, List list2, List list3, List list4, List list5, String str2, int i) {
        String str3;
        List list6 = list5;
        List list7 = list4;
        List list8 = list3;
        List list9 = list2;
        List list10 = list;
        Boolean bool3 = bool2;
        Boolean bool4 = bool;
        Long l2 = l;
        if ((i & 4) != 0) {
            str3 = "";
        } else {
            str3 = null;
        }
        this(str, false, str3, (i & 8) == 0 ? null : "", (i & 16) != 0 ? null : l2, (i & 32) != 0 ? null : bool4, (i & 64) != 0 ? null : bool3, (i & 128) != 0 ? null : list10, (i & 256) != 0 ? null : list9, (i & 512) != 0 ? null : list8, (i & 1024) != 0 ? null : list7, (i & 2048) != 0 ? null : list6, (i & 4096) == 0 ? str2 : null);
    }

    public C21293218El(String reason, boolean z, String uid, String secUid, Long l, Boolean bool, Boolean bool2, List<C1BOY> list, List<C1BOY> list2, List<C1BOY> list3, List<C1BOY> list4, List<String> list5, String str) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        this.LIZ = reason;
        this.LIZIZ = z;
        this.LIZJ = uid;
        this.LIZLLL = secUid;
        this.LJ = l;
        this.LJFF = bool;
        this.LJI = bool2;
        this.LJII = list;
        this.LJIIIIZZ = list2;
        this.LJIIIZ = list3;
        this.LJIIJ = list4;
        this.LJIIJJI = list5;
        this.LJIIL = str;
    }
}
