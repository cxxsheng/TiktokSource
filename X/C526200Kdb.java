package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kdb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C526200Kdb {

    @SerializedName("status_code")
    public final int LIZ;

    @SerializedName("status_msg")
    public final String LIZIZ;

    @SerializedName("item_id")
    public final long LIZJ;

    @SerializedName("vid")
    public final String LIZLLL;

    @SerializedName("features")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C526200Kdb)) {
            return false;
        }
        C526200Kdb c526200Kdb = (C526200Kdb) obj;
        return this.LIZ == c526200Kdb.LIZ && Intrinsics.areEqual(this.LIZIZ, c526200Kdb.LIZIZ) && this.LIZJ == c526200Kdb.LIZJ && Intrinsics.areEqual(this.LIZLLL, c526200Kdb.LIZLLL) && Intrinsics.areEqual(this.LJ, c526200Kdb.LJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZJ;
        int i2 = (((i + iHashCode) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str2 = this.LIZLLL;
        int iHashCode2 = (i2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoFeaturesResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZIZ);
        sb.append(", itemId=");
        sb.append(this.LIZJ);
        sb.append(", vid=");
        sb.append(this.LIZLLL);
        sb.append(", features=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C526200Kdb() {
        this(-1, null, -1L, null, null);
    }

    public C526200Kdb(int i, String str, long j, String str2, String str3) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = j;
        this.LIZLLL = str2;
        this.LJ = str3;
    }
}
