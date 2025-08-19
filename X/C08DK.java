package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08DK, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08DK {

    @SerializedName("allow_after_click_recommend_feed_type")
    public final List<Integer> LIZ;

    @SerializedName("lynx_card_reuse_height_cache")
    public final Boolean LIZIZ;

    @SerializedName("groupon_refresh_threshold_for_feed_topping")
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C08DK)) {
            return false;
        }
        C08DK c08dk = (C08DK) obj;
        return Intrinsics.areEqual(this.LIZ, c08dk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c08dk.LIZIZ) && this.LIZJ == c08dk.LIZJ;
    }

    public final int hashCode() {
        List<Integer> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        return ((iHashCode + (bool != null ? bool.hashCode() : 0)) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GrouponC2FeedsCommonSettingEntity(recommendAfterClickAllowType=");
        sb.append(this.LIZ);
        sb.append(", lynxCardReuseHeightCache=");
        sb.append(this.LIZIZ);
        sb.append(", thresholdForFeedTopping=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZIZ;
    }

    public final List<Integer> LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public C08DK() {
        this(null, null, 1);
    }

    public C08DK(List<Integer> list, Boolean bool, int i) {
        this.LIZ = list;
        this.LIZIZ = bool;
        this.LIZJ = i;
    }
}
