package X;

import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xIB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1817680xIB extends AbstractC1817700xID {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1817680xIB(String key_) {
        super(key_);
        Intrinsics.checkNotNullParameter(key_, "key_");
    }

    @Override // X.AbstractC1817700xID
    public final AbstractC1817700xID LJI(InterfaceC1818470xJS callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.LIZIZ.contains(callback)) {
            this.LIZIZ.remove(callback);
            C1817680xIB c1817680xIB = new C1817680xIB(this.LIZ);
            c1817680xIB.LJI = c1817680xIB.LJI;
            c1817680xIB.LIZJ = LIZJ();
            c1817680xIB.LJFF = this.LJFF;
            return c1817680xIB;
        }
        return this;
    }

    @Override // X.AbstractC1817700xID, X.InterfaceC1819510xL8
    public final synchronized void LIZ(int i, Integer num) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(": getCurrentStatus() = ");
        sb.append(LIZJ());
        sb.append(", status = ");
        sb.append(i);
        sb.append(", uploadEventCallbacks = ");
        sb.append(this.LIZIZ.size());
        xrRtcLogger.LJI("XrRealTimeMonitorNode_xrmonitor", StringBuilderCache.release(sb));
        if (LIZJ() == i) {
            return;
        }
        super.LIZ(i, num);
        this.LIZJ = i;
        LJFF();
        Iterator<InterfaceC1818470xJS> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZJ(i, this.LIZ);
        }
    }
}
