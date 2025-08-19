package X;

import com.ss.android.ugc.aweme.notice.api.bean.NoticeCount;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Cb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20267814Cb {
    public final boolean LIZ;
    public final C1D7I LIZIZ;
    public final int LIZJ;
    public final C2200651Axo LIZLLL;
    public final C1919780zwr LJ;
    public final int LJFF;
    public final int LJI;
    public final List<String> LJII;
    public final Boolean LJIIIIZZ;
    public final String LJIIIZ;
    public final NoticeCount LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20267814Cb)) {
            return false;
        }
        C20267814Cb c20267814Cb = (C20267814Cb) obj;
        return this.LIZ == c20267814Cb.LIZ && Intrinsics.areEqual(this.LIZIZ, c20267814Cb.LIZIZ) && this.LIZJ == c20267814Cb.LIZJ && Intrinsics.areEqual(this.LIZLLL, c20267814Cb.LIZLLL) && Intrinsics.areEqual(this.LJ, c20267814Cb.LJ) && this.LJFF == c20267814Cb.LJFF && this.LJI == c20267814Cb.LJI && Intrinsics.areEqual(this.LJII, c20267814Cb.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c20267814Cb.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c20267814Cb.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c20267814Cb.LJIIJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        C1D7I c1d7i = this.LIZIZ;
        int iHashCode = (((i + (c1d7i == null ? 0 : c1d7i.hashCode())) * 31) + this.LIZJ) * 31;
        C2200651Axo c2200651Axo = this.LIZLLL;
        int iHashCode2 = (iHashCode + (c2200651Axo == null ? 0 : c2200651Axo.hashCode())) * 31;
        C1919780zwr c1919780zwr = this.LJ;
        int iHashCode3 = (((((iHashCode2 + (c1919780zwr == null ? 0 : c1919780zwr.hashCode())) * 31) + this.LJFF) * 31) + this.LJI) * 31;
        List<String> list = this.LJII;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool = this.LJIIIIZZ;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.LJIIIZ;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        NoticeCount noticeCount = this.LJIIJ;
        return iHashCode6 + (noticeCount != null ? noticeCount.hashCode() : 0);
    }

    public final String toString() {
        return "MainTabAdvancedDotModel(showOrHide=" + this.LIZ + ", info=" + this.LIZIZ + ", type=" + this.LIZJ + ", itemInfo=" + this.LIZLLL + ", roomInfo=" + this.LJ + ", count=" + this.LJFF + ", noticeCountPullType=" + this.LJI + ", insertAwemeIds=" + this.LJII + ", showSpecialFollow=" + this.LJIIIIZZ + ", componentId=" + this.LJIIIZ + ", noticeCount=" + this.LJIIJ + ')';
    }

    public C20267814Cb(boolean z, C1D7I c1d7i, int i, C2200651Axo c2200651Axo, C1919780zwr c1919780zwr, int i2, int i3, List<String> list, Boolean bool, String str, NoticeCount noticeCount) {
        this.LIZ = z;
        this.LIZIZ = c1d7i;
        this.LIZJ = i;
        this.LIZLLL = c2200651Axo;
        this.LJ = c1919780zwr;
        this.LJFF = i2;
        this.LJI = i3;
        this.LJII = list;
        this.LJIIIIZZ = bool;
        this.LJIIIZ = str;
        this.LJIIJ = noticeCount;
    }
}
