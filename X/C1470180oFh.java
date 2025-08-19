package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oFh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1470180oFh {

    @SerializedName("snow_icon_spread_flowers_url")
    public final String LIZ;

    @SerializedName("small_card_show_url")
    public final String LIZIZ;

    @SerializedName("small_card_hide_url")
    public final String LIZJ;

    @SerializedName("live_miniapp_snow_icon_animation")
    public final int LIZLLL;

    @SerializedName("snow_icon_animation_android_low_device")
    public final float LJ;

    @SerializedName("snow_icon_animation_time_interval")
    public final int LJFF;

    @SerializedName("snow_icon_animation_disable_small_card")
    public final int LJI;

    @SerializedName("small_card_show_url_v2")
    public final String LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1470180oFh)) {
            return false;
        }
        C1470180oFh c1470180oFh = (C1470180oFh) obj;
        return Intrinsics.areEqual(this.LIZ, c1470180oFh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1470180oFh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1470180oFh.LIZJ) && this.LIZLLL == c1470180oFh.LIZLLL && Float.compare(this.LJ, c1470180oFh.LJ) == 0 && this.LJFF == c1470180oFh.LJFF && this.LJI == c1470180oFh.LJI && Intrinsics.areEqual(this.LJII, c1470180oFh.LJII);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (((((((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.LIZLLL) * 31) + Float.floatToIntBits(this.LJ)) * 31) + this.LJFF) * 31) + this.LJI) * 31;
        String str4 = this.LJII;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenPlatformMicroAppSnowIconAnimConfig(snowIconSpreadFlowersUrl=");
        sb.append(this.LIZ);
        sb.append(", smallCardShowUrl=");
        sb.append(this.LIZIZ);
        sb.append(", smallCardHideUrl=");
        sb.append(this.LIZJ);
        sb.append(", snowIconAnimType=");
        sb.append(this.LIZLLL);
        sb.append(", snowIconAnimLowDevice=");
        sb.append(this.LJ);
        sb.append(", snowIconPeriodicSpreadFlowersAnimInterval=");
        sb.append(this.LJFF);
        sb.append(", snowIconDisableSmallCard=");
        sb.append(this.LJI);
        sb.append(", smallCardShowUrlV2=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LJII;
    }

    public final float LIZLLL() {
        return this.LJ;
    }

    public final int LJ() {
        return this.LIZLLL;
    }

    public final int LJFF() {
        return this.LJI;
    }

    public final int LJI() {
        return this.LJFF;
    }

    public final String LJII() {
        return this.LIZ;
    }

    public C1470180oFh() {
        this(null, null, null, 0, 0.0f, 10000, 0, null);
    }

    public C1470180oFh(String str, String str2, String str3, int i, float f, int i2, int i3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = i;
        this.LJ = f;
        this.LJFF = i2;
        this.LJI = i3;
        this.LJII = str4;
    }
}
