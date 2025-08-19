package X;

import android.os.Handler;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.android.livesdkapi.model.PlayerOptimizeConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* renamed from: X.0ZbG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C906950ZbG {
    public static final String LIZLLL;
    public static final C906970ZbI LJ;
    public static volatile C906950ZbG LJFF;
    public boolean LIZ;
    public Executor LIZIZ;
    public TransmitHandler LIZJ;

    public final synchronized void LJFF() {
        LIZJ(LIZLLL);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0ZbI] */
    static {
        String simpleName = C906950ZbG.class.getSimpleName();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(simpleName);
        sb.append("-Thread");
        LIZLLL = StringBuilderCache.release(sb);
        LJ = new InterfaceC907000ZbL() { // from class: X.0ZbI
        };
    }

    public static C906950ZbG LJI() {
        if (LJFF == null) {
            synchronized (C906950ZbG.class) {
                if (LJFF == null) {
                    LJFF = new C906950ZbG();
                    LJFF.LIZIZ();
                }
            }
        }
        return LJFF;
    }

    public final synchronized void LIZIZ() {
        if (((PlayerOptimizeConfig) LivePlayer.playerService().getConfig(PlayerOptimizeConfig.class)).getOptWorkThread()) {
            LJ(new Executor() { // from class: X.0ZX0
                @Override // java.util.concurrent.Executor
                public final void execute(Runnable runnable) {
                    TransmitHandler transmitHandler = C905980ZZh.LIZ().LIZ;
                    if (transmitHandler != null) {
                        transmitHandler.postDelayed(runnable, 0L);
                    }
                }
            });
        } else {
            LJFF();
        }
    }

    public final synchronized void LIZJ(String str) {
        LIZLLL(str, LJ);
    }

    public final void LIZ(final Callable callable) {
        Executor executor;
        if (this.LIZ && (executor = this.LIZIZ) != null) {
            executor.execute(new Runnable() { // from class: X.0AxO
                public CallbackRunnable _d_p;
                public final /* synthetic */ Handler a = null;
                public final /* synthetic */ int c = 0;

                @Override // java.lang.Runnable
                public final void run() throws Exception {
                    Handler handler = this.a;
                    if (handler == null) {
                        try {
                            callable.call();
                            return;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.liv4.pl.PlayerTaskManager$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            C0ZZ2.LIZLLL(e.getMessage());
                            return;
                        }
                    }
                    Message messageObtainMessage = handler.obtainMessage(this.c);
                    try {
                        messageObtainMessage.obj = callable.call();
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.liv4.pl.PlayerTaskManager$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        messageObtainMessage.obj = e2;
                    }
                    this.a.sendMessage(messageObtainMessage);
                }
            });
        }
    }

    public final synchronized void LJ(Executor executor) {
        this.LIZIZ = executor;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PlayerTaskManager_init_mMainHandler");
        this.LIZJ = transmitHandler;
        this.LIZ = true;
    }

    public final synchronized void LIZLLL(String str, C906970ZbI c906970ZbI) {
        C906960ZbH c906960ZbH = new C906960ZbH();
        c906960ZbH.LIZ = 64;
        c906960ZbH.LIZJ = str;
        c906960ZbH.LIZIZ = c906970ZbI;
        final int i = c906960ZbH.LIZ;
        final ThreadFactoryC435120Gv5 threadFactoryC435120Gv5 = new ThreadFactoryC435120Gv5(c906960ZbH.LIZJ);
        final InterfaceC907000ZbL interfaceC907000ZbL = c906960ZbH.LIZIZ;
        LJ(new Executor(i, threadFactoryC435120Gv5, interfaceC907000ZbL) { // from class: X.0ZbJ
            public final ArrayBlockingQueue<Runnable> a;
            public final InterfaceC907000ZbL b;

            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                if (!this.a.offer(runnable) && this.b != null) {
                    C0ZZ2.LIZLLL("Task count exceeded, rejection triggered. ");
                    String str2 = C906950ZbG.LIZLLL;
                }
            }

            {
                final ArrayBlockingQueue<Runnable> arrayBlockingQueue = new ArrayBlockingQueue<>(i);
                this.a = arrayBlockingQueue;
                ThreadMethodProxy.start(threadFactoryC435120Gv5.newThread(new Runnable(arrayBlockingQueue) { // from class: X.0ZbK
                    public CallbackRunnable _d_p;
                    public final ArrayBlockingQueue<Runnable> a;

                    @Override // java.lang.Runnable
                    public final void run() {
                        while (true) {
                            try {
                                this.a.take().run();
                            } catch (InterruptedException e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.liv4.pl.pla121", "ru", "java/lang/InterruptedException", ProfileManager.VERSION);
                                C0ZZ2.LIZLLL(e.getMessage());
                            }
                        }
                    }

                    {
                        this.a = arrayBlockingQueue;
                    }
                }));
                this.b = interfaceC907000ZbL;
            }
        });
    }
}
