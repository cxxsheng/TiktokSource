package X;

import com.bytedance.android.ecom.arch.slice.adapter.ISlcAdapterItem;
import com.bytedance.android.shopping.anchorv3.repository.dto.PromotionRecommendResponse;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cnp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C328700Cnp {
    public final List<ISlcAdapterItem> LIZ;
    public final C0CWZ LIZIZ;
    public final List<C0CYK> LIZJ;
    public final List<C0CZO> LIZLLL;
    public final List<C332620Cu9> LJ;
    public final C327490Cls LJFF;
    public final C326790Ckk LJI;
    public final PromotionRecommendResponse LJII;
    public final List<ISlcAdapterItem> LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C328700Cnp)) {
            return false;
        }
        C328700Cnp c328700Cnp = (C328700Cnp) obj;
        return Intrinsics.areEqual(this.LIZ, c328700Cnp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c328700Cnp.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c328700Cnp.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c328700Cnp.LIZLLL) && Intrinsics.areEqual(this.LJ, c328700Cnp.LJ) && Intrinsics.areEqual(this.LJFF, c328700Cnp.LJFF) && Intrinsics.areEqual(this.LJI, c328700Cnp.LJI) && Intrinsics.areEqual(this.LJII, c328700Cnp.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c328700Cnp.LJIIIIZZ);
    }

    public final int hashCode() {
        List<ISlcAdapterItem> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        C0CWZ c0cwz = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c0cwz == null ? 0 : c0cwz.hashCode())) * 31;
        List<C0CYK> list2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<C0CZO> list3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<C332620Cu9> list4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (list4 == null ? 0 : list4.hashCode())) * 31;
        C327490Cls c327490Cls = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c327490Cls == null ? 0 : c327490Cls.hashCode())) * 31;
        C326790Ckk c326790Ckk = this.LJI;
        int iHashCode7 = (iHashCode6 + (c326790Ckk == null ? 0 : c326790Ckk.hashCode())) * 31;
        PromotionRecommendResponse promotionRecommendResponse = this.LJII;
        int iHashCode8 = (iHashCode7 + (promotionRecommendResponse == null ? 0 : promotionRecommendResponse.hashCode())) * 31;
        List<ISlcAdapterItem> list5 = this.LJIIIIZZ;
        return iHashCode8 + (list5 != null ? list5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PdListStateHolder(componentVOS=");
        sb.append(this.LIZ);
        sb.append(", detailHeadVO=");
        sb.append(this.LIZIZ);
        sb.append(", detailImageVOS=");
        sb.append(this.LIZJ);
        sb.append(", unifiedTipsVOS=");
        sb.append(this.LIZLLL);
        sb.append(", guessUVOS=");
        sb.append(this.LJ);
        sb.append(", showGuessULike=");
        sb.append(this.LJFF);
        sb.append(", collapseInfo=");
        sb.append(this.LJI);
        sb.append(", shopRecommends=");
        sb.append(this.LJII);
        sb.append(", instantRevisionRecommendData=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C328700Cnp() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public C328700Cnp(C327490Cls c327490Cls, PromotionRecommendResponse promotionRecommendResponse, C326790Ckk c326790Ckk, C0CWZ c0cwz, List list, List list2, List list3, List list4, List list5) {
        this.LIZ = list;
        this.LIZIZ = c0cwz;
        this.LIZJ = list2;
        this.LIZLLL = list3;
        this.LJ = list4;
        this.LJFF = c327490Cls;
        this.LJI = c326790Ckk;
        this.LJII = promotionRecommendResponse;
        this.LJIIIIZZ = list5;
    }
}
