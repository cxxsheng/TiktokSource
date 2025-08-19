package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kp6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C533330Kp6 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Long LIZLLL;
    public final Long LJ;
    public final Integer LJFF;
    public final Long LJI;
    public final String LJII;
    public final Boolean LJIIIIZZ;
    public final String LJIIIZ;
    public final Integer LJIIJ;
    public final String LJIIJJI;

    /* JADX WARN: Multi-variable type inference failed */
    public C533330Kp6() {
        this(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 4095);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C533330Kp6)) {
            return false;
        }
        C533330Kp6 c533330Kp6 = (C533330Kp6) obj;
        return Intrinsics.areEqual(this.LIZ, c533330Kp6.LIZ) && Intrinsics.areEqual(this.LIZIZ, c533330Kp6.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c533330Kp6.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c533330Kp6.LIZLLL) && Intrinsics.areEqual(this.LJ, c533330Kp6.LJ) && Intrinsics.areEqual(this.LJFF, c533330Kp6.LJFF) && Intrinsics.areEqual(this.LJI, c533330Kp6.LJI) && Intrinsics.areEqual(this.LJII, c533330Kp6.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c533330Kp6.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c533330Kp6.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c533330Kp6.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c533330Kp6.LJIIJJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Integer num = this.LJFF;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        Long l3 = this.LJI;
        int iHashCode7 = (iHashCode6 + (l3 == null ? 0 : l3.hashCode())) * 31;
        String str4 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str5 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num2 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str6 = this.LJIIJJI;
        return iHashCode11 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        return "FacialInfo(uid=" + this.LIZ + ", topicId=" + this.LIZIZ + ", conversationId=" + this.LIZJ + ", conversationShortId=" + this.LIZLLL + ", exerciseConversationShortId=" + this.LJ + ", conversationType=" + this.LJFF + ", messageId=" + this.LJI + ", msgUUId=" + this.LJII + ", isFromBackFlow=" + this.LJIIIIZZ + ", enterFrom=" + this.LJIIIZ + ", isMute=" + this.LJIIJ + ", reflowChannel=" + this.LJIIJJI + ')';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C533330Kp6(String str, String str2, String str3, Long l, Long l2, Integer num, Long l3, String str4, int i) {
        Boolean bool;
        String str5 = str4;
        Long l4 = l3;
        Integer num2 = num;
        Long l5 = l2;
        Long l6 = l;
        String str6 = str3;
        String str7 = str2;
        String str8 = (i & 1) != 0 ? null : str;
        str7 = (i & 2) != 0 ? null : str7;
        str6 = (i & 4) != 0 ? null : str6;
        l6 = (i & 8) != 0 ? null : l6;
        l5 = (i & 16) != 0 ? null : l5;
        num2 = (i & 32) != 0 ? null : num2;
        l4 = (i & 64) != 0 ? null : l4;
        if ((i & 256) != 0) {
            bool = Boolean.FALSE;
        } else {
            bool = null;
        }
        this(str8, str7, str6, l6, l5, num2, l4, null, bool, (i & 512) != 0 ? null : str5, (i & 1024) != 0 ? -1 : null, null);
    }

    public C533330Kp6(String str, String str2, String str3, Long l, Long l2, Integer num, Long l3, String str4, Boolean bool, String str5, Integer num2, String str6) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = l;
        this.LJ = l2;
        this.LJFF = num;
        this.LJI = l3;
        this.LJII = str4;
        this.LJIIIIZZ = bool;
        this.LJIIIZ = str5;
        this.LJIIJ = num2;
        this.LJIIJJI = str6;
    }
}
