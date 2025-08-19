package X;

import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.monitor.NodePriority;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xHT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1817240xHT {
    public final CopyOnWriteArrayList<AbstractC1817700xID> LIZ = new CopyOnWriteArrayList<>();
    public final CopyOnWriteArrayList<AbstractC1817700xID> LIZIZ = new CopyOnWriteArrayList<>();
    public final CopyOnWriteArrayList<AbstractC1817700xID> LIZJ = new CopyOnWriteArrayList<>();
    public String LIZLLL = "";
    public String LJ = "";
    public InterfaceC1818330xJE LJFF;

    public final C1817670xIA LIZJ() {
        C1817670xIA c1817670xIA = new C1817670xIA(this.LJ, this.LIZLLL);
        C1817560xHz c1817560xHz = new C1817560xHz(this.LJ);
        c1817560xHz.LIZIZ.addAll(this.LIZ);
        c1817560xHz.LIZJ.addAll(this.LIZ);
        c1817560xHz.LIZJ.addAll(this.LIZIZ);
        c1817560xHz.LIZLLL.addAll(this.LIZJ);
        InterfaceC1818330xJE c1817540xHx = this.LJFF;
        if (c1817540xHx == null) {
            c1817540xHx = new C1817540xHx();
        }
        c1817560xHz.LJ = c1817540xHx;
        c1817670xIA.LJIIIIZZ = c1817560xHz;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bindNode, virtualKey = ");
        sb.append(c1817670xIA.LIZ);
        xrRtcLogger.LJI("XrNodesUploadAbility_xrmonitor", StringBuilderCache.release(sb));
        c1817560xHz.LJFF = c1817670xIA;
        Iterator<AbstractC1817700xID> it = c1817560xHz.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJ(c1817560xHz, true);
        }
        Iterator<AbstractC1817700xID> it2 = c1817560xHz.LIZJ.iterator();
        while (it2.hasNext()) {
            it2.next().LJ(c1817560xHz, true);
        }
        Iterator<AbstractC1817700xID> it3 = c1817560xHz.LIZLLL.iterator();
        while (it3.hasNext()) {
            it3.next().LJ(c1817560xHz, true);
        }
        Iterator<AbstractC1817700xID> it4 = c1817560xHz.LIZIZ.iterator();
        while (true) {
            if (!it4.hasNext()) {
                break;
            }
            AbstractC1817700xID next = it4.next();
            if (next.LIZJ() == 1) {
                if (next != null) {
                    AbstractC1817700xID abstractC1817700xID = c1817560xHz.LJFF;
                    if (abstractC1817700xID != null) {
                        abstractC1817700xID.LIZ(1, 20000);
                    }
                }
            }
        }
        c1817560xHz.LIZIZ();
        XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(c1817670xIA);
        sb2.append(", build XrVirtualMonitorNode");
        xrRtcLogger2.LJI("XrVirtualMonitorNodeBuilder", StringBuilderCache.release(sb2));
        return c1817670xIA;
    }

    public final void LIZIZ(String roomId) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        this.LJ = roomId;
    }

    public final void LIZ(AbstractC1817700xID abstractC1817700xID, NodePriority nodeType) {
        Intrinsics.checkNotNullParameter(nodeType, "nodeType");
        if (abstractC1817700xID != null) {
            int i = C1815760xF5.LIZ[nodeType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        if (!this.LIZJ.contains(abstractC1817700xID)) {
                            this.LIZJ.add(abstractC1817700xID);
                            return;
                        }
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                if (this.LIZIZ.contains(abstractC1817700xID)) {
                    return;
                }
                this.LIZIZ.add(abstractC1817700xID);
                return;
            }
            if (this.LIZ.contains(abstractC1817700xID)) {
                return;
            }
            this.LIZ.add(abstractC1817700xID);
        }
    }
}
