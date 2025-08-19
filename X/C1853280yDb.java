package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yDb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1853280yDb {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("sample_rate")
    public final Map<String, Float> LIZIZ;

    @SerializedName("enter_delay")
    public final long LIZJ;

    @SerializedName("heartbeat_interval")
    public final long LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1853280yDb)) {
            return false;
        }
        C1853280yDb c1853280yDb = (C1853280yDb) obj;
        return this.LIZ == c1853280yDb.LIZ && Intrinsics.areEqual(this.LIZIZ, c1853280yDb.LIZIZ) && this.LIZJ == c1853280yDb.LIZJ && this.LIZLLL == c1853280yDb.LIZLLL;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Map<String, Float> map = this.LIZIZ;
        int iHashCode = map == null ? 0 : map.hashCode();
        long j = this.LIZJ;
        int i2 = (((i + iHashCode) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZLLL;
        return i2 + ((int) (j2 ^ (j2 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(enable=");
        sb.append(this.LIZ);
        sb.append(", sampleRateMap=");
        sb.append(this.LIZIZ);
        sb.append(", enterDelay=");
        sb.append(this.LIZJ);
        sb.append(", heartbeatInterval=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final long LIZIZ() {
        return this.LIZJ;
    }

    public final long LIZJ() {
        return this.LIZLLL;
    }

    public final Map<String, Float> LIZLLL() {
        return this.LIZIZ;
    }

    public C1853280yDb() {
        this(0, null, 2000L, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
    }

    public C1853280yDb(int i, Map<String, Float> map, long j, long j2) {
        this.LIZ = i;
        this.LIZIZ = map;
        this.LIZJ = j;
        this.LIZLLL = j2;
    }
}
