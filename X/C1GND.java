package X;

import com.GlobalProxyLancet;
import com.bytedance.android.ad.adtracker.daemon.LogQueue;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GND, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GND {
    public final LogQueue LIZ = new LogQueue();
    public final Object LIZIZ = new Object();
    public final TransmitHandler LIZJ;

    public C1GND() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "C2SChecker_<init>_timer");
        this.LIZJ = transmitHandler;
    }

    public final void LIZ(LogQueue.Entry entry, LogQueue.Entry entry2) {
        if (entry.LIZLLL != entry2.LIZLLL) {
            long j = entry.LIZ;
            String str = entry.LIZJ;
            if (str == null) {
                Intrinsics.throwNpe();
            }
            C21720219sj.LIZ.execute(new C18N0(this, new C21315418Mz(j, str, entry.LIZLLL, entry2.LIZLLL)));
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(entry.LIZJ);
            sb.append(" matched: ");
            sb.append(entry.LIZLLL);
            StringBuilderCache.release(sb);
        }
        LogQueue.Entry.LJI.releases(entry, entry2);
    }
}
