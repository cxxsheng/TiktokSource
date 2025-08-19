package X;

import android.app.Activity;
import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.route_monitor.RouteMonitorManager;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ib8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1252830ib8 {
    public boolean LIZIZ;
    public final boolean LIZLLL;
    public boolean LJ;
    public long LJFF;
    public long LJI;
    public final ArrayList<C1252940ibJ> LJII;
    public long LJIIIIZZ;
    public final ArrayList<C1252970ibM> LIZ = new ArrayList<>();
    public final long LIZJ = SystemClock.uptimeMillis();

    public final long LIZLLL() {
        long j;
        synchronized (this) {
            j = this.LJFF;
        }
        return j;
    }

    public final long LJ() {
        long j;
        synchronized (this) {
            j = this.LJI;
        }
        return j;
    }

    public final boolean LJIIIIZZ() {
        boolean z;
        synchronized (this) {
            z = this.LIZLLL;
        }
        return z;
    }

    public final boolean LJIIIZ() {
        boolean z;
        synchronized (this) {
            z = this.LIZIZ;
        }
        return z;
    }

    public final String toString() {
        return LJIIJJI();
    }

    public final long LJI() {
        long jUptimeMillis;
        synchronized (this) {
            jUptimeMillis = SystemClock.uptimeMillis() - this.LIZJ;
        }
        return jUptimeMillis;
    }

    public C1252830ib8() {
        boolean zLJIIZILJ = C1253220ibl.LJIIZILJ();
        this.LIZLLL = zLJIIZILJ;
        this.LJ = zLJIIZILJ;
        this.LJII = new ArrayList<>();
    }

    public final long LIZIZ() {
        long j;
        synchronized (this) {
            Iterator<C1252970ibM> it = this.LIZ.iterator();
            j = 0;
            while (it.hasNext()) {
                C1252970ibM next = it.next();
                long j2 = next.LIZIZ;
                if (j2 != 0) {
                    long j3 = next.LIZ;
                    if (j3 != 0) {
                        j += j3 - j2;
                    }
                }
            }
        }
        return j;
    }

    public final int LJFF() {
        int size;
        synchronized (this) {
            HashSet hashSet = new HashSet();
            Iterator<C1252940ibJ> it = this.LJII.iterator();
            while (it.hasNext()) {
                hashSet.add(it.next().LIZJ);
            }
            size = hashSet.size();
        }
        return size;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJII() {
        /*
            r6 = this;
            monitor-enter(r6)
            java.util.ArrayList<X.0ibM> r0 = r6.LIZ     // Catch: java.lang.Throwable -> L26
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L26
            r5 = 1
            r0 = r0 ^ 1
            if (r0 == 0) goto L23
            java.util.ArrayList<X.0ibM> r0 = r6.LIZ     // Catch: java.lang.Throwable -> L26
            java.lang.Object r0 = kotlin.collections.CollectionsKt.lastOrNull(r0)     // Catch: java.lang.Throwable -> L26
            X.0ibM r0 = (X.C1252970ibM) r0     // Catch: java.lang.Throwable -> L26
            if (r0 == 0) goto L1e
            long r3 = r0.LIZ     // Catch: java.lang.Throwable -> L26
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 == 0) goto L24
        L1e:
            boolean r0 = r6.LIZIZ     // Catch: java.lang.Throwable -> L26
            if (r0 == 0) goto L23
            goto L24
        L23:
            r5 = 0
        L24:
            monitor-exit(r6)
            return r5
        L26:
            r0 = move-exception
            monitor-exit(r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1252830ib8.LJII():boolean");
    }

    public final String LJIIJJI() {
        String strRelease;
        synchronized (this) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("{\"bg_ts_list\":");
            sb.append(this.LIZ);
            sb.append(", \"bg_dur\":");
            sb.append(LIZIZ());
            sb.append(',');
            sb.append(" \"enter_bg_cnt\":");
            sb.append(this.LIZ.size());
            sb.append(", \"mock_enter_fg\":");
            sb.append(this.LIZIZ);
            sb.append(',');
            sb.append("\"initial_in_fg\":");
            sb.append(this.LIZLLL);
            sb.append(",\"first_switch_dur\":");
            sb.append(this.LJFF);
            sb.append(',');
            sb.append("\"last_switch_dur\":");
            sb.append(this.LJI);
            sb.append(',');
            sb.append("\"total_cost_time\":");
            sb.append(LJI());
            sb.append(", \"launch_act_size\":");
            sb.append(LJFF());
            sb.append(" ,\"launch_act_stage_list\":");
            sb.append(this.LJII);
            sb.append('}');
            strRelease = StringBuilderCache.release(sb);
        }
        return strRelease;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0013 A[Catch: all -> 0x001b, TRY_LEAVE, TryCatch #0 {, blocks: (B:5:0x0004, B:6:0x0006, B:8:0x0013), top: B:14:0x0004 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(boolean r4) {
        /*
            r3 = this;
            monitor-enter(r3)
            if (r4 != 0) goto L6
            r0 = 1
            r3.LJ = r0     // Catch: java.lang.Throwable -> L1b
        L6:
            r3.LJIIJ(r4)     // Catch: java.lang.Throwable -> L1b
            java.util.ArrayList<X.0ibM> r0 = r3.LIZ     // Catch: java.lang.Throwable -> L1b
            java.lang.Object r2 = kotlin.collections.CollectionsKt.lastOrNull(r0)     // Catch: java.lang.Throwable -> L1b
            X.0ibM r2 = (X.C1252970ibM) r2     // Catch: java.lang.Throwable -> L1b
            if (r2 == 0) goto L19
            long r0 = android.os.SystemClock.uptimeMillis()     // Catch: java.lang.Throwable -> L1b
            r2.LIZ = r0     // Catch: java.lang.Throwable -> L1b
        L19:
            monitor-exit(r3)
            return
        L1b:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1252830ib8.LIZJ(boolean):void");
    }

    public final void LJIIJ(boolean z) {
        synchronized (this) {
            if (this.LJFF == 0) {
                this.LJFF = SystemClock.uptimeMillis() - this.LIZJ;
            }
            if (!z) {
                this.LJI = SystemClock.uptimeMillis() - this.LIZJ;
            }
        }
    }

    public final void LIZ(Activity activity, String str) {
        String str2;
        C1252940ibJ c1252940ibJ;
        synchronized (this) {
            long jUptimeMillis = SystemClock.uptimeMillis() - this.LIZJ;
            C1252820ib7 c1252820ib7LJII = RouteMonitorManager.LJIIJJI.LJII(activity);
            String simpleName = activity.getClass().getSimpleName();
            Intrinsics.checkExpressionValueIsNotNull(simpleName, "activity::class.java.simpleName");
            if (c1252820ib7LJII == null || (str2 = c1252820ib7LJII.LJJI) == null) {
                str2 = "";
            }
            long j = this.LJIIIIZZ;
            this.LJIIIIZZ = 1 + j;
            C1252940ibJ c1252940ibJ2 = new C1252940ibJ(simpleName, str, str2, j, jUptimeMillis);
            if (this.LJII.size() > 0 && (c1252940ibJ = (C1252940ibJ) CollectionsKt___CollectionsKt.lastOrNull((List) this.LJII)) != null) {
                c1252940ibJ.LIZIZ = c1252940ibJ2.LIZ - c1252940ibJ.LIZ;
            }
            this.LJII.add(c1252940ibJ2);
        }
    }
}
