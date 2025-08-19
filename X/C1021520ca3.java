package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ca3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1021520ca3 {

    @SerializedName("cache_time")
    public final long LIZ;

    @SerializedName("tab_id")
    public final String LIZIZ;

    @SerializedName("request_id")
    public final String LIZJ;

    @SerializedName("cache_value")
    public final C1021350cZm LIZLLL;

    @SerializedName("source")
    public final String LJ;

    @SerializedName("biz_source")
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1021520ca3)) {
            return false;
        }
        C1021520ca3 c1021520ca3 = (C1021520ca3) obj;
        return this.LIZ == c1021520ca3.LIZ && Intrinsics.areEqual(this.LIZIZ, c1021520ca3.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1021520ca3.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1021520ca3.LIZLLL) && Intrinsics.areEqual(this.LJ, c1021520ca3.LJ) && Intrinsics.areEqual(this.LJFF, c1021520ca3.LJFF);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        C1021350cZm c1021350cZm = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (c1021350cZm == null ? 0 : c1021350cZm.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MsgReachCacheEntity(cacheTime=");
        sb.append(this.LIZ);
        sb.append(", tabId=");
        sb.append(this.LIZIZ);
        sb.append(", requestId=");
        sb.append(this.LIZJ);
        sb.append(", cacheObject=");
        sb.append(this.LIZLLL);
        sb.append(", source=");
        sb.append(this.LJ);
        sb.append(", bizSource=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJFF;
    }

    public final C1021350cZm LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    public final boolean LJ() {
        int iLIZIZ;
        long jLIZJ;
        C1021540ca5 c1021540ca5LIZ;
        C1021540ca5 c1021540ca5LIZ2;
        C1021350cZm c1021350cZm = this.LIZLLL;
        if (c1021350cZm != null && (c1021540ca5LIZ2 = c1021350cZm.LIZ()) != null) {
            iLIZIZ = c1021540ca5LIZ2.LIZIZ();
        } else {
            iLIZIZ = 0;
        }
        C1021350cZm c1021350cZm2 = this.LIZLLL;
        if (c1021350cZm2 != null && (c1021540ca5LIZ = c1021350cZm2.LIZ()) != null) {
            jLIZJ = c1021540ca5LIZ.LIZJ();
        } else {
            jLIZJ = 0;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        if ((iLIZIZ <= 0 || jCurrentTimeMillis <= this.LIZ + iLIZIZ) && (1 > jLIZJ || jLIZJ >= jCurrentTimeMillis)) {
            return false;
        }
        return true;
    }

    public C1021520ca3(long j, String str, String str2, C1021350cZm c1021350cZm, String str3, String str4) {
        this.LIZ = j;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = c1021350cZm;
        this.LJ = str3;
        this.LJFF = str4;
    }
}
