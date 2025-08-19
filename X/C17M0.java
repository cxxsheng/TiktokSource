package X;

import com.bytedance.android.live.core.monitor.LiveTracingMonitorKt;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17M0, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17M0 {
    public final String LIZ;
    public final LiveTracingMonitorKt.EventModule LIZIZ;
    public final Map<String, Object> LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final long LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17M0)) {
            return false;
        }
        C17M0 c17m0 = (C17M0) obj;
        return Intrinsics.areEqual(this.LIZ, c17m0.LIZ) && this.LIZIZ == c17m0.LIZIZ && Intrinsics.areEqual(this.LIZJ, c17m0.LIZJ) && this.LIZLLL == c17m0.LIZLLL && Intrinsics.areEqual(this.LJ, c17m0.LJ) && Intrinsics.areEqual(this.LJFF, c17m0.LJFF) && this.LJI == c17m0.LJI;
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL) * 31;
        String str = this.LJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJFF;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        long j = this.LJI;
        return iHashCode3 + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LinkMonitorMeta(event=");
        sb.append(this.LIZ);
        sb.append(", module=");
        sb.append(this.LIZIZ);
        sb.append(", index=");
        sb.append(this.LIZJ);
        sb.append(", statusCode=");
        sb.append(this.LIZLLL);
        sb.append(", statusMsg=");
        sb.append(this.LJ);
        sb.append(", logId=");
        sb.append(this.LJFF);
        sb.append(", channelId=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C17M0(String event, LiveTracingMonitorKt.EventModule module, Map<String, Object> index, int i, String str, String str2, long j) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(index, "index");
        this.LIZ = event;
        this.LIZIZ = module;
        this.LIZJ = index;
        this.LIZLLL = i;
        this.LJ = str;
        this.LJFF = str2;
        this.LJI = j;
    }
}
