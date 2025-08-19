package X;

import com.bytedance.apm.ApmContext;
import com.bytedance.apm.logging.Logger;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0jQb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1284740jQb {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final long LJFF;
    public final int LJI;
    public final int LJII;

    public static int LIZ() {
        int i;
        if (C464340I2r.LIZ(256)) {
            i = 2;
        } else {
            i = 0;
        }
        if (C464340I2r.LIZ(512)) {
            i |= 4;
        }
        if (ApmContext.isDebugMode() && i > 0) {
            i |= 8;
        }
        if (ApmContext.isDebugMode()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("buildSocketModeFromSwitch=");
            sb.append(i);
            Logger.i("APM-Socket-AB", StringBuilderCache.release(sb));
        }
        return i;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MonitorConfig{enableAtrace=");
        sb.append(this.LIZ);
        sb.append(", enableBinder=");
        sb.append(this.LIZIZ);
        sb.append(", enableLock=");
        sb.append(this.LIZJ);
        sb.append(", enableIO=");
        sb.append(false);
        sb.append(", enableLooperMonitor=");
        sb.append(this.LIZLLL);
        sb.append(", enableStackSampling=");
        sb.append(this.LJ);
        sb.append(", atraceTag=");
        sb.append(this.LJFF);
        sb.append(", runMode=");
        sb.append(this.LJI);
        sb.append(", alogRef=");
        sb.append(0L);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C1284740jQb(C1285290jRU c1285290jRU) {
        this.LIZ = c1285290jRU.LIZ;
        this.LIZIZ = c1285290jRU.LIZIZ;
        this.LIZLLL = c1285290jRU.LIZLLL;
        this.LIZJ = c1285290jRU.LIZJ;
        this.LJFF = c1285290jRU.LJFF;
        this.LJI = c1285290jRU.LJI;
        this.LJ = c1285290jRU.LJ;
        this.LJII = c1285290jRU.LJII;
    }
}
