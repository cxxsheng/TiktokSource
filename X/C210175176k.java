package X;

import com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.176k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210175176k {
    public final int LIZ;
    public final String LIZIZ;
    public final IRivalRankRecommendResponse LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public Map<String, String> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C210175176k)) {
            return false;
        }
        C210175176k c210175176k = (C210175176k) obj;
        return this.LIZ == c210175176k.LIZ && Intrinsics.areEqual(this.LIZIZ, c210175176k.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c210175176k.LIZJ) && this.LIZLLL == c210175176k.LIZLLL && this.LJ == c210175176k.LJ && Intrinsics.areEqual(this.LJFF, c210175176k.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        long j = this.LIZLLL;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJ;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        Map<String, String> map = this.LJFF;
        return i2 + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecommendCacheData(loadType=");
        sb.append(this.LIZ);
        sb.append(", activityId=");
        sb.append(this.LIZIZ);
        sb.append(", resp=");
        sb.append(this.LIZJ);
        sb.append(", startLoadingTs=");
        sb.append(this.LIZLLL);
        sb.append(", loadedTs=");
        sb.append(this.LJ);
        sb.append(", logMap=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C210175176k(int i, String str, IRivalRankRecommendResponse iRivalRankRecommendResponse, long j, long j2) {
        this(i, str, iRivalRankRecommendResponse, j, j2, null);
    }

    public C210175176k(int i, String activityId, IRivalRankRecommendResponse resp, long j, long j2, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(resp, "resp");
        this.LIZ = i;
        this.LIZIZ = activityId;
        this.LIZJ = resp;
        this.LIZLLL = j;
        this.LJ = j2;
        this.LJFF = map;
    }
}
