package X;

import O.O;
import com.bytedance.android.livesdk.livecommerce.event.ECEventUtilsV2;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gkk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2345431Gkk {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public boolean LJFF;
    public final boolean LJI;
    public final String LJII;
    public boolean LJIIIIZZ;
    public int LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;
    public final boolean LJIIL;
    public final String LJIILIIL;
    public boolean LJIILJJIL;
    public final int LJIILL;
    public final int LJIILLIIL;
    public String LJIIZILJ;
    public volatile int LJIJ;
    public String LJIJI;
    public int LJIJJ;
    public boolean LJIJJLI;
    public boolean LJIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2345431Gkk)) {
            return false;
        }
        C2345431Gkk c2345431Gkk = (C2345431Gkk) obj;
        return Intrinsics.areEqual(this.LIZ, c2345431Gkk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2345431Gkk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2345431Gkk.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2345431Gkk.LIZLLL) && Intrinsics.areEqual(this.LJ, c2345431Gkk.LJ) && this.LJFF == c2345431Gkk.LJFF && this.LJI == c2345431Gkk.LJI && Intrinsics.areEqual(this.LJII, c2345431Gkk.LJII) && this.LJIIIIZZ == c2345431Gkk.LJIIIIZZ && this.LJIIIZ == c2345431Gkk.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c2345431Gkk.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c2345431Gkk.LJIIJJI) && this.LJIIL == c2345431Gkk.LJIIL && Intrinsics.areEqual(this.LJIILIIL, c2345431Gkk.LJIILIIL) && this.LJIILJJIL == c2345431Gkk.LJIILJJIL && this.LJIILL == c2345431Gkk.LJIILL && this.LJIILLIIL == c2345431Gkk.LJIILLIIL && Intrinsics.areEqual(this.LJIIZILJ, c2345431Gkk.LJIIZILJ);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237)) * 31;
        String str = this.LJII;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31) + this.LJIIIZ) * 31;
        String str2 = this.LJIIJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJIIJJI;
        int iHashCode4 = (((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + (this.LJIIL ? 1231 : 1237)) * 31;
        String str4 = this.LJIILIIL;
        int iHashCode5 = (((((((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31) + (this.LJIILJJIL ? 1231 : 1237)) * 31) + this.LJIILL) * 31) + this.LJIILLIIL) * 31;
        String str5 = this.LJIIZILJ;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        return O.C("LivePromotionListPageRequestParam(authorId=", this.LIZ, ", secAuthorId=", this.LIZIZ, ", roomId=", this.LIZJ, ", containerRoomId=", this.LIZLLL, ", roomUniqueKey=", this.LJ, ", isLinkmic=", Boolean.valueOf(this.LJFF), ", isDefaultTab=", Boolean.valueOf(this.LJI), ", liveListChannel=", this.LJII, ", autoApplyCoupon=", Boolean.valueOf(this.LJIIIIZZ), ", listApplyCoupon=", Integer.valueOf(this.LJIIIZ), ", extraEntranceInfo=", this.LJIIJ, ", monitorName=", this.LJIIJJI, ", closeOrderBanner=", Boolean.valueOf(this.LJIIL), ", relatedInfo=", this.LJIILIIL, ", recommendedProductDisplayed=", Boolean.valueOf(this.LJIILJJIL), ", pageSize=", Integer.valueOf(this.LJIILL), ", prefetchDistance=", Integer.valueOf(this.LJIILLIIL), ", anchorTabUniqueIndex=", this.LJIIZILJ, ')');
    }

    public final String LIZIZ() {
        return ECEventUtilsV2.LIZJ(ECEventUtilsV2.LIZ, "live_list_card", this.LJII, this.LJIIJ);
    }

    public static C2345431Gkk LIZ(C2345431Gkk c2345431Gkk) {
        String authorId = c2345431Gkk.LIZ;
        String secAuthorId = c2345431Gkk.LIZIZ;
        String roomId = c2345431Gkk.LIZJ;
        String containerRoomId = c2345431Gkk.LIZLLL;
        String roomUniqueKey = c2345431Gkk.LJ;
        boolean z = c2345431Gkk.LJFF;
        boolean z2 = c2345431Gkk.LJI;
        String str = c2345431Gkk.LJII;
        boolean z3 = c2345431Gkk.LJIIIIZZ;
        int i = c2345431Gkk.LJIIIZ;
        String str2 = c2345431Gkk.LJIIJ;
        String str3 = c2345431Gkk.LJIIJJI;
        boolean z4 = c2345431Gkk.LJIIL;
        String str4 = c2345431Gkk.LJIILIIL;
        boolean z5 = c2345431Gkk.LJIILJJIL;
        int i2 = c2345431Gkk.LJIILL;
        int i3 = c2345431Gkk.LJIILLIIL;
        String str5 = c2345431Gkk.LJIIZILJ;
        c2345431Gkk.getClass();
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(secAuthorId, "secAuthorId");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(containerRoomId, "containerRoomId");
        Intrinsics.checkNotNullParameter(roomUniqueKey, "roomUniqueKey");
        return new C2345431Gkk(authorId, secAuthorId, roomId, containerRoomId, roomUniqueKey, z, z2, str, z3, i, str2, str3, z4, str4, z5, i2, i3, str5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C2345431Gkk(String str, String str2, String str3, String str4, String str5, boolean z, boolean z2, String str6, boolean z3, int i, String str7, String str8, boolean z4, String str9, boolean z5, String str10, int i2) {
        int iLiveListLoadPageSize;
        int iLiveListLoadPagePrefetchDistance;
        boolean z6 = z5;
        String str11 = str9;
        String str12 = str8;
        String str13 = (i2 & 1024) != 0 ? null : str7;
        str12 = (i2 & 2048) != 0 ? null : str12;
        str11 = (i2 & 8192) != 0 ? null : str11;
        z6 = (i2 & 16384) != 0 ? false : z6;
        if ((32768 & i2) != 0) {
            iLiveListLoadPageSize = EComABUtils.liveListLoadPageSize();
        } else {
            iLiveListLoadPageSize = 0;
        }
        if ((65536 & i2) != 0) {
            iLiveListLoadPagePrefetchDistance = EComABUtils.liveListLoadPagePrefetchDistance();
        } else {
            iLiveListLoadPagePrefetchDistance = 0;
        }
        this(str, str2, str3, str4, str5, z, z2, str6, z3, i, str13, str12, z4, str11, z6, iLiveListLoadPageSize, iLiveListLoadPagePrefetchDistance, (i2 & 131072) == 0 ? str10 : null);
    }

    public C2345431Gkk(String authorId, String secAuthorId, String roomId, String containerRoomId, String roomUniqueKey, boolean z, boolean z2, String str, boolean z3, int i, String str2, String str3, boolean z4, String str4, boolean z5, int i2, int i3, String str5) {
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(secAuthorId, "secAuthorId");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(containerRoomId, "containerRoomId");
        Intrinsics.checkNotNullParameter(roomUniqueKey, "roomUniqueKey");
        this.LIZ = authorId;
        this.LIZIZ = secAuthorId;
        this.LIZJ = roomId;
        this.LIZLLL = containerRoomId;
        this.LJ = roomUniqueKey;
        this.LJFF = z;
        this.LJI = z2;
        this.LJII = str;
        this.LJIIIIZZ = z3;
        this.LJIIIZ = i;
        this.LJIIJ = str2;
        this.LJIIJJI = str3;
        this.LJIIL = z4;
        this.LJIILIIL = str4;
        this.LJIILJJIL = z5;
        this.LJIILL = i2;
        this.LJIILLIIL = i3;
        this.LJIIZILJ = str5;
    }
}
