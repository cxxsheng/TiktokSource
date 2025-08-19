package X;

import com.bytedance.applog.monitor.v3.StatsCountKeys;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.19jT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public abstract class AbstractC21662819jT {
    public static final long[] LJ = {180000, 180000, 360000, 360000, 540000, 540000, 720000, 720000};
    public final C21664819jn LIZ;
    public int LIZIZ;
    public volatile boolean LIZJ;
    public long LIZLLL;

    public abstract boolean LIZJ(int i);

    public abstract String LIZLLL();

    public abstract long[] LJ();

    public abstract boolean LJFF();

    public abstract long LJI();

    public final long LIZIZ() {
        long jLJI = LJI();
        if (LJFF() && !NetworkUtils.isNetworkAvailableFast(this.LIZ.c.LJIIIZ)) {
            this.LIZ.c.LJJLIL.LJIILIIL("checkWorkTime {} network not available, will try again next interval!", LIZLLL());
            this.LIZ.c.LJJJJL.LJ(StatsCountKeys.NO_NETWORK_COUNT, 1);
        } else if (this.LIZJ) {
            jLJI = 0;
            this.LIZLLL = 0L;
            this.LIZJ = false;
        } else {
            int i = this.LIZIZ;
            if (i > 0) {
                long[] jArrLJ = LJ();
                jLJI = jArrLJ[(i - 1) % jArrLJ.length];
            }
        }
        return this.LIZLLL + jLJI;
    }

    public AbstractC21662819jT(C21664819jn c21664819jn) {
        this.LIZ = c21664819jn;
    }

    public final long LIZ(int i) {
        long jLIZIZ = LIZIZ();
        if (jLIZIZ <= System.currentTimeMillis()) {
            synchronized (this) {
                try {
                    boolean zLIZJ = LIZJ(i);
                    this.LIZLLL = System.currentTimeMillis();
                    if (zLIZJ) {
                        this.LIZIZ = 0;
                    } else {
                        this.LIZIZ++;
                    }
                    C21668519kO c21668519kO = this.LIZ.c.LJJLIL;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(LIZLLL());
                    sb.append(" worked: {}");
                    c21668519kO.LJ(StringBuilderCache.release(sb), Boolean.valueOf(zLIZJ));
                } catch (Throwable th) {
                    try {
                        CatcherTrace.reportThrowable(th, "c.b.app1.eng.BaseWorker", "work", "java/lang/Throwable", ProfileManager.VERSION);
                        this.LIZ.c.LJJLIL.LJIILLIIL(null, "work failed", th, new Object[0]);
                        this.LIZLLL = System.currentTimeMillis();
                        this.LIZIZ++;
                        C21668519kO c21668519kO2 = this.LIZ.c.LJJLIL;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(LIZLLL());
                        sb2.append(" worked: {}");
                        c21668519kO2.LJ(StringBuilderCache.release(sb2), Boolean.FALSE);
                    } catch (Throwable th2) {
                        this.LIZLLL = System.currentTimeMillis();
                        this.LIZIZ++;
                        C21668519kO c21668519kO3 = this.LIZ.c.LJJLIL;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(LIZLLL());
                        sb3.append(" worked: {}");
                        c21668519kO3.LJ(StringBuilderCache.release(sb3), Boolean.FALSE);
                        throw th2;
                    }
                }
                jLIZIZ = LIZIZ();
            }
        }
        return jLIZIZ;
    }
}
