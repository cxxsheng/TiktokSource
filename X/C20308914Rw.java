package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Rw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20308914Rw {

    @SerializedName("priority_white_list")
    public final int[] LIZ;

    @SerializedName("show_interval")
    public final long LIZIZ;

    @SerializedName("enable_frequency")
    public final boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20308914Rw)) {
            return false;
        }
        C20308914Rw c20308914Rw = (C20308914Rw) obj;
        return Intrinsics.areEqual(this.LIZ, c20308914Rw.LIZ) && this.LIZIZ == c20308914Rw.LIZIZ && this.LIZJ == c20308914Rw.LIZJ;
    }

    public final int hashCode() {
        int[] iArr = this.LIZ;
        int iHashCode = iArr == null ? 0 : Arrays.hashCode(iArr);
        long j = this.LIZIZ;
        return (((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PopViewConfig(priorityWhiteList=");
        sb.append(Arrays.toString(this.LIZ));
        sb.append(", showInterval=");
        sb.append(this.LIZIZ);
        sb.append(", enableFrequency=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZJ;
    }

    public final int[] LIZIZ() {
        return this.LIZ;
    }

    public final long LIZJ() {
        return this.LIZIZ;
    }

    public C20308914Rw() {
        this(null, 86400000L, true);
    }

    public C20308914Rw(int[] iArr, long j, boolean z) {
        this.LIZ = iArr;
        this.LIZIZ = j;
        this.LIZJ = z;
    }
}
