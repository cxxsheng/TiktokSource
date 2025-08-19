package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.IOException;

/* renamed from: X.19xf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class C21750819xf {
    public static boolean LJ = true;
    public final File LIZ;
    public final int LIZIZ;
    public int LIZJ;
    public final Runnable LIZLLL;

    public final void LIZIZ() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(this.LIZ);
    }

    public final boolean LIZ() throws Throwable {
        Runnable runnable;
        if (LIZJ() >= this.LIZIZ) {
            return true;
        }
        int iLIZJ = LIZJ() + 1;
        this.LIZJ = iLIZJ;
        try {
            C0HT2.LJIIJ(this.LIZ, String.valueOf(iLIZJ));
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.reparo.co.ut.TimesRecorder", "setTimes", "java/io/IOException", ProfileManager.VERSION);
        }
        if (LIZJ() >= this.LIZIZ && (runnable = this.LIZLLL) != null) {
            runnable.run();
        }
        return false;
    }

    public final int LIZJ() {
        int i = this.LIZJ;
        if (i >= 0) {
            return i;
        }
        if (!this.LIZ.exists()) {
            return 0;
        }
        try {
            this.LIZJ = Integer.parseInt(C0HT2.LJIIIIZZ(this.LIZ));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.reparo.co.ut.TimesRecorder", "getTimes", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (this.LIZJ < 0) {
            this.LIZJ = 0;
        }
        return this.LIZJ;
    }

    public C21750819xf(File file, String str) {
        this(file, "_init.info", 2, str, null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("_init.info");
        sb.append("@");
        sb.append(str.hashCode());
        this.LIZ = new File(file, StringBuilderCache.release(sb));
        this.LIZIZ = 2;
    }

    public C21750819xf(File file, String str, int i, String str2, RunnableC21750919xg runnableC21750919xg) {
        this.LIZJ = -1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("@");
        sb.append(str2.hashCode());
        this.LIZ = new File(file, StringBuilderCache.release(sb));
        this.LIZIZ = i;
        this.LIZLLL = runnableC21750919xg;
    }
}
