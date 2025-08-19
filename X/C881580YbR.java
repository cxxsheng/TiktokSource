package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YbR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C881580YbR {

    @SerializedName("top_trigger_line_percent")
    public final float LIZ;

    @SerializedName("bottom_trigger_line_percent")
    public final float LIZIZ;

    @SerializedName("is_search_result_muted")
    public final int LIZJ;

    @SerializedName("filter_card_type")
    public List<String> LIZLLL;

    @SerializedName("roll_out_of_page_area_percent_ratio")
    public float LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C881580YbR)) {
            return false;
        }
        C881580YbR c881580YbR = (C881580YbR) obj;
        return Float.compare(this.LIZ, c881580YbR.LIZ) == 0 && Float.compare(this.LIZIZ, c881580YbR.LIZIZ) == 0 && this.LIZJ == c881580YbR.LIZJ && Intrinsics.areEqual(this.LIZLLL, c881580YbR.LIZLLL) && Float.compare(this.LJ, c881580YbR.LJ) == 0;
    }

    public final int hashCode() {
        int iFloatToIntBits = ((((Float.floatToIntBits(this.LIZ) * 31) + Float.floatToIntBits(this.LIZIZ)) * 31) + this.LIZJ) * 31;
        List<String> list = this.LIZLLL;
        return ((iFloatToIntBits + (list == null ? 0 : list.hashCode())) * 31) + Float.floatToIntBits(this.LJ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ThirdConfigContent(topTriggerLinePercent=");
        sb.append(this.LIZ);
        sb.append(", bottomTriggerLinePercent=");
        sb.append(this.LIZIZ);
        sb.append(", isSearchResultMuted=");
        sb.append(this.LIZJ);
        sb.append(", filterCardType=");
        sb.append(this.LIZLLL);
        sb.append(", rollOutOfPageAreaPercentRatio=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final float LIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZLLL;
    }

    public final float LIZJ() {
        return this.LJ;
    }

    public final float LIZLLL() {
        return this.LIZ;
    }

    public final int LJ() {
        return this.LIZJ;
    }

    public C881580YbR() {
        this(0.15f, 0.45f, 0, CollectionsKt__CollectionsKt.emptyList(), 0.2f);
    }

    public C881580YbR(float f, float f2, int i, List<String> list, float f3) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = i;
        this.LIZLLL = list;
        this.LJ = f3;
    }
}
