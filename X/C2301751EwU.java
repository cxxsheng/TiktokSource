package X;

import com.bytedance.android.ec.model.promotion.ECUIPromotionLiveListConfig;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EwU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2301751EwU {
    public final boolean LIZ;
    public final List<String> LIZIZ;
    public final C0OM2 LIZJ;
    public final String LIZLLL;
    public final ECUIPromotionLiveListConfig LJ;
    public final C2346331GmC LJFF;

    public C2301751EwU() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2301751EwU)) {
            return false;
        }
        C2301751EwU c2301751EwU = (C2301751EwU) obj;
        return this.LIZ == c2301751EwU.LIZ && Intrinsics.areEqual(this.LIZIZ, c2301751EwU.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2301751EwU.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2301751EwU.LIZLLL) && Intrinsics.areEqual(this.LJ, c2301751EwU.LJ) && Intrinsics.areEqual(this.LJFF, c2301751EwU.LJFF);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        List<String> list = this.LIZIZ;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        C0OM2 c0om2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (c0om2 == null ? 0 : c0om2.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        ECUIPromotionLiveListConfig eCUIPromotionLiveListConfig = this.LJ;
        int iHashCode4 = (iHashCode3 + (eCUIPromotionLiveListConfig == null ? 0 : eCUIPromotionLiveListConfig.hashCode())) * 31;
        C2346331GmC c2346331GmC = this.LJFF;
        return iHashCode4 + (c2346331GmC != null ? c2346331GmC.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LivePromotionListItemExtraInfo(hasAuthorShopInfo=");
        sb.append(this.LIZ);
        sb.append(", promotionListHeaderLabelNames=");
        sb.append(this.LIZIZ);
        sb.append(", listLevelState=");
        sb.append(this.LIZJ);
        sb.append(", authorSellScore=");
        sb.append(this.LIZLLL);
        sb.append(", config=");
        sb.append(this.LJ);
        sb.append(", smartProductInfoLogData=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C2301751EwU(int i) {
        this(true, null, null, null, null, null);
    }

    public C2301751EwU(boolean z, List<String> list, C0OM2 c0om2, String str, ECUIPromotionLiveListConfig eCUIPromotionLiveListConfig, C2346331GmC c2346331GmC) {
        this.LIZ = z;
        this.LIZIZ = list;
        this.LIZJ = c0om2;
        this.LIZLLL = str;
        this.LJ = eCUIPromotionLiveListConfig;
        this.LJFF = c2346331GmC;
    }
}
