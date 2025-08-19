package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.poi.model.PoiPhoto;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1645, reason: invalid class name */
/* loaded from: classes38.dex */
public final class AnonymousClass1645 {

    @SerializedName("item_type")
    public final Integer LIZ;

    @SerializedName("lynx_url")
    public final String LIZIZ;

    @SerializedName("photos")
    public final List<PoiPhoto> LIZJ;

    @SerializedName("sub_tab_page_symbol")
    public final String LIZLLL;

    @SerializedName("anchor_tab_id")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnonymousClass1645)) {
            return false;
        }
        AnonymousClass1645 anonymousClass1645 = (AnonymousClass1645) obj;
        return Intrinsics.areEqual(this.LIZ, anonymousClass1645.LIZ) && Intrinsics.areEqual(this.LIZIZ, anonymousClass1645.LIZIZ) && Intrinsics.areEqual(this.LIZJ, anonymousClass1645.LIZJ) && Intrinsics.areEqual(this.LIZLLL, anonymousClass1645.LIZLLL) && Intrinsics.areEqual(this.LJ, anonymousClass1645.LJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<PoiPhoto> list = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ContentItem(itemType=");
        sb.append(this.LIZ);
        sb.append(", lynxUrl=");
        sb.append(this.LIZIZ);
        sb.append(", photos=");
        sb.append(this.LIZJ);
        sb.append(", subTabPageSymbol=");
        sb.append(this.LIZLLL);
        sb.append(", anchorTabId=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final List<PoiPhoto> LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LIZLLL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AnonymousClass1645(Integer num, String str, List<? extends PoiPhoto> list, String str2, String str3) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = list;
        this.LIZLLL = str2;
        this.LJ = str3;
    }
}
