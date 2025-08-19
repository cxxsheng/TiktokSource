package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14He, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20281114He {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("hot_reload_enable")
    public final boolean LIZIZ;

    @SerializedName("saturation")
    public final float LIZJ;

    @SerializedName("end_time")
    public final long LIZLLL;

    @SerializedName("all_feed_consume_count")
    public final int LJ;

    @SerializedName("model_effect")
    public final String LJFF;

    @SerializedName("effect")
    public final String LJI;

    @SerializedName("tabs")
    public final Map<String, JsonObject> LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20281114He)) {
            return false;
        }
        C20281114He c20281114He = (C20281114He) obj;
        return this.LIZ == c20281114He.LIZ && this.LIZIZ == c20281114He.LIZIZ && Float.compare(this.LIZJ, c20281114He.LIZJ) == 0 && this.LIZLLL == c20281114He.LIZLLL && this.LJ == c20281114He.LJ && Intrinsics.areEqual(this.LJFF, c20281114He.LJFF) && Intrinsics.areEqual(this.LJI, c20281114He.LJI) && Intrinsics.areEqual(this.LJII, c20281114He.LJII);
    }

    public final int hashCode() {
        int iFloatToIntBits = (((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + Float.floatToIntBits(this.LIZJ)) * 31;
        long j = this.LIZLLL;
        int i = (((iFloatToIntBits + ((int) (j ^ (j >>> 32)))) * 31) + this.LJ) * 31;
        String str = this.LJFF;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJI;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, JsonObject> map = this.LJII;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GrayModeConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", hotReloadEnable=");
        sb.append(this.LIZIZ);
        sb.append(", saturation=");
        sb.append(this.LIZJ);
        sb.append(", endTimeMs=");
        sb.append(this.LIZLLL);
        sb.append(", consumeCount=");
        sb.append(this.LJ);
        sb.append(", modelEffect=");
        sb.append(this.LJFF);
        sb.append(", effect=");
        sb.append(this.LJI);
        sb.append(", tabs=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LJI;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final long LIZLLL() {
        return this.LIZLLL;
    }

    public final boolean LJ() {
        return this.LIZIZ;
    }

    public final String LJFF() {
        return this.LJFF;
    }

    public final float LJI() {
        return this.LIZJ;
    }

    public final Map<String, JsonObject> LJII() {
        return this.LJII;
    }

    public C20281114He() {
        this(false, false, 1.0f, 0L, 0, null, null, null);
    }

    public C20281114He(boolean z, boolean z2, float f, long j, int i, String str, String str2, Map<String, JsonObject> map) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = f;
        this.LIZLLL = j;
        this.LJ = i;
        this.LJFF = str;
        this.LJI = str2;
        this.LJII = map;
    }
}
