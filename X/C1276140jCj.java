package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.nio.ByteBuffer;

/* renamed from: X.0jCj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1276140jCj {
    public TransmitThread LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public C1783940wPl LJ;
    public volatile boolean LJFF;
    public final Object LJI = new Object();
    public ByteBuffer LJII = null;

    public final void LIZ(int i) {
        this.LIZLLL = i;
        this.LIZIZ = 512;
        this.LIZJ = 512;
        this.LJII = ByteBuffer.allocate(1048576);
        TransmitThread transmitThread = new TransmitThread(new Runnable() { // from class: X.0wPk
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:15:0x007b A[LOOP:0: B:13:0x0075->B:15:0x007b, LOOP_END] */
            /* JADX WARN: Removed duplicated region for block: B:54:0x0156 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:56:0x0153 A[EDGE_INSN: B:56:0x0153->B:41:0x0153 BREAK  A[LOOP:0: B:13:0x0075->B:15:0x007b], SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() throws java.lang.InterruptedException {
                /*
                    Method dump skipped, instructions count: 448
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1783930wPk.run():void");
            }
        });
        this.LIZ = transmitThread;
        ThreadMethodProxy.start(transmitThread);
        synchronized (this.LJI) {
            try {
                this.LJI.wait(1000L);
            } catch (InterruptedException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ttve.glmemleak.VEGLMemLeaker", "createGLMemLeak", "java/lang/InterruptedException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            if (!this.LJFF) {
            }
        }
    }
}
