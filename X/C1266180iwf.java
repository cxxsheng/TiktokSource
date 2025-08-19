package X;

import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* renamed from: X.0iwf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1266180iwf extends AbstractC1266050iwS {
    public static C1266180iwf LJIIJ;
    public int LJII;
    public boolean LJIIIIZZ;
    public C1266100iwX LJIIIZ;

    @Override // X.AbstractC1266050iwS
    public final void LIZ() {
        if (!this.LJIIIIZZ && this.LJII == 0) {
            this.LJII = 1;
            this.LJIIIIZZ = true;
            ThreadMethodProxy.start(new TransmitThread() { // from class: X.0iwY
                public CallbackRunnable _d_p;

                @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
                public final void run() {
                    try {
                        StackCarrier.replay((IContextGetter) this);
                        LIZLLL();
                    } finally {
                        StackCarrier.restore((IContextGetter) this);
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:35:0x0093  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZLLL() {
                    /*
                        r13 = this;
                        X.0iwf r0 = r13.u
                        X.0iwX r0 = r0.LJIIIZ
                        long r1 = r0.LJIILIIL
                    L6:
                        X.0iwf r3 = r13.u
                        int r0 = r3.LJII
                        r9 = 4
                        r8 = 5
                        if (r0 == r8) goto La8
                        r10 = 1
                        r11 = 0
                        r7 = 2
                        if (r0 > r7) goto La5
                        r0 = 0
                    L14:
                        int r4 = com.bytedance.crash.resource.NativeResourceMonitor.LIZLLL(r0)
                        X.0iwf r12 = r13.u
                        int r0 = r12.LJII
                        if (r0 == r10) goto L95
                        r5 = 4
                        r3 = 3
                        if (r0 == r7) goto L6e
                        if (r0 == r3) goto L57
                        if (r0 != r9) goto L36
                        X.0iwX r0 = r12.LJIIIZ
                        int r0 = r0.LJIIJJI
                        if (r4 <= r0) goto L86
                        com.bytedance.crash.resource.NativeResourceMonitor.LIZJ(r3)
                        X.0iwf r0 = r13.u
                        r0.LJII = r8
                        r0.LJIIIIZZ = r11
                    L36:
                        r3 = 1000(0x3e8, double:4.94E-321)
                        long r1 = java.lang.Math.max(r3, r1)
                        X.0iwf r0 = r13.u     // Catch: java.lang.Throwable -> L4a
                        X.0iwX r0 = r0.LJIIIZ     // Catch: java.lang.Throwable -> L4a
                        long r3 = r0.LJIILIIL     // Catch: java.lang.Throwable -> L4a
                        long r1 = java.lang.Math.max(r1, r3)     // Catch: java.lang.Throwable -> L4a
                        android.os.SystemClock.sleep(r1)     // Catch: java.lang.Throwable -> L4a
                        goto L6
                    L4a:
                        r6 = move-exception
                        java.lang.String r5 = "c.b.cr.res2.fdtrack.FdTrackAdapter$1"
                        java.lang.String r4 = "com_bytedance_crash_resource_fdtrack_FdTrackAdapter$1_fork_by_async_run"
                        java.lang.String r3 = "java/lang/Throwable"
                        java.lang.String r0 = "1"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, r5, r4, r3, r0)
                        goto L6
                    L57:
                        X.0iwX r0 = r12.LJIIIZ
                        int r0 = r0.LJIIJJI
                        if (r4 <= r0) goto L69
                        com.bytedance.crash.resource.NativeResourceMonitor.LIZJ(r7)
                        X.0iwf r0 = r13.u
                        r0.LJII = r9
                        X.0iwX r0 = r0.LJIIIZ
                        long r1 = r0.LJIILIIL
                        goto L36
                    L69:
                        int r0 = r0 / 4
                        if (r4 >= r0) goto L36
                        goto L93
                    L6e:
                        X.0iwX r0 = r12.LJIIIZ
                        int r0 = r0.LJIIJ
                        if (r4 <= r0) goto L80
                        com.bytedance.crash.resource.NativeResourceMonitor.LIZJ(r10)
                        X.0iwf r0 = r13.u
                        r0.LJII = r3
                        X.0iwX r0 = r0.LJIIIZ
                        long r1 = r0.LJIILIIL
                        goto L36
                    L80:
                        int r0 = r0 / 4
                        if (r4 < r0) goto L93
                        long r1 = r1 / r5
                        goto L36
                    L86:
                        com.bytedance.crash.resource.NativeResourceMonitor.LIZJ(r10)
                        X.0iwf r0 = r13.u
                        r0.LJII = r3
                        X.0iwX r0 = r0.LJIIIZ
                        int r0 = r0.LJIIJ
                        if (r4 >= r0) goto L36
                    L93:
                        long r1 = r1 * r5
                        goto L36
                    L95:
                        int r0 = com.bytedance.crash.resource.NativeResourceMonitor.LIZJ(r11)
                        if (r0 == 0) goto La0
                        X.0iwf r0 = r13.u
                        r0.LJII = r8
                        goto L36
                    La0:
                        X.0iwf r0 = r13.u
                        r0.LJII = r7
                        goto L36
                    La5:
                        r0 = 1
                        goto L14
                    La8:
                        X.0iwT r0 = r3.LJ
                        r0.LIZIZ()
                        X.C1264610iu8.LIZ()
                        X.0iwf r0 = r13.u
                        r0.getClass()
                        com.bytedance.crash.resource.NativeResourceMonitor.LIZJ(r9)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1266110iwY.LIZLLL():void");
                }

                {
                    super("npthFdTracker");
                }
            });
        }
    }
}
