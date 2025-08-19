package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ekG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1104730ekG {

    @SerializedName("url")
    public final String LIZ;

    @SerializedName("frequency")
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1104730ekG)) {
            return false;
        }
        C1104730ekG c1104730ekG = (C1104730ekG) obj;
        return Intrinsics.areEqual(this.LIZ, c1104730ekG.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1104730ekG.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserAccountTransferConfig(url=");
        sb.append(this.LIZ);
        sb.append(", frequency=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C1104730ekG() {
        this("sslocal://webcast_lynxview?trans_status_bar=1&disable_url_handle=1&enable_latch=1&web_bg_color=%23FFFFFF&hide_nav_bar=1&type=popup&height_percent=73&width_percent=100&gravity=bottom&mask_alpha=0.3&pull_down_close=1&add_safe_area_height=0&pull_down_indicator_not_show=1&top_level=1&business_type=gamecp_group&url=https%3A%2F%2Flf-webcast-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fwebcast%2Fmono%2Flynx%2Fgame_priority_normal_lynx_douyin%2Fpages%2Fmigration_asset_notification%2Ftemplate.js", 3);
    }

    public C1104730ekG(String str, Integer num) {
        this.LIZ = str;
        this.LIZIZ = num;
    }
}
