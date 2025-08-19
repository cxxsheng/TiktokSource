package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01dc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C420901dc {

    @SerializedName("logid")
    public final String LIZ;

    @SerializedName("now")
    public final long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C420901dc)) {
            return false;
        }
        C420901dc c420901dc = (C420901dc) obj;
        return Intrinsics.areEqual(this.LIZ, c420901dc.LIZ) && this.LIZIZ == c420901dc.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZIZ;
        return (iHashCode * 31) + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Extra(logId=");
        sb.append(this.LIZ);
        sb.append(", currentTimestamp=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C420901dc(String str, long j) {
        this.LIZ = str;
        this.LIZIZ = j;
    }
}
