package X;

import android.app.Activity;
import com.bytedance.apm6.util.timetask.AsyncTaskManagerType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0jN9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1282600jN9 {
    public static final String LJII = C1282600jN9.class.getSimpleName();
    public volatile boolean LIZ;
    public C1278730jGu LIZIZ;
    public C1282630jNC LIZJ;
    public volatile boolean LIZLLL;
    public long LJ;
    public final C1282610jNA LJFF = new C1282560jN5() { // from class: X.0jNA
        @Override // X.C1282560jN5, X.InterfaceC1283390jOQ
        public final void onBackground(Activity activity) {
            boolean z;
            if (C1284350jPy.LIZ()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("isStopWhenBackground:");
                C1278730jGu c1278730jGu = this.LIZ.LIZIZ;
                if (c1278730jGu != null && c1278730jGu.LIZJ) {
                    z = true;
                } else {
                    z = false;
                }
                sb.append(z);
                C1284320jPv.LIZ("APM-Memory", StringBuilderCache.release(sb));
            }
            C1282600jN9 c1282600jN9 = this.LIZ;
            C1278730jGu c1278730jGu2 = c1282600jN9.LIZIZ;
            if (c1278730jGu2 != null && c1278730jGu2.LIZJ) {
                c1282600jN9.LIZIZ();
            }
        }

        @Override // X.C1282560jN5, X.InterfaceC1283390jOQ
        public final void onFront(Activity activity) {
            boolean z;
            if (C1284350jPy.LIZ()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("isStopWhenBackground:");
                C1278730jGu c1278730jGu = this.LIZ.LIZIZ;
                if (c1278730jGu != null && c1278730jGu.LIZJ) {
                    z = true;
                } else {
                    z = false;
                }
                sb.append(z);
                C1284320jPv.LIZ("APM-Memory", StringBuilderCache.release(sb));
            }
            C1282600jN9 c1282600jN9 = this.LIZ;
            C1278730jGu c1278730jGu2 = c1282600jN9.LIZIZ;
            if (c1278730jGu2 != null && c1278730jGu2.LIZJ) {
                c1282600jN9.LIZ();
            }
        }
    };
    public final List<InterfaceC1270050j2u> LJI = new CopyOnWriteArrayList();

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0jNC] */
    public final synchronized void LIZ() {
        if (!this.LIZLLL) {
            this.LIZLLL = true;
            if (C1284350jPy.LIZ()) {
                C1284320jPv.LIZ("APM-Memory", "start");
            }
            if (this.LIZJ == null) {
                if (C1284350jPy.LIZ()) {
                    C1284320jPv.LIZ("APM-Memory", "scheduleCollectMemory");
                }
                final long j = this.LJ;
                this.LIZJ = new AbstractRunnableC1267520iyp(j) { // from class: X.0jNC
                    public CallbackRunnable _d_p;

                    /* JADX WARN: Code restructure failed: missing block: B:43:0x014d, code lost:
                    
                        r45 = r45 * 1024;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:44:0x0153, code lost:
                    
                        if (r45 <= 0) goto L42;
                     */
                    /* JADX WARN: Removed duplicated region for block: B:9:0x003c  */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void run() throws java.lang.NumberFormatException {
                        /*
                            Method dump skipped, instructions count: 542
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1282630jNC.run():void");
                    }
                };
                C1267510iyo.LIZ(AsyncTaskManagerType.LIGHT_WEIGHT).LJ(this.LIZJ);
            }
        }
    }

    public final synchronized void LIZIZ() {
        if (this.LIZLLL) {
            this.LIZLLL = false;
            if (C1284350jPy.LIZ()) {
                C1284320jPv.LIZ("APM-Memory", "cancelCollectMemory");
            }
            if (this.LIZJ != null) {
                C1267510iyo.LIZ(AsyncTaskManagerType.LIGHT_WEIGHT).LIZJ(this.LIZJ);
                this.LIZJ = null;
            }
        }
    }

    public final synchronized void LIZJ(C1278730jGu c1278730jGu) {
        if (c1278730jGu == null) {
            return;
        }
        this.LIZIZ = c1278730jGu;
        if (C1284350jPy.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateConfig: ");
            sb.append(c1278730jGu);
            C1284320jPv.LIZ("APM-Memory", StringBuilderCache.release(sb));
        }
        if (!c1278730jGu.LJFF) {
            LIZIZ();
            InterfaceC1282620jNB interfaceC1282620jNB = (InterfaceC1282620jNB) C1283360jON.LIZ(InterfaceC1282620jNB.class);
            if (interfaceC1282620jNB != null) {
                interfaceC1282620jNB.LIZIZ(this.LJFF);
            }
            if (C1284350jPy.LIZ()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("isApm6SampleEnable: ");
                sb2.append(c1278730jGu.LJFF);
                C1284320jPv.LIZ("APM-Memory", StringBuilderCache.release(sb2));
            }
            return;
        }
        InterfaceC1282620jNB interfaceC1282620jNB2 = (InterfaceC1282620jNB) C1283360jON.LIZ(InterfaceC1282620jNB.class);
        if (interfaceC1282620jNB2 != null) {
            if (c1278730jGu.LIZJ) {
                interfaceC1282620jNB2.LIZIZ(this.LJFF);
                interfaceC1282620jNB2.LIZ(this.LJFF);
            } else {
                interfaceC1282620jNB2.LIZIZ(this.LJFF);
            }
        }
        long j = c1278730jGu.LIZ * 1000;
        this.LJ = j;
        if (j < 30000) {
            if (C1284350jPy.LIZ()) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("pollingIntervalMillis: ");
                sb3.append(this.LJ);
                C1284320jPv.LIZ("APM-Memory", StringBuilderCache.release(sb3));
            }
            this.LJ = 30000L;
        }
        if (C1284350jPy.LIZ()) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("result pollingIntervalMillis: ");
            sb4.append(this.LJ);
            C1284320jPv.LIZ("APM-Memory", StringBuilderCache.release(sb4));
        }
        C1282630jNC c1282630jNC = this.LIZJ;
        if (c1282630jNC != null && c1282630jNC.getLoopInterval() != this.LJ) {
            LIZIZ();
        }
        LIZ();
        InterfaceC1282660jNF interfaceC1282660jNF = (InterfaceC1282660jNF) C1283360jON.LIZ(InterfaceC1282660jNF.class);
        if (interfaceC1282660jNF != null) {
            interfaceC1282660jNF.start();
        }
    }
}
