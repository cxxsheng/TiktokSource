package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14HX, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14HX {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("pad_enable")
    public final boolean LIZIZ;

    @SerializedName("hot_reload_enable")
    public final boolean LIZJ;

    @SerializedName("end_time")
    public final long LIZLLL;

    @SerializedName("effect")
    public final String LJ;

    @SerializedName("model_effect")
    public final String LJFF;

    @SerializedName("tabs")
    public final Map<String, JsonObject> LJI;

    @SerializedName("pad_left_image_left_padding")
    public final int LJII;

    @SerializedName("pad_right_image_right_padding")
    public final int LJIIIIZZ;

    @SerializedName("resources")
    public final C14HY LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14HX)) {
            return false;
        }
        C14HX c14hx = (C14HX) obj;
        return this.LIZ == c14hx.LIZ && this.LIZIZ == c14hx.LIZIZ && this.LIZJ == c14hx.LIZJ && this.LIZLLL == c14hx.LIZLLL && Intrinsics.areEqual(this.LJ, c14hx.LJ) && Intrinsics.areEqual(this.LJFF, c14hx.LJFF) && Intrinsics.areEqual(this.LJI, c14hx.LJI) && this.LJII == c14hx.LJII && this.LJIIIIZZ == c14hx.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c14hx.LJIIIZ);
    }

    public final int hashCode() {
        int i = (((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        long j = this.LIZLLL;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        String str = this.LJ;
        int iHashCode = (i2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJFF;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, JsonObject> map = this.LJI;
        int iHashCode3 = (((((iHashCode2 + (map == null ? 0 : map.hashCode())) * 31) + this.LJII) * 31) + this.LJIIIIZZ) * 31;
        C14HY c14hy = this.LJIIIZ;
        return iHashCode3 + (c14hy != null ? c14hy.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SkinModeConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", padEnable=");
        sb.append(this.LIZIZ);
        sb.append(", hotReloadEnable=");
        sb.append(this.LIZJ);
        sb.append(", endTimeMs=");
        sb.append(this.LIZLLL);
        sb.append(", effect=");
        sb.append(this.LJ);
        sb.append(", modelEffect=");
        sb.append(this.LJFF);
        sb.append(", tabs=");
        sb.append(this.LJI);
        sb.append(", leftImageLeftPadding=");
        sb.append(this.LJII);
        sb.append(", rightImageLeftPadding=");
        sb.append(this.LJIIIIZZ);
        sb.append(", resources=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJ;
    }

    public final boolean LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LJII;
    }

    public final String LIZLLL() {
        return this.LJFF;
    }

    public final C14HY LJ() {
        return this.LJIIIZ;
    }

    public final int LJFF() {
        return this.LJIIIIZZ;
    }

    public final Map<String, JsonObject> LJI() {
        return this.LJI;
    }

    public C14HX() {
        this(false, false, false, 0L, null, null, null, 0, 0, null);
    }

    public final boolean LJII(long j) {
        long jLIZLLL;
        if (!this.LIZ) {
            C2207811BMi.LIZIZ.LIZLLL("BottomSkin", "[TabBarSkinConfig]not enable");
            return false;
        }
        if (C2399271IpO.LIZIZ.isPad() && !this.LIZIZ) {
            C2207811BMi.LIZIZ.LIZLLL("BottomSkin", "[TabBarSkinConfig]pad not enable");
            return false;
        }
        Long lValueOf = Long.valueOf(j);
        if (lValueOf != null) {
            jLIZLLL = lValueOf.longValue();
        } else {
            jLIZLLL = C1312880k9z.LIZIZ.LIZLLL();
        }
        if (jLIZLLL < this.LIZLLL) {
            C14HY c14hy = this.LJIIIZ;
            if (c14hy != null && c14hy.LJII()) {
                return true;
            }
            C2207811BMi c2207811BMi = C2207811BMi.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[TabBarSkinConfig]resources invalid: ");
            sb.append(this.LJIIIZ);
            c2207811BMi.LIZLLL("BottomSkin", StringBuilderCache.release(sb));
            return false;
        }
        C2207811BMi c2207811BMi2 = C2207811BMi.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[TabBarSkinConfig]time not match, endTime:");
        sb2.append(this.LIZLLL);
        c2207811BMi2.LIZLLL("BottomSkin", StringBuilderCache.release(sb2));
        return false;
    }

    public C14HX(boolean z, boolean z2, boolean z3, long j, String str, String str2, Map<String, JsonObject> map, int i, int i2, C14HY c14hy) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = j;
        this.LJ = str;
        this.LJFF = str2;
        this.LJI = map;
        this.LJII = i;
        this.LJIIIIZZ = i2;
        this.LJIIIZ = c14hy;
    }
}
