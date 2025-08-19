package X;

import com.bytedance.android.ec.adapter.api.messagev2.model.TraceTimeMetricV2;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GMs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2335311GMs {
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final TraceTimeMetricV2 LIZLLL;
    public final String LJ;
    public final boolean LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2335311GMs)) {
            return false;
        }
        C2335311GMs c2335311GMs = (C2335311GMs) obj;
        return Intrinsics.areEqual(this.LIZ, c2335311GMs.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2335311GMs.LIZIZ) && this.LIZJ == c2335311GMs.LIZJ && Intrinsics.areEqual(this.LIZLLL, c2335311GMs.LIZLLL) && Intrinsics.areEqual(this.LJ, c2335311GMs.LJ) && this.LJFF == c2335311GMs.LJFF;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = str2 == null ? 0 : str2.hashCode();
        long j = this.LIZJ;
        int i = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        TraceTimeMetricV2 traceTimeMetricV2 = this.LIZLLL;
        int iHashCode3 = (i + (traceTimeMetricV2 == null ? 0 : traceTimeMetricV2.hashCode())) * 31;
        String str3 = this.LJ;
        return ((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.LJFF ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseLiveMessageCommon(messageId=");
        sb.append(this.LIZ);
        sb.append(", contentType=");
        sb.append(this.LIZIZ);
        sb.append(", logicClock=");
        sb.append(this.LIZJ);
        sb.append(", traceTimeMetric=");
        sb.append(this.LIZLLL);
        sb.append(", targetRoomId=");
        sb.append(this.LJ);
        sb.append(", isFromVirtualChannel=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2335311GMs(String str, String str2, long j, TraceTimeMetricV2 traceTimeMetricV2, String str3, boolean z) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = j;
        this.LIZLLL = traceTimeMetricV2;
        this.LJ = str3;
        this.LJFF = z;
    }
}
