package X;

import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.monitor.NodePriority;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xF3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1815740xF3 {
    public final CopyOnWriteArrayList<C1817710xIE> LIZ = new CopyOnWriteArrayList<>();
    public final CopyOnWriteArrayList<C1817710xIE> LIZIZ = new CopyOnWriteArrayList<>();
    public final CopyOnWriteArrayList<C1817710xIE> LIZJ = new CopyOnWriteArrayList<>();
    public String LIZLLL = "";
    public String LJ = "";

    public final C1817570xI0 LIZIZ() {
        C1817570xI0 c1817570xI0 = new C1817570xI0();
        c1817570xI0.LIZ.addAll(this.LIZ);
        c1817570xI0.LIZIZ.addAll(this.LIZ);
        c1817570xI0.LIZIZ.addAll(this.LIZIZ);
        c1817570xI0.LIZJ.addAll(this.LIZJ);
        String str = this.LIZLLL;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c1817570xI0.LIZLLL = str;
        String str2 = this.LJ;
        Intrinsics.checkNotNullParameter(str2, "<set-?>");
        c1817570xI0.LJ = str2;
        c1817570xI0.LJFF = new C1817540xHx();
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c1817570xI0);
        sb.append(", buildService()");
        xrRtcLogger.LJI("XrMonitorService", StringBuilderCache.release(sb));
        return c1817570xI0;
    }

    public final void LIZ(C1817710xIE node, NodePriority nodeType) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(nodeType, "nodeType");
        int i = C1815750xF4.LIZ[nodeType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    if (!this.LIZJ.contains(node)) {
                        this.LIZJ.add(node);
                        return;
                    }
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            if (this.LIZIZ.contains(node)) {
                return;
            }
            this.LIZIZ.add(node);
            return;
        }
        if (this.LIZ.contains(node)) {
            return;
        }
        this.LIZ.add(node);
    }
}
