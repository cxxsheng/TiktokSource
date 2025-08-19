package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CWs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319270CWs {

    @SerializedName("start_time_offset")
    public final long LIZ;

    @SerializedName("end_time_offset")
    public final long LIZIZ;

    @SerializedName("text")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C319270CWs)) {
            return false;
        }
        C319270CWs c319270CWs = (C319270CWs) obj;
        return this.LIZ == c319270CWs.LIZ && this.LIZIZ == c319270CWs.LIZIZ && Intrinsics.areEqual(this.LIZJ, c319270CWs.LIZJ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.LIZIZ;
        int i2 = (i + ((int) ((j2 >>> 32) ^ j2))) * 31;
        String str = this.LIZJ;
        return i2 + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DayTimeTipTextConfigBean(startTimeOffset=");
        sb.append(this.LIZ);
        sb.append(", endTimeOffset=");
        sb.append(this.LIZIZ);
        sb.append(", text=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final long LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public C319270CWs() {
        this(0L, 0L, "");
    }

    public C319270CWs(long j, long j2, String str) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = str;
    }
}
