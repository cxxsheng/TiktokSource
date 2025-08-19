package X;

import com.bytedance.android.ec.model.response.ECRitTag;
import com.bytedance.android.livesdk.livecommerce.network.response.ECPromotionEnhancedSearchEntry;
import com.bytedance.android.livesdk.livecommerce.network.response.ECPromotionEntry;
import com.bytedance.android.livesdk.livecommerce.network.response.ECPromotionHeaderLayoutControl;
import com.bytedance.android.livesdk.livecommerce.network.response.ECPromotionSingleEntry;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OJ7, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OJ7 {
    public static final /* synthetic */ int LJIILIIL = 0;
    public final Map<String, List<ECRitTag>> LIZ;
    public final Map<String, C0OJP> LIZIZ;
    public final C0OIQ LIZJ;
    public final C0OJB LIZLLL;
    public final C0OJ8 LJ;
    public final List<ECPromotionEntry> LJFF;
    public final Map<String, String> LJI;
    public final boolean LJII;
    public int LJIIIIZZ;
    public final boolean LJIIIZ;
    public final ECPromotionHeaderLayoutControl LJIIJ;
    public final ECPromotionEnhancedSearchEntry LJIIJJI;
    public final ECPromotionSingleEntry LJIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0OJ7)) {
            return false;
        }
        C0OJ7 c0oj7 = (C0OJ7) obj;
        return Intrinsics.areEqual(this.LIZ, c0oj7.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0oj7.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0oj7.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0oj7.LIZLLL) && Intrinsics.areEqual(this.LJ, c0oj7.LJ) && Intrinsics.areEqual(this.LJFF, c0oj7.LJFF) && Intrinsics.areEqual(this.LJI, c0oj7.LJI) && this.LJII == c0oj7.LJII && this.LJIIIIZZ == c0oj7.LJIIIIZZ && this.LJIIIZ == c0oj7.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c0oj7.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c0oj7.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c0oj7.LJIIL);
    }

    public final int hashCode() {
        Map<String, List<ECRitTag>> map = this.LIZ;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Map<String, C0OJP> map2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (map2 == null ? 0 : map2.hashCode())) * 31;
        C0OIQ c0oiq = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c0oiq == null ? 0 : c0oiq.hashCode())) * 31;
        C0OJB c0ojb = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c0ojb == null ? 0 : c0ojb.hashCode())) * 31;
        C0OJ8 c0oj8 = this.LJ;
        int iHashCode5 = (iHashCode4 + (c0oj8 == null ? 0 : c0oj8.hashCode())) * 31;
        List<ECPromotionEntry> list = this.LJFF;
        int iHashCode6 = (((((((((iHashCode5 + (list == null ? 0 : list.hashCode())) * 31) + this.LJI.hashCode()) * 31) + (this.LJII ? 1231 : 1237)) * 31) + this.LJIIIIZZ) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31;
        ECPromotionHeaderLayoutControl eCPromotionHeaderLayoutControl = this.LJIIJ;
        int iHashCode7 = (iHashCode6 + (eCPromotionHeaderLayoutControl == null ? 0 : eCPromotionHeaderLayoutControl.hashCode())) * 31;
        ECPromotionEnhancedSearchEntry eCPromotionEnhancedSearchEntry = this.LJIIJJI;
        int iHashCode8 = (iHashCode7 + (eCPromotionEnhancedSearchEntry == null ? 0 : eCPromotionEnhancedSearchEntry.hashCode())) * 31;
        ECPromotionSingleEntry eCPromotionSingleEntry = this.LJIIL;
        return iHashCode8 + (eCPromotionSingleEntry != null ? eCPromotionSingleEntry.hashCode() : 0);
    }

    public final String toString() {
        return "IronListHeaderData(anchorTags=" + this.LIZ + ", blockTags=" + this.LIZIZ + ", authorReputation=" + this.LIZJ + ", storeEntranceInfo=" + this.LIZLLL + ", authorShopInfo=" + this.LJ + ", entries=" + this.LJFF + ", extraParams=" + this.LJI + ", isCouponList=" + this.LJII + ", promotionCount=" + this.LJIIIIZZ + ", isFlashRoom=" + this.LJIIIZ + ", layoutControl=" + this.LJIIJ + ", searchEntry=" + this.LJIIJJI + ", singleEntry=" + this.LJIIL + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0OJ7(Map<String, ? extends List<ECRitTag>> map, Map<String, C0OJP> map2, C0OIQ c0oiq, C0OJB c0ojb, C0OJ8 c0oj8, List<ECPromotionEntry> list, Map<String, String> extraParams, boolean z, int i, boolean z2, ECPromotionHeaderLayoutControl eCPromotionHeaderLayoutControl, ECPromotionEnhancedSearchEntry eCPromotionEnhancedSearchEntry, ECPromotionSingleEntry eCPromotionSingleEntry) {
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        this.LIZ = map;
        this.LIZIZ = map2;
        this.LIZJ = c0oiq;
        this.LIZLLL = c0ojb;
        this.LJ = c0oj8;
        this.LJFF = list;
        this.LJI = extraParams;
        this.LJII = z;
        this.LJIIIIZZ = i;
        this.LJIIIZ = z2;
        this.LJIIJ = eCPromotionHeaderLayoutControl;
        this.LJIIJJI = eCPromotionEnhancedSearchEntry;
        this.LJIIL = eCPromotionSingleEntry;
    }
}
