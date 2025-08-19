package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B0d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2202041B0d {

    @SerializedName("hide_sky_light")
    public final boolean LIZ;

    @SerializedName("playlet_skylight_capsule_text")
    public final String LIZIZ;

    @SerializedName("jump_origin_url")
    public final boolean LIZJ;

    @SerializedName("origin_url")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2202041B0d)) {
            return false;
        }
        C2202041B0d c2202041B0d = (C2202041B0d) obj;
        return this.LIZ == c2202041B0d.LIZ && Intrinsics.areEqual(this.LIZIZ, c2202041B0d.LIZIZ) && this.LIZJ == c2202041B0d.LIZJ && Intrinsics.areEqual(this.LIZLLL, c2202041B0d.LIZLLL);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        int iHashCode = (((i + (str == null ? 0 : str.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        String str2 = this.LIZLLL;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayletCenterJumpConfig(hideSkyLight=");
        sb.append(this.LIZ);
        sb.append(", playletSkylightCapsuleText=");
        sb.append(this.LIZIZ);
        sb.append(", jumpOriginUrl=");
        sb.append(this.LIZJ);
        sb.append(", originUrl=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C2202041B0d() {
        this(false, "查看更多短剧", false, "https://api.amemv.com/magic/eco/procode/62551f4398dc7903751d81d8/index.html?awe_falcon=sh&hide_nav_bar=1&page=1&should_full_screen=1&magic_page_no=1&magic_source=playlet_rankinglist_page");
    }

    public C2202041B0d(boolean z, String str, boolean z2, String str2) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = z2;
        this.LIZLLL = str2;
    }
}
