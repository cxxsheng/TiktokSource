package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0bAv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C967500bAv implements InterfaceC967510bAw {
    public final List<List<Long>> LIZ = new ArrayList();
    public final List<List<Long>> LIZIZ = new ArrayList();
    public long LIZJ = 0;
    public long LIZLLL = 0;
    public long LJ = 0;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CpuIdleTimeStatInfo{stateTimeLists=");
        sb.append(this.LIZ);
        sb.append(", stateDeltaTimeLists=");
        sb.append(this.LIZIZ);
        sb.append(", totalCpuIdleTime=");
        sb.append(this.LIZJ);
        sb.append(", deltaCpuIdleTime=");
        sb.append(this.LIZLLL);
        sb.append(", mergedDeltaCpuIdleTime=");
        sb.append(this.LJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final long LIZ() {
        if (this.LIZJ == 0 && !((ArrayList) this.LIZ).isEmpty()) {
            Iterator it = ((ArrayList) this.LIZ).iterator();
            while (it.hasNext()) {
                Iterator it2 = ((List) it.next()).iterator();
                while (it2.hasNext()) {
                    this.LIZJ += ((Long) it2.next()).longValue();
                }
            }
        }
        return this.LIZJ;
    }
}
