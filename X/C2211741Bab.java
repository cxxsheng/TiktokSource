package X;

import O.O;
import com.byted.cast.common.CastLogger;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.Dispatcher;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;

/* renamed from: X.1Bab, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2211741Bab {
    public static final String LJIIIZ = C2211741Bab.class.getSimpleName();
    public final ContextManager.CastContext LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public Socket LIZLLL;
    public final CastLogger LJ;
    public final InterfaceC2211691BaW LJFF;
    public final C2211751Bac LJI;
    public final C2211731Baa LJII;
    public C2211711BaY LJIIIIZZ;

    public final boolean LIZJ() {
        Socket socket = this.LIZLLL;
        if (socket == null || socket.isClosed() || !this.LIZLLL.isConnected()) {
            return false;
        }
        return true;
    }

    public final void LJ() {
        C2211751Bac c2211751Bac = this.LJI;
        c2211751Bac.LIZLLL.d(C2211751Bac.LJI, " closeSocketReceiver");
        RunnableC460200HuR runnableC460200HuR = c2211751Bac.LIZIZ;
        if (runnableC460200HuR != null) {
            runnableC460200HuR.c = false;
        }
        c2211751Bac.LIZ = null;
        this.LJII.getClass();
        if (!Dispatcher.getInstance().taskIsAlive("bdle_dlna_socket_check")) {
            Dispatcher.getInstance().shutdownScheduleService("bdle_dlna_socket_check");
        }
        InterfaceC2211691BaW interfaceC2211691BaW = this.LJFF;
        if (interfaceC2211691BaW != null) {
            interfaceC2211691BaW.onDisconnected();
        }
    }

    public final synchronized void LIZ() {
        OutputStream outputStream;
        Socket socket = this.LIZLLL;
        if (socket != null) {
            try {
                try {
                    InputStream inputStream = socket.getInputStream();
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    Socket socket2 = this.LIZLLL;
                    if (socket2 != null && (outputStream = socket2.getOutputStream()) != null) {
                        outputStream.close();
                    }
                    this.LIZLLL.close();
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.s.cas.soc1.soc11", "clo", "java/io/IOException", ProfileManager.VERSION);
                    this.LJ.d(LJIIIZ, O.C(" close exception ", e.getMessage()));
                }
                this.LIZLLL = null;
                LJ();
            } catch (Throwable th) {
                this.LIZLLL = null;
                LJ();
                throw th;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [X.0HuT, X.1BaY] */
    public final void LIZLLL() {
        if (this.LJIIIIZZ == null) {
            ?? r1 = new InterfaceC460220HuT() { // from class: X.1BaY
                @Override // X.InterfaceC460220HuT
                public final void onSuccess() {
                    this.LIZ.LJ.d(C2211741Bab.LJIIIZ, " send msg success ");
                    this.LIZ.LJII.LIZJ = System.currentTimeMillis();
                }

                @Override // X.InterfaceC460220HuT
                public final void LIZ(int i, String str, boolean z) {
                    CastLogger castLogger = this.LIZ.LJ;
                    String str2 = C2211741Bab.LJIIIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(" send msg failed errCode ");
                    sb.append(i);
                    sb.append(" errDesc ");
                    sb.append(str);
                    castLogger.d(str2, StringBuilderCache.release(sb));
                    if (!z) {
                        C2211731Baa c2211731Baa = this.LIZ.LJII;
                        RunnableC2211771Bae runnableC2211771Bae = new RunnableC2211771Bae(c2211731Baa.LIZ, c2211731Baa.LIZIZ.LIZLLL, true);
                        runnableC2211771Bae.c = c2211731Baa.LIZLLL;
                        runnableC2211771Bae.e = c2211731Baa.LJFF;
                        runnableC2211771Bae.run();
                        return;
                    }
                    C2211741Bab c2211741Bab = this.LIZ;
                    c2211741Bab.LIZ();
                    c2211741Bab.LIZIZ();
                }
            };
            this.LJIIIIZZ = r1;
            this.LJII.LIZLLL = r1;
        }
        C2211751Bac c2211751Bac = this.LJI;
        CastLogger castLogger = c2211751Bac.LIZLLL;
        String str = C2211751Bac.LJI;
        castLogger.d(str, " startSocketReceiver");
        RunnableC460200HuR runnableC460200HuR = c2211751Bac.LIZIZ;
        if (runnableC460200HuR != null && runnableC460200HuR.c) {
            c2211751Bac.LIZLLL.d(str, " startSocketReceiver");
        } else {
            RunnableC460200HuR runnableC460200HuR2 = new RunnableC460200HuR(c2211751Bac.LIZJ, c2211751Bac.LJ);
            c2211751Bac.LIZIZ = runnableC460200HuR2;
            runnableC460200HuR2.b = c2211751Bac.LJFF;
            TransmitThread transmitThread = new TransmitThread(c2211751Bac.LIZIZ, "bdle.receive");
            c2211751Bac.LIZ = transmitThread;
            ThreadMethodProxy.start(transmitThread);
        }
        final C2211731Baa c2211731Baa = this.LJII;
        c2211731Baa.getClass();
        if (!Dispatcher.getInstance().taskIsAlive("bdle_dlna_socket_check")) {
            c2211731Baa.LIZJ = System.currentTimeMillis();
            Dispatcher.getInstance().schedule("bdle_dlna_socket_check", new Runnable() { // from class: X.1BaZ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C2211731Baa c2211731Baa2 = c2211731Baa;
                    c2211731Baa2.LJ.d(C2211731Baa.LJI, "checkSocketAlive");
                    C2211741Bab c2211741Bab = c2211731Baa2.LIZIZ;
                    if (c2211741Bab != null && c2211741Bab.LIZJ() && System.currentTimeMillis() - c2211731Baa2.LIZJ >= 5000) {
                        RunnableC2211771Bae runnableC2211771Bae = new RunnableC2211771Bae(c2211731Baa2.LIZ, c2211731Baa2.LIZIZ.LIZLLL, false);
                        runnableC2211771Bae.c = c2211731Baa2.LIZLLL;
                        runnableC2211771Bae.e = c2211731Baa2.LJFF;
                        runnableC2211771Bae.run();
                    }
                }
            }, 5, 0);
        }
        InterfaceC2211691BaW interfaceC2211691BaW = this.LJFF;
        if (interfaceC2211691BaW != null) {
            interfaceC2211691BaW.onConnected();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x008b A[Catch: all -> 0x010f, TRY_LEAVE, TryCatch #4 {, blocks: (B:3:0x0001, B:5:0x0007, B:8:0x000c, B:10:0x0010, B:17:0x0085, B:19:0x008b, B:22:0x0099, B:26:0x00af, B:28:0x00df, B:12:0x0026, B:16:0x0057), top: B:34:0x0001, inners: #5, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0099 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void LIZIZ() {
        /*
            Method dump skipped, instructions count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2211741Bab.LIZIZ():void");
    }

    public final void LJFF(int i, String str) {
        C2211751Bac c2211751Bac = this.LJI;
        c2211751Bac.LIZLLL.d(C2211751Bac.LJI, " closeSocketReceiver");
        RunnableC460200HuR runnableC460200HuR = c2211751Bac.LIZIZ;
        if (runnableC460200HuR != null) {
            runnableC460200HuR.c = false;
        }
        c2211751Bac.LIZ = null;
        InterfaceC2211691BaW interfaceC2211691BaW = this.LJFF;
        if (interfaceC2211691BaW != null) {
            interfaceC2211691BaW.onError(i, str);
        }
    }

    public C2211741Bab(ContextManager.CastContext castContext, String str, int i, InterfaceC2211691BaW interfaceC2211691BaW) {
        this.LIZ = castContext;
        this.LIZIZ = str;
        this.LIZJ = i;
        this.LJ = ContextManager.getLogger(castContext);
        this.LJFF = interfaceC2211691BaW;
        this.LJI = new C2211751Bac(castContext, this);
        this.LJII = new C2211731Baa(castContext, this);
    }
}
