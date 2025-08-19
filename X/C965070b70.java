package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b70, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C965070b70 {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("scatter_config")
    public final Map<String, Long> LIZIZ;

    @SerializedName("enable_all_live_data")
    public final boolean LIZJ;

    @SerializedName("delay_mills")
    public final long LIZLLL;

    @SerializedName("use_vsync")
    public final boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C965070b70)) {
            return false;
        }
        C965070b70 c965070b70 = (C965070b70) obj;
        return this.LIZ == c965070b70.LIZ && Intrinsics.areEqual(this.LIZIZ, c965070b70.LIZIZ) && this.LIZJ == c965070b70.LIZJ && this.LIZLLL == c965070b70.LIZLLL && this.LJ == c965070b70.LJ;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Map<String, Long> map = this.LIZIZ;
        int iHashCode = (i + (map == null ? 0 : map.hashCode())) * 31;
        int i2 = this.LIZJ ? 1231 : 1237;
        long j = this.LIZLLL;
        return ((((iHashCode + i2) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(enable=");
        sb.append(this.LIZ);
        sb.append(", liveDataName=");
        sb.append(this.LIZIZ);
        sb.append(", enableAllLiveData=");
        sb.append(this.LIZJ);
        sb.append(", delayMills=");
        sb.append(this.LIZLLL);
        sb.append(", useVsync=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long LIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZJ;
    }

    public final Map<String, Long> LIZLLL() {
        return this.LIZIZ;
    }

    public final boolean LJ() {
        return this.LJ;
    }

    public C965070b70() {
        this(false, null, false, 0L, false);
    }

    public C965070b70(boolean z, Map<String, Long> map, boolean z2, long j, boolean z3) {
        this.LIZ = z;
        this.LIZIZ = map;
        this.LIZJ = z2;
        this.LIZLLL = j;
        this.LJ = z3;
    }
}
