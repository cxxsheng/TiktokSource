package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b6X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964780b6X {

    @SerializedName("close_moment_play_mob_optimize")
    public final Boolean LIZ;

    @SerializedName("moment_pull_extend_layout_delay_time")
    public final Long LIZIZ;

    @SerializedName("moment_tab_to_detail_browse_record_fail_fix")
    public final Boolean LIZJ;

    @SerializedName("moment_like_external_feed_mob_fix")
    public final Boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C964780b6X)) {
            return false;
        }
        C964780b6X c964780b6X = (C964780b6X) obj;
        return Intrinsics.areEqual(this.LIZ, c964780b6X.LIZ) && Intrinsics.areEqual(this.LIZIZ, c964780b6X.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c964780b6X.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c964780b6X.LIZLLL);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Long l = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Boolean bool2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.LIZLLL;
        return iHashCode3 + (bool3 != null ? bool3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MomentBugfixSwitchSettingsContent(closeMomentPlayMobOptimize=");
        sb.append(this.LIZ);
        sb.append(", momentPullExtendLayoutDelayTime=");
        sb.append(this.LIZIZ);
        sb.append(", momentTabToDetailBrowseRecordFailFix=");
        sb.append(this.LIZJ);
        sb.append(", momentLikeExternalFeedMobFix=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZ;
    }

    public final Boolean LIZIZ() {
        return this.LIZLLL;
    }

    public final Boolean LIZJ() {
        return this.LIZJ;
    }

    public C964780b6X() {
        this(Boolean.TRUE, 500L, Boolean.TRUE, Boolean.TRUE);
    }

    public C964780b6X(Boolean bool, Long l, Boolean bool2, Boolean bool3) {
        this.LIZ = bool;
        this.LIZIZ = l;
        this.LIZJ = bool2;
        this.LIZLLL = bool3;
    }
}
