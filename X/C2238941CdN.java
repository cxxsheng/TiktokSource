package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.performance.PerformanceMonitor;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CdN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2238941CdN {
    public final long LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final PerformanceMonitor LJ;
    public final Map<String, String> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2238941CdN)) {
            return false;
        }
        C2238941CdN c2238941CdN = (C2238941CdN) obj;
        return this.LIZ == c2238941CdN.LIZ && Intrinsics.areEqual(this.LIZIZ, c2238941CdN.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2238941CdN.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2238941CdN.LIZLLL) && Intrinsics.areEqual(this.LJ, c2238941CdN.LJ) && Intrinsics.areEqual(this.LJFF, c2238941CdN.LJFF);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int iHashCode = ((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31;
        PerformanceMonitor performanceMonitor = this.LJ;
        int iHashCode3 = (iHashCode2 + (performanceMonitor == null ? 0 : performanceMonitor.hashCode())) * 31;
        Map<String, String> map = this.LJFF;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TraceMessage(timestamp=");
        sb.append(this.LIZ);
        sb.append(", eventName=");
        sb.append(this.LIZIZ);
        sb.append(", subEventName=");
        sb.append(this.LIZJ);
        sb.append(", eventStepName=");
        sb.append(this.LIZLLL);
        sb.append(", monitor=");
        sb.append(this.LJ);
        sb.append(", extraInfo=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2238941CdN(long j, String eventName, String str, String eventStepName, PerformanceMonitor performanceMonitor, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventStepName, "eventStepName");
        this.LIZ = j;
        this.LIZIZ = eventName;
        this.LIZJ = str;
        this.LIZLLL = eventStepName;
        this.LJ = performanceMonitor;
        this.LJFF = map;
    }
}
