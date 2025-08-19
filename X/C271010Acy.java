package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Acy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C271010Acy {
    public final Long LIZ;
    public final Long LIZIZ;
    public final Long LIZJ;
    public final Long LIZLLL;
    public final Long LJ;
    public final Long LJFF;
    public final String LJI;
    public final String LJII;
    public final Boolean LJIIIIZZ;
    public final boolean LJIIIZ;

    public C271010Acy() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C271010Acy)) {
            return false;
        }
        C271010Acy c271010Acy = (C271010Acy) obj;
        return Intrinsics.areEqual(this.LIZ, c271010Acy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c271010Acy.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c271010Acy.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c271010Acy.LIZLLL) && Intrinsics.areEqual(this.LJ, c271010Acy.LJ) && Intrinsics.areEqual(this.LJFF, c271010Acy.LJFF) && Intrinsics.areEqual(this.LJI, c271010Acy.LJI) && Intrinsics.areEqual(this.LJII, c271010Acy.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c271010Acy.LJIIIIZZ) && this.LJIIIZ == c271010Acy.LJIIIZ;
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (l4 == null ? 0 : l4.hashCode())) * 31;
        Long l5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (l5 == null ? 0 : l5.hashCode())) * 31;
        Long l6 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (l6 == null ? 0 : l6.hashCode())) * 31;
        String str = this.LJI;
        int iHashCode7 = (iHashCode6 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.LJIIIIZZ;
        return ((iHashCode8 + (bool != null ? bool.hashCode() : 0)) * 31) + (this.LJIIIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OrderSongUIState(orderSongUnReadNum=");
        sb.append(this.LIZ);
        sb.append(", applyListenUnreadNum=");
        sb.append(this.LIZIZ);
        sb.append(", applySingUnreadNum=");
        sb.append(this.LIZJ);
        sb.append(", multiChorusUnreadNum=");
        sb.append(this.LIZLLL);
        sb.append(", applyUnreadNum=");
        sb.append(this.LJ);
        sb.append(", applyTotalNum=");
        sb.append(this.LJFF);
        sb.append(", infoLynxUrl=");
        sb.append(this.LJI);
        sb.append(", highScoreSongCount=");
        sb.append(this.LJII);
        sb.append(", isRequestRecommendApi=");
        sb.append(this.LJIIIIZZ);
        sb.append(", isOrderSongDialogShown=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C271010Acy(int i) {
        this(0L, 0L, 0L, 0L, 0L, 0L, null, null, null, false);
    }

    public C271010Acy(Long l, Long l2, Long l3, Long l4, Long l5, Long l6, String str, String str2, Boolean bool, boolean z) {
        this.LIZ = l;
        this.LIZIZ = l2;
        this.LIZJ = l3;
        this.LIZLLL = l4;
        this.LJ = l5;
        this.LJFF = l6;
        this.LJI = str;
        this.LJII = str2;
        this.LJIIIIZZ = bool;
        this.LJIIIZ = z;
    }

    public static C271010Acy LIZ(C271010Acy c271010Acy, Long l, Long l2, Long l3, Long l4, Long l5, Long l6, String str, String str2, Boolean bool, boolean z, int i) {
        boolean z2 = z;
        Boolean bool2 = bool;
        String str3 = str2;
        String str4 = str;
        Long l7 = l6;
        Long l8 = l5;
        Long l9 = l4;
        Long l10 = l3;
        Long l11 = l2;
        Long l12 = l;
        if ((i & 1) != 0) {
            l12 = c271010Acy.LIZ;
        }
        if ((i & 2) != 0) {
            l11 = c271010Acy.LIZIZ;
        }
        if ((i & 4) != 0) {
            l10 = c271010Acy.LIZJ;
        }
        if ((i & 8) != 0) {
            l9 = c271010Acy.LIZLLL;
        }
        if ((i & 16) != 0) {
            l8 = c271010Acy.LJ;
        }
        if ((i & 32) != 0) {
            l7 = c271010Acy.LJFF;
        }
        if ((i & 64) != 0) {
            str4 = c271010Acy.LJI;
        }
        if ((i & 128) != 0) {
            str3 = c271010Acy.LJII;
        }
        if ((i & 256) != 0) {
            bool2 = c271010Acy.LJIIIIZZ;
        }
        if ((i & 512) != 0) {
            z2 = c271010Acy.LJIIIZ;
        }
        c271010Acy.getClass();
        return new C271010Acy(l12, l11, l10, l9, l8, l7, str4, str3, bool2, z2);
    }
}
