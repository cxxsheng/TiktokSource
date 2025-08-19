package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commerce.sdk.mall.coldstart.api.ColdStartRespBody;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NDh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C594500NDh {
    public final long LIZ;
    public long LIZIZ = 0;
    public ColdStartRespBody LIZJ = null;
    public String LIZLLL = null;
    public String LJ = null;
    public Integer LJFF = null;
    public Integer LJI = null;
    public Integer LJII = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C594500NDh)) {
            return false;
        }
        C594500NDh c594500NDh = (C594500NDh) obj;
        return this.LIZ == c594500NDh.LIZ && this.LIZIZ == c594500NDh.LIZIZ && Intrinsics.areEqual(this.LIZJ, c594500NDh.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c594500NDh.LIZLLL) && Intrinsics.areEqual(this.LJ, c594500NDh.LJ) && Intrinsics.areEqual(this.LJFF, c594500NDh.LJFF) && Intrinsics.areEqual(this.LJI, c594500NDh.LJI) && Intrinsics.areEqual(this.LJII, c594500NDh.LJII);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.LIZIZ;
        int i2 = (i + ((int) ((j2 >>> 32) ^ j2))) * 31;
        ColdStartRespBody coldStartRespBody = this.LIZJ;
        int iHashCode = (i2 + (coldStartRespBody == null ? 0 : coldStartRespBody.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LJFF;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJI;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LJII;
        return iHashCode5 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ColdStartCacheModel(requestTimestamp=");
        sb.append(this.LIZ);
        sb.append(", responseTimestamp=");
        sb.append(this.LIZIZ);
        sb.append(", responseBody=");
        sb.append(this.LIZJ);
        sb.append(", logId=");
        sb.append(this.LIZLLL);
        sb.append(", errorInfo=");
        sb.append(this.LJ);
        sb.append(", errorStatusCode=");
        sb.append(this.LJFF);
        sb.append(", cronetInternalErrorCode=");
        sb.append(this.LJI);
        sb.append(", status=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C594500NDh(long j) {
        this.LIZ = j;
    }
}
