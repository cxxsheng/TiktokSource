package X;

import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xIA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1817670xIA extends AbstractC1817700xID {
    public C1817560xHz LJIIIIZZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1817670xIA(String roomId, String key) {
        super(key);
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(key, "key");
    }

    @Override // X.AbstractC1817700xID, X.InterfaceC1819510xL8
    public final synchronized void LIZ(int i, Integer num) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(": status = ");
        sb.append(i);
        sb.append(", currentStatus = ");
        sb.append(LIZJ());
        sb.append(", isOptional = ");
        sb.append(this.LJ);
        sb.append(" reason = ");
        sb.append(num);
        xrRtcLogger.LJI("XrVirtualMonitorNode_xrmonitor", StringBuilderCache.release(sb));
        if (LIZJ() == i) {
            return;
        }
        super.LIZ(i, num);
        this.LIZJ = i;
        LJFF();
        if (i == 0 || i == 1) {
            if (this.LJ) {
                C1817560xHz c1817560xHz = this.LJIIIIZZ;
                if (c1817560xHz != null) {
                    c1817560xHz.LJFF(this);
                }
            } else {
                C1817560xHz c1817560xHz2 = this.LJIIIIZZ;
                if (c1817560xHz2 != null) {
                    c1817560xHz2.LJ();
                }
            }
        }
        Iterator<InterfaceC1818470xJS> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZJ(i, this.LIZ);
        }
    }
}
