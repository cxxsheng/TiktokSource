package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UUu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C777410UUu {

    @SerializedName("enable")
    public final Boolean LIZ;

    @SerializedName("exemption_count")
    public final Integer LIZIZ;

    @SerializedName("setting_scheme")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C777410UUu)) {
            return false;
        }
        C777410UUu c777410UUu = (C777410UUu) obj;
        return Intrinsics.areEqual(this.LIZ, c777410UUu.LIZ) && Intrinsics.areEqual(this.LIZIZ, c777410UUu.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c777410UUu.LIZJ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.LIZJ;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RoomCountMemberLimitConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", exemptionCount=");
        sb.append(this.LIZIZ);
        sb.append(", settingScheme=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public C777410UUu() {
        this(Boolean.FALSE, 300, "sslocal://webcast_lynxview?type=fullscreen&enable_latch=1&hide_nav_bar=true&url=https%3A%2F%2Flf-webcast-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fwebcast%2Fmono%2Flynx%2Fopenlive_community_lynx_douyin%2Fpages%2Faudience_limit_setting%2Ftemplate.js");
    }

    public C777410UUu(Boolean bool, Integer num, String str) {
        this.LIZ = bool;
        this.LIZIZ = num;
        this.LIZJ = str;
    }
}
