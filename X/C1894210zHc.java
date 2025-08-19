package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zHc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1894210zHc {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("level_A_free_size_GB")
    public final float LIZIZ;

    @SerializedName("level_B_app_size_GB")
    public final float LIZJ;

    @SerializedName("disk_space_calculate_interval_seconds")
    public final long LIZLLL;

    @SerializedName("opt_level_B")
    public final C1894200zHb LJ;

    @SerializedName("opt_level_A")
    public final C1894200zHb LJFF;

    @SerializedName("common")
    public final C1894200zHb LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1894210zHc)) {
            return false;
        }
        C1894210zHc c1894210zHc = (C1894210zHc) obj;
        return this.LIZ == c1894210zHc.LIZ && Float.compare(this.LIZIZ, c1894210zHc.LIZIZ) == 0 && Float.compare(this.LIZJ, c1894210zHc.LIZJ) == 0 && this.LIZLLL == c1894210zHc.LIZLLL && Intrinsics.areEqual(this.LJ, c1894210zHc.LJ) && Intrinsics.areEqual(this.LJFF, c1894210zHc.LJFF) && Intrinsics.areEqual(this.LJI, c1894210zHc.LJI);
    }

    public final int hashCode() {
        int iFloatToIntBits = (((((this.LIZ ? 1231 : 1237) * 31) + Float.floatToIntBits(this.LIZIZ)) * 31) + Float.floatToIntBits(this.LIZJ)) * 31;
        long j = this.LIZLLL;
        int i = (iFloatToIntBits + ((int) (j ^ (j >>> 32)))) * 31;
        C1894200zHb c1894200zHb = this.LJ;
        int iHashCode = (i + (c1894200zHb == null ? 0 : c1894200zHb.hashCode())) * 31;
        C1894200zHb c1894200zHb2 = this.LJFF;
        int iHashCode2 = (iHashCode + (c1894200zHb2 == null ? 0 : c1894200zHb2.hashCode())) * 31;
        C1894200zHb c1894200zHb3 = this.LJI;
        return iHashCode2 + (c1894200zHb3 != null ? c1894200zHb3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(enable=");
        sb.append(this.LIZ);
        sb.append(", levelAFreeSizeGB=");
        sb.append(this.LIZIZ);
        sb.append(", levelBAppSizeGB=");
        sb.append(this.LIZJ);
        sb.append(", diskSpaceCalculateIntervalSeconds=");
        sb.append(this.LIZLLL);
        sb.append(", optLevelB=");
        sb.append(this.LJ);
        sb.append(", optLevelA=");
        sb.append(this.LJFF);
        sb.append(", common=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1894200zHb LIZ() {
        return this.LJI;
    }

    public final long LIZIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final float LIZLLL() {
        return this.LIZIZ;
    }

    public final float LJ() {
        return this.LIZJ;
    }

    public final C1894200zHb LJFF() {
        return this.LJFF;
    }

    public final C1894200zHb LJI() {
        return this.LJ;
    }

    public C1894210zHc() {
        this(false, 5.0f, 5.2f, 21600L, null, null, null);
    }

    public C1894210zHc(boolean z, float f, float f2, long j, C1894200zHb c1894200zHb, C1894200zHb c1894200zHb2, C1894200zHb c1894200zHb3) {
        this.LIZ = z;
        this.LIZIZ = f;
        this.LIZJ = f2;
        this.LIZLLL = j;
        this.LJ = c1894200zHb;
        this.LJFF = c1894200zHb2;
        this.LJI = c1894200zHb3;
    }
}
