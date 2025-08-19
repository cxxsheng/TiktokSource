package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cfa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2240311Cfa {
    public final long LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public long LIZLLL;
    public long LJ;
    public final RunnableC2240321Cfb LJFF;
    public final TransmitHandler LJI;

    /* JADX WARN: Type inference failed for: r0v3, types: [X.1Cfb] */
    public C2240311Cfa(final RunnableC2240331Cfc r) {
        Looper looper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(looper, "looper");
        this.LIZ = 1000L;
        this.LJ = 1000L;
        this.LJFF = new Runnable() { // from class: X.1Cfb
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                r.run();
                C2240311Cfa c2240311Cfa = this;
                long j = c2240311Cfa.LIZ;
                c2240311Cfa.LIZLLL = System.currentTimeMillis();
                c2240311Cfa.LJI.postDelayed(c2240311Cfa.LJFF, j);
            }
        };
        TransmitHandler transmitHandler = new TransmitHandler(looper);
        QmiHandler.setName2(transmitHandler, "RunnableLooper_<init>_handler");
        this.LJI = transmitHandler;
    }
}
