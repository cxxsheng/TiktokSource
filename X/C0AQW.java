package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AQW, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AQW {

    @SerializedName("tip_hint")
    public final String LIZ;

    @SerializedName("tip_duration")
    public final long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0AQW)) {
            return false;
        }
        C0AQW c0aqw = (C0AQW) obj;
        return Intrinsics.areEqual(this.LIZ, c0aqw.LIZ) && this.LIZIZ == c0aqw.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZIZ;
        return (iHashCode * 31) + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PigeonConfig(tipHint=");
        sb.append(this.LIZ);
        sb.append(", tipDuration=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C0AQW() {
        this("已接入客服咨询", 259200L);
    }

    public C0AQW(String str, long j) {
        this.LIZ = str;
        this.LIZIZ = j;
    }
}
