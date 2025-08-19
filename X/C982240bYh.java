package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bYh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C982240bYh {

    @SerializedName("feed_style")
    public final Integer LIZ;

    @SerializedName("dual_has_search")
    public final Boolean LIZIZ;

    @SerializedName("enable_switch_feed_style")
    public final Boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C982240bYh)) {
            return false;
        }
        C982240bYh c982240bYh = (C982240bYh) obj;
        return Intrinsics.areEqual(this.LIZ, c982240bYh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c982240bYh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c982240bYh.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LIZJ;
        return iHashCode2 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyFeedStyleConfig(feedStyle=");
        sb.append(this.LIZ);
        sb.append(", dualHasSearch=");
        sb.append(this.LIZIZ);
        sb.append(", enableSwitchFeedStyle=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C982240bYh() {
        this(null, null, null);
    }

    public C982240bYh(Integer num, Boolean bool, Boolean bool2) {
        this.LIZ = num;
        this.LIZIZ = bool;
        this.LIZJ = bool2;
    }
}
