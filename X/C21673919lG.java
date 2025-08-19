package X;

import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.Thread;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.19lG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21673919lG implements Thread.UncaughtExceptionHandler {
    public static final C21672419l1 LIZJ = new C0H2N<C21673919lG>() { // from class: X.19l1
        @Override // X.C0H2N
        public final C21673919lG LIZ(Object[] objArr) {
            return new C21673919lG();
        }
    };
    public final CopyOnWriteArraySet<InterfaceC21673819lF> LIZ = new CopyOnWriteArraySet<>();
    public final Thread.UncaughtExceptionHandler LIZIZ = Thread.getDefaultUncaughtExceptionHandler();

    public C21673919lG() {
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        Iterator<InterfaceC21673819lF> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.LIZIZ;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
            return;
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_killProcess(Process.myPid());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_exit(10);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.app1.exc8.GlobalExceptionHandler", "hexc", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
