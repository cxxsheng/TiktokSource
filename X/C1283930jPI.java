package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedTransferQueue;

/* renamed from: X.0jPI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1283930jPI {
    public static final List<InterfaceC1283960jPL> LIZ = new CopyOnWriteArrayList();
    public static final List<InterfaceC1283970jPM> LIZIZ = new CopyOnWriteArrayList();
    public static final BlockingQueue<InterfaceC1283950jPK> LIZJ = new LinkedTransferQueue();
    public static volatile boolean LIZLLL = false;

    public static void LIZ(InterfaceC1283950jPK interfaceC1283950jPK) {
        if (interfaceC1283950jPK == null) {
            return;
        }
        ((LinkedTransferQueue) LIZJ).offer(interfaceC1283950jPK);
        if (!LIZLLL) {
            synchronized (C1283930jPI.class) {
                if (!LIZLLL) {
                    LIZLLL = true;
                    ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: X.0jPJ
                        public CallbackRunnable _d_p;

                        /* JADX WARN: Code restructure failed: missing block: B:19:0x006b, code lost:
                        
                            if (0 != 0) goto L51;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:20:0x006d, code lost:
                        
                            r10 = ((java.util.concurrent.CopyOnWriteArrayList) X.C1283930jPI.LIZ).iterator();
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:22:0x0079, code lost:
                        
                            if (r10.hasNext() == false) goto L52;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:23:0x007b, code lost:
                        
                            r9 = (X.InterfaceC1283960jPL) r10.next();
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:25:0x0085, code lost:
                        
                            if (r8.isValid() == false) goto L60;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:26:0x0087, code lost:
                        
                            r9.handle(r8);
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:28:0x008f, code lost:
                        
                            if (X.C1284350jPy.LIZ() == false) goto L66;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:29:0x0091, code lost:
                        
                            r1 = "monitorable invalid. ignored. " + r8;
                            r0 = X.C1284320jPv.LIZ;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:30:0x00a4, code lost:
                        
                            if (r0 == null) goto L67;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:31:0x00a6, code lost:
                        
                            r0.w("APM-Monitor", r1);
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:32:0x00aa, code lost:
                        
                            r2 = move-exception;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:33:0x00ab, code lost:
                        
                            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, "c.b.apm6.mon.Monitor$1", "ru", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
                            X.C1284320jPv.LIZJ("APM-Monitor", "monitorableHandler " + r9 + " handle monitorable " + r8 + "failed.", r2);
                         */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void run() {
                            /*
                                r11 = this;
                                java.lang.String r6 = "1"
                                java.lang.String r5 = "java/lang/Throwable"
                                java.lang.String r4 = "ru"
                                java.lang.String r3 = "c.b.apm6.mon.Monitor$1"
                            L8:
                                java.util.concurrent.BlockingQueue<X.0jPK> r0 = X.C1283930jPI.LIZJ     // Catch: java.lang.Throwable -> Ld0
                                java.util.concurrent.LinkedTransferQueue r0 = (java.util.concurrent.LinkedTransferQueue) r0     // Catch: java.lang.Throwable -> Ld0
                                java.lang.Object r8 = r0.take()     // Catch: java.lang.Throwable -> Ld0
                                X.0jPK r8 = (X.InterfaceC1283950jPK) r8     // Catch: java.lang.Throwable -> Ld0
                                java.util.List<X.0jPM> r0 = X.C1283930jPI.LIZIZ     // Catch: java.lang.Throwable -> Ld0
                                java.util.concurrent.CopyOnWriteArrayList r0 = (java.util.concurrent.CopyOnWriteArrayList) r0     // Catch: java.lang.Throwable -> Ld0
                                java.util.Iterator r10 = r0.iterator()     // Catch: java.lang.Throwable -> Ld0
                                r9 = 0
                            L1b:
                                boolean r0 = r10.hasNext()     // Catch: java.lang.Throwable -> Ld0
                                java.lang.String r7 = "APM-Monitor"
                                if (r0 == 0) goto L6b
                                java.lang.Object r2 = r10.next()     // Catch: java.lang.Throwable -> Ld0
                                X.0jPM r2 = (X.InterfaceC1283970jPM) r2     // Catch: java.lang.Throwable -> Ld0
                                boolean r0 = r2.LIZ()     // Catch: java.lang.Throwable -> L5b
                                if (r0 == 0) goto L1b
                                r9 = 1
                                boolean r0 = X.C1284350jPy.LIZ()     // Catch: java.lang.Throwable -> L5b
                                if (r0 == 0) goto L8
                                java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5b
                                r1.<init>()     // Catch: java.lang.Throwable -> L5b
                                java.lang.String r0 = "monitorable intercepted by "
                                r1.append(r0)     // Catch: java.lang.Throwable -> L5b
                                java.lang.Class r0 = r2.getClass()     // Catch: java.lang.Throwable -> L5b
                                r1.append(r0)     // Catch: java.lang.Throwable -> L5b
                                java.lang.String r0 = " content: "
                                r1.append(r0)     // Catch: java.lang.Throwable -> L5b
                                r1.append(r8)     // Catch: java.lang.Throwable -> L5b
                                java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L5b
                                X.0jPw r0 = X.C1284320jPv.LIZ     // Catch: java.lang.Throwable -> L5b
                                if (r0 == 0) goto L8
                                r0.w(r7, r1)     // Catch: java.lang.Throwable -> L5b
                                goto L8
                            L5b:
                                r1 = move-exception
                                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> Ld0
                                boolean r0 = X.C1284350jPy.LIZ()     // Catch: java.lang.Throwable -> Ld0
                                if (r0 == 0) goto L1b
                                java.lang.String r0 = "interceptor throws a Throwable"
                                X.C1284320jPv.LIZJ(r7, r0, r1)     // Catch: java.lang.Throwable -> Ld0
                                goto L1b
                            L6b:
                                if (r9 != 0) goto L8
                                java.util.List<X.0jPL> r0 = X.C1283930jPI.LIZ     // Catch: java.lang.Throwable -> Ld0
                                java.util.concurrent.CopyOnWriteArrayList r0 = (java.util.concurrent.CopyOnWriteArrayList) r0     // Catch: java.lang.Throwable -> Ld0
                                java.util.Iterator r10 = r0.iterator()     // Catch: java.lang.Throwable -> Ld0
                            L75:
                                boolean r0 = r10.hasNext()     // Catch: java.lang.Throwable -> Ld0
                                if (r0 == 0) goto L8
                                java.lang.Object r9 = r10.next()     // Catch: java.lang.Throwable -> Ld0
                                X.0jPL r9 = (X.InterfaceC1283960jPL) r9     // Catch: java.lang.Throwable -> Ld0
                                boolean r0 = r8.isValid()     // Catch: java.lang.Throwable -> Laa
                                if (r0 == 0) goto L8b
                                r9.handle(r8)     // Catch: java.lang.Throwable -> Laa
                                goto L75
                            L8b:
                                boolean r0 = X.C1284350jPy.LIZ()     // Catch: java.lang.Throwable -> Laa
                                if (r0 == 0) goto L75
                                java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Laa
                                r1.<init>()     // Catch: java.lang.Throwable -> Laa
                                java.lang.String r0 = "monitorable invalid. ignored. "
                                r1.append(r0)     // Catch: java.lang.Throwable -> Laa
                                r1.append(r8)     // Catch: java.lang.Throwable -> Laa
                                java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> Laa
                                X.0jPw r0 = X.C1284320jPv.LIZ     // Catch: java.lang.Throwable -> Laa
                                if (r0 == 0) goto L75
                                r0.w(r7, r1)     // Catch: java.lang.Throwable -> Laa
                                goto L75
                            Laa:
                                r2 = move-exception
                                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> Ld0
                                java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Ld0
                                r1.<init>()     // Catch: java.lang.Throwable -> Ld0
                                java.lang.String r0 = "monitorableHandler "
                                r1.append(r0)     // Catch: java.lang.Throwable -> Ld0
                                r1.append(r9)     // Catch: java.lang.Throwable -> Ld0
                                java.lang.String r0 = " handle monitorable "
                                r1.append(r0)     // Catch: java.lang.Throwable -> Ld0
                                r1.append(r8)     // Catch: java.lang.Throwable -> Ld0
                                java.lang.String r0 = "failed."
                                r1.append(r0)     // Catch: java.lang.Throwable -> Ld0
                                java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> Ld0
                                X.C1284320jPv.LIZJ(r7, r0, r2)     // Catch: java.lang.Throwable -> Ld0
                                goto L75
                            Ld0:
                                r2 = move-exception
                                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r3, r4, r5, r6)
                                java.lang.String r1 = "APM"
                                java.lang.String r0 = "Oh, Damn it!!!"
                                X.C1284320jPv.LIZJ(r1, r0, r2)
                                goto L8
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1283940jPJ.run():void");
                        }
                    }, "APM-Monitor"));
                }
            }
        }
    }
}
