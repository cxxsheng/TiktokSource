package X;

import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xIC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1817690xIC extends AbstractC1817700xID {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1817690xIC(String key_) {
        super(key_);
        Intrinsics.checkNotNullParameter(key_, "key_");
    }

    @Override // X.AbstractC1817700xID
    public final AbstractC1817700xID LJI(InterfaceC1818470xJS callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.LIZIZ.contains(callback)) {
            this.LIZIZ.remove(callback);
            C1817690xIC c1817690xIC = new C1817690xIC(this.LIZ);
            c1817690xIC.LIZJ = LIZJ();
            c1817690xIC.LJI = c1817690xIC.LJI;
            c1817690xIC.LJFF = this.LJFF;
            return c1817690xIC;
        }
        return this;
    }

    @Override // X.AbstractC1817700xID, X.InterfaceC1819510xL8
    public final synchronized void LIZ(int i, Integer num) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateStatus, ");
        sb.append(this.LIZ);
        sb.append(": getCurrentStatus() = ");
        sb.append(LIZJ());
        sb.append(", status = ");
        sb.append(i);
        sb.append(", uploadEventCallbacks = ");
        sb.append(this.LIZIZ.size());
        xrRtcLogger.LJI("XrSliceMonitorNode_xrmonitor", StringBuilderCache.release(sb));
        if (LIZJ() == i) {
            return;
        }
        super.LIZ(i, num);
        this.LIZJ = i;
        LJFF();
        HashSet hashSet = new HashSet();
        Iterator<InterfaceC1818470xJS> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            InterfaceC1818470xJS next = it.next();
            if (next.LIZLLL(i, this.LIZ)) {
                hashSet.add(next);
                next.onResult(this.LIZ);
            }
        }
        this.LIZIZ.removeAll(hashSet);
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            ((InterfaceC1818470xJS) it2.next()).LIZJ(i, this.LIZ);
        }
        Iterator<InterfaceC1818470xJS> it3 = this.LIZIZ.iterator();
        while (it3.hasNext()) {
            it3.next().LIZJ(i, this.LIZ);
        }
    }
}
