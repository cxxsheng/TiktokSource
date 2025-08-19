package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b52, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963850b52 {

    @SerializedName("type")
    public final String LIZ;

    @SerializedName("enable")
    public final boolean LIZIZ;

    @SerializedName("time_limit")
    public final long LIZJ;

    @SerializedName("exclude_scenes")
    public final List<String> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C963850b52)) {
            return false;
        }
        C963850b52 c963850b52 = (C963850b52) obj;
        return Intrinsics.areEqual(this.LIZ, c963850b52.LIZ) && this.LIZIZ == c963850b52.LIZIZ && this.LIZJ == c963850b52.LIZJ && Intrinsics.areEqual(this.LIZLLL, c963850b52.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        int i = this.LIZIZ ? 1231 : 1237;
        long j = this.LIZJ;
        int i2 = (((iHashCode + i) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        List<String> list = this.LIZLLL;
        return i2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FreqConfig(type=");
        sb.append(this.LIZ);
        sb.append(", enable=");
        sb.append(this.LIZIZ);
        sb.append(", timeLimit=");
        sb.append(this.LIZJ);
        sb.append(", excludeScenes=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZLLL;
    }

    public final long LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public C963850b52() {
        this("", true, 0L, null);
    }

    public C963850b52(String str, boolean z, long j, List<String> list) {
        this.LIZ = str;
        this.LIZIZ = z;
        this.LIZJ = j;
        this.LIZLLL = list;
    }
}
