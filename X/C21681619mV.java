package X;

import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19mV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21681619mV {
    public final boolean LIZ;
    public final C21682519me LIZIZ;
    public final int LIZJ;
    public int LIZLLL;
    public final AtomicInteger LJ;
    public final AtomicInteger LJFF;
    public long LJI;
    public long LJII;
    public final int LJIIIIZZ;
    public final int LJIIIZ;

    /* JADX WARN: Removed duplicated region for block: B:30:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.applog.priority.original.Model$GroupFrequencyAllow LIZ() {
        /*
            r9 = this;
            long r4 = java.lang.System.currentTimeMillis()
            r0 = 1000(0x3e8, float:1.401E-42)
            long r0 = (long) r0
            long r4 = r4 / r0
            r9.LJII = r4
            boolean r0 = r9.LIZ
            if (r0 == 0) goto L2d
            java.util.concurrent.atomic.AtomicInteger r0 = r9.LJ
            int r0 = r0.get()
            if (r0 <= 0) goto L2a
            long r5 = r9.LJII
            long r0 = r9.LJI
            long r3 = r5 - r0
            r1 = 5
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L27
            r9.LJI = r5
            com.bytedance.applog.priority.original.Model$GroupFrequencyAllow r0 = com.bytedance.applog.priority.original.Model$GroupFrequencyAllow.Allow
            return r0
        L27:
            com.bytedance.applog.priority.original.Model$GroupFrequencyAllow r0 = com.bytedance.applog.priority.original.Model$GroupFrequencyAllow.BlockByFrequency
            return r0
        L2a:
            com.bytedance.applog.priority.original.Model$GroupFrequencyAllow r0 = com.bytedance.applog.priority.original.Model$GroupFrequencyAllow.Allow
            return r0
        L2d:
            java.util.concurrent.atomic.AtomicInteger r0 = r9.LJ
            int r1 = r0.get()
            r8 = 0
            if (r1 != 0) goto L67
            long r0 = r9.LJI
            long r4 = r4 - r0
            r1 = 60
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 < 0) goto L84
            java.util.concurrent.atomic.AtomicInteger r0 = r9.LJFF
            r0.set(r8)
            long r0 = r9.LJII
            r9.LJI = r0
        L48:
            int r1 = r9.LIZJ
            if (r1 == 0) goto L91
            int r0 = r9.LJIIIIZZ
            if (r1 == r0) goto L91
            java.security.SecureRandom r1 = new java.security.SecureRandom
            r1.<init>()
            int r0 = r9.LJIIIIZZ
            int r1 = r1.nextInt(r0)
            int r0 = r9.LIZJ
            if (r1 > r0) goto L91
            java.util.concurrent.atomic.AtomicInteger r0 = r9.LJFF
            r0.incrementAndGet()
            com.bytedance.applog.priority.original.Model$GroupFrequencyAllow r0 = com.bytedance.applog.priority.original.Model$GroupFrequencyAllow.BlockByBackoff
            return r0
        L67:
            r0 = 60
            long r2 = (long) r0
            r6 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r0 = (double) r1
            double r6 = java.lang.Math.pow(r6, r0)
            long r0 = (long) r6
            long r2 = r2 * r0
            long r0 = r9.LJI
            long r4 = r4 - r0
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 < 0) goto L84
            java.util.concurrent.atomic.AtomicInteger r0 = r9.LJFF
            r0.set(r8)
            long r0 = r9.LJII
            r9.LJI = r0
            goto L48
        L84:
            java.util.concurrent.atomic.AtomicInteger r0 = r9.LJFF
            int r1 = r0.get()
            int r0 = r9.LIZLLL
            if (r1 < r0) goto L48
            com.bytedance.applog.priority.original.Model$GroupFrequencyAllow r0 = com.bytedance.applog.priority.original.Model$GroupFrequencyAllow.BlockByFrequency
            return r0
        L91:
            com.bytedance.applog.priority.original.Model$GroupFrequencyAllow r0 = com.bytedance.applog.priority.original.Model$GroupFrequencyAllow.Allow
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21681619mV.LIZ():com.bytedance.applog.priority.original.Model$GroupFrequencyAllow");
    }

    public C21681619mV(boolean z, C21682519me version, int i, int i2, AtomicInteger level, AtomicInteger levelSuccessCnt) {
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(levelSuccessCnt, "levelSuccessCnt");
        this.LIZ = z;
        this.LIZIZ = version;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = level;
        this.LJFF = levelSuccessCnt;
        this.LJI = 0L;
        this.LJII = 0L;
        this.LJIIIIZZ = 10000;
        this.LJIIIZ = 5;
    }
}
