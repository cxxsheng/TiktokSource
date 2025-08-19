package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.commodity.helper.SearchCommodityAutoPlayConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YbS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C881590YbS {

    @SerializedName("auto_play_config_type")
    public final int LIZ;

    @SerializedName("first_config_content")
    public final SearchCommodityAutoPlayConfig LIZIZ;

    @SerializedName("second_config_content")
    public final C01HH LIZJ;

    @SerializedName("third_config_content")
    public final C881580YbR LIZLLL;

    @SerializedName("waterfall_filter_config_content")
    public final C881570YbQ LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C881590YbS)) {
            return false;
        }
        C881590YbS c881590YbS = (C881590YbS) obj;
        return this.LIZ == c881590YbS.LIZ && Intrinsics.areEqual(this.LIZIZ, c881590YbS.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c881590YbS.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c881590YbS.LIZLLL) && Intrinsics.areEqual(this.LJ, c881590YbS.LJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        SearchCommodityAutoPlayConfig searchCommodityAutoPlayConfig = this.LIZIZ;
        int iHashCode = (i + (searchCommodityAutoPlayConfig == null ? 0 : searchCommodityAutoPlayConfig.hashCode())) * 31;
        C01HH c01hh = this.LIZJ;
        int iHashCode2 = (iHashCode + (c01hh == null ? 0 : c01hh.hashCode())) * 31;
        C881580YbR c881580YbR = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (c881580YbR == null ? 0 : c881580YbR.hashCode())) * 31;
        C881570YbQ c881570YbQ = this.LJ;
        return iHashCode3 + (c881570YbQ != null ? c881570YbQ.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchMixMultiColumnAutoPlayConfig(autoPlayConfigType=");
        sb.append(this.LIZ);
        sb.append(", firstConfigContent=");
        sb.append(this.LIZIZ);
        sb.append(", secondConfigContent=");
        sb.append(this.LIZJ);
        sb.append(", thirdConfigContent=");
        sb.append(this.LIZLLL);
        sb.append(", waterFallFilterConfigContent=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final SearchCommodityAutoPlayConfig LIZIZ() {
        return this.LIZIZ;
    }

    public final C881580YbR LIZJ() {
        return this.LIZLLL;
    }

    public final C881570YbQ LIZLLL() {
        return this.LJ;
    }

    public C881590YbS() {
        this(0, null, null, null, null);
    }

    public C881590YbS(int i, SearchCommodityAutoPlayConfig searchCommodityAutoPlayConfig, C01HH c01hh, C881580YbR c881580YbR, C881570YbQ c881570YbQ) {
        this.LIZ = i;
        this.LIZIZ = searchCommodityAutoPlayConfig;
        this.LIZJ = c01hh;
        this.LIZLLL = c881580YbR;
        this.LJ = c881570YbQ;
    }
}
