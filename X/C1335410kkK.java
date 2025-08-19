package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.trends.model.TrendCollectInfoStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kkK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1335410kkK {
    public final TrendCollectInfoStruct LIZ;
    public final boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1335410kkK)) {
            return false;
        }
        C1335410kkK c1335410kkK = (C1335410kkK) obj;
        return Intrinsics.areEqual(this.LIZ, c1335410kkK.LIZ) && this.LIZIZ == c1335410kkK.LIZIZ;
    }

    public final int hashCode() {
        TrendCollectInfoStruct trendCollectInfoStruct = this.LIZ;
        return ((trendCollectInfoStruct == null ? 0 : trendCollectInfoStruct.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TrendsCollectEvent(trendsInfo=");
        sb.append(this.LIZ);
        sb.append(", collect=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1335410kkK(TrendCollectInfoStruct trendCollectInfoStruct, boolean z) {
        this.LIZ = trendCollectInfoStruct;
        this.LIZIZ = z;
    }
}
