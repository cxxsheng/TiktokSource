package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YbQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C881570YbQ {

    @SerializedName("focus_area_ratio")
    public final float LIZ;

    @SerializedName("is_search_result_muted")
    public final int LIZIZ;

    @SerializedName("roll_in_area_percent_ratio")
    public final float LIZJ;

    @SerializedName("roll_out_area_percent_ratio")
    public final float LIZLLL;

    @SerializedName("roll_out_of_page_area_percent_ratio")
    public final float LJ;

    @SerializedName("filter_card_type")
    public List<String> LJFF;

    @SerializedName("single_column_card_active_ratio")
    public float LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C881570YbQ)) {
            return false;
        }
        C881570YbQ c881570YbQ = (C881570YbQ) obj;
        return Float.compare(this.LIZ, c881570YbQ.LIZ) == 0 && this.LIZIZ == c881570YbQ.LIZIZ && Float.compare(this.LIZJ, c881570YbQ.LIZJ) == 0 && Float.compare(this.LIZLLL, c881570YbQ.LIZLLL) == 0 && Float.compare(this.LJ, c881570YbQ.LJ) == 0 && Intrinsics.areEqual(this.LJFF, c881570YbQ.LJFF) && Float.compare(this.LJI, c881570YbQ.LJI) == 0;
    }

    public final int hashCode() {
        int iFloatToIntBits = ((((((((Float.floatToIntBits(this.LIZ) * 31) + this.LIZIZ) * 31) + Float.floatToIntBits(this.LIZJ)) * 31) + Float.floatToIntBits(this.LIZLLL)) * 31) + Float.floatToIntBits(this.LJ)) * 31;
        List<String> list = this.LJFF;
        return ((iFloatToIntBits + (list == null ? 0 : list.hashCode())) * 31) + Float.floatToIntBits(this.LJI);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WaterFallFilterConfigContent(focusAreaRatio=");
        sb.append(this.LIZ);
        sb.append(", isSearchResultMuted=");
        sb.append(this.LIZIZ);
        sb.append(", rollInAreaPercentRatio=");
        sb.append(this.LIZJ);
        sb.append(", rollOutAreaPercentRatio=");
        sb.append(this.LIZLLL);
        sb.append(", rollOutOfPageAreaPercentRatio=");
        sb.append(this.LJ);
        sb.append(", filterCardType=");
        sb.append(this.LJFF);
        sb.append(", singleColumnCardActiveRatio=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final float LIZ() {
        return this.LIZ;
    }

    public final float LIZIZ() {
        return this.LIZJ;
    }

    public final float LIZJ() {
        return this.LJ;
    }

    public final float LIZLLL() {
        return this.LJI;
    }

    public final int LJ() {
        return this.LIZIZ;
    }

    public C881570YbQ() {
        this(0.5f, 0, 0.5f, 0.5f, 0.2f, CollectionsKt__CollectionsKt.emptyList(), 0.5f);
    }

    public C881570YbQ(float f, int i, float f2, float f3, float f4, List<String> list, float f5) {
        this.LIZ = f;
        this.LIZIZ = i;
        this.LIZJ = f2;
        this.LIZLLL = f3;
        this.LJ = f4;
        this.LJFF = list;
        this.LJI = f5;
    }
}
