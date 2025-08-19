package X;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yNp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1859620yNp {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;
    public final boolean LJIIIZ;
    public final HashMap<String, String> LJIIJ;

    /* JADX WARN: Illegal instructions before constructor call */
    public C1859620yNp() {
        String str = null;
        boolean z = false;
        this(str, str, str, str, str, str, str, z, z, 2047);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1859620yNp)) {
            return false;
        }
        C1859620yNp c1859620yNp = (C1859620yNp) obj;
        return Intrinsics.areEqual(this.LIZ, c1859620yNp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1859620yNp.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1859620yNp.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1859620yNp.LIZLLL) && Intrinsics.areEqual(this.LJ, c1859620yNp.LJ) && Intrinsics.areEqual(this.LJFF, c1859620yNp.LJFF) && Intrinsics.areEqual(this.LJI, c1859620yNp.LJI) && this.LJII == c1859620yNp.LJII && this.LJIIIIZZ == c1859620yNp.LJIIIIZZ && this.LJIIIZ == c1859620yNp.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c1859620yNp.LJIIJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        int iHashCode5 = (((((((((((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + (this.LJII ? 1231 : 1237)) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31;
        HashMap<String, String> map = this.LJIIJ;
        return iHashCode5 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "MenuActionParams(eventName=" + this.LIZ + ", enterMethod=" + this.LIZIZ + ", chatType=" + this.LIZJ + ", conversationId=" + this.LIZLLL + ", accountType=" + this.LJ + ", enterFrom=" + this.LJFF + ", groupType=" + this.LJI + ", isStranger=" + this.LJII + ", showTabName=" + this.LJIIIIZZ + ", isQuitGroup=" + this.LJIIIZ + ", extraParams=" + this.LJIIJ + ')';
    }

    public /* synthetic */ C1859620yNp(String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z, boolean z2, int i) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) == 0 ? str5 : null, (i & 32) != 0 ? "" : str6, (i & 64) == 0 ? str7 : "", (i & 128) != 0 ? false : z, (i & 256) != 0 ? false : z2, false, null);
    }

    public C1859620yNp(String str, String str2, String str3, String str4, String str5, String enterFrom, String groupType, boolean z, boolean z2, boolean z3, HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(groupType, "groupType");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = enterFrom;
        this.LJI = groupType;
        this.LJII = z;
        this.LJIIIIZZ = z2;
        this.LJIIIZ = z3;
        this.LJIIJ = map;
    }
}
