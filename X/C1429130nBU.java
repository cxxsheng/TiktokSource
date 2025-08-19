package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nBU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1429130nBU {

    @SerializedName("cacheData")
    public final String LIZ;

    @SerializedName("statusCode")
    public final int LIZIZ;

    @SerializedName("costTime")
    public final long LIZJ;

    @SerializedName("failReason")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1429130nBU)) {
            return false;
        }
        C1429130nBU c1429130nBU = (C1429130nBU) obj;
        return Intrinsics.areEqual(this.LIZ, c1429130nBU.LIZ) && this.LIZIZ == c1429130nBU.LIZIZ && this.LIZJ == c1429130nBU.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1429130nBU.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31;
        long j = this.LIZJ;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        String str2 = this.LIZLLL;
        return i + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CacheResponse(cacheData=");
        sb.append(this.LIZ);
        sb.append(", statusCode=");
        sb.append(this.LIZIZ);
        sb.append(", costTime=");
        sb.append(this.LIZJ);
        sb.append(", failReason=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1429130nBU(String str, int i, long j, String str2) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = j;
        this.LIZLLL = str2;
    }
}
