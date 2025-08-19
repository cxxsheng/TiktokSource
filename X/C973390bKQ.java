package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.activityentrance.C2ActivityEntranceData;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.fence.NearbyC2SearchStyleConfig;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bKQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C973390bKQ {

    @SerializedName("current_city")
    public final NearbyCities.CityBean LIZ;

    @SerializedName("search_bar_config")
    public final NearbyC2SearchStyleConfig LIZIZ;

    @SerializedName("activity_entrance_list")
    public final List<C2ActivityEntranceData> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C973390bKQ)) {
            return false;
        }
        C973390bKQ c973390bKQ = (C973390bKQ) obj;
        return Intrinsics.areEqual(this.LIZ, c973390bKQ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c973390bKQ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c973390bKQ.LIZJ);
    }

    public final int hashCode() {
        NearbyCities.CityBean cityBean = this.LIZ;
        int iHashCode = (cityBean == null ? 0 : cityBean.hashCode()) * 31;
        NearbyC2SearchStyleConfig nearbyC2SearchStyleConfig = this.LIZIZ;
        int iHashCode2 = (iHashCode + (nearbyC2SearchStyleConfig == null ? 0 : nearbyC2SearchStyleConfig.hashCode())) * 31;
        List<C2ActivityEntranceData> list = this.LIZJ;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LifeHeaderCardNodeInfo(currentCity=");
        sb.append(this.LIZ);
        sb.append(", searchBarConfig=");
        sb.append(this.LIZIZ);
        sb.append(", activityEntranceList=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C2ActivityEntranceData> LIZ() {
        return this.LIZJ;
    }

    public final NearbyCities.CityBean LIZIZ() {
        return this.LIZ;
    }

    public final NearbyC2SearchStyleConfig LIZJ() {
        return this.LIZIZ;
    }

    public C973390bKQ() {
        this(null, null, null);
    }

    public C973390bKQ(NearbyCities.CityBean cityBean, NearbyC2SearchStyleConfig nearbyC2SearchStyleConfig, List<C2ActivityEntranceData> list) {
        this.LIZ = cityBean;
        this.LIZIZ = nearbyC2SearchStyleConfig;
        this.LIZJ = list;
    }
}
