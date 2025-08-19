package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0iv7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1265220iv7 implements Thread.UncaughtExceptionHandler {
    public static volatile boolean LIZLLL;
    public static volatile boolean LJ;
    public static final ArrayList<AbstractC1266770ixc> LJFF = new ArrayList<>();
    public static boolean LJI;
    public final C1265230iv8 LIZJ;
    public final AtomicBoolean LIZIZ = new AtomicBoolean(false);
    public final Thread.UncaughtExceptionHandler LIZ = Thread.getDefaultUncaughtExceptionHandler();

    public C1265220iv7(C1265230iv8 c1265230iv8) {
        this.LIZJ = c1265230iv8;
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    public static int LIZIZ(Thread thread, Throwable th) {
        int i = 0;
        int iLIZIZ = 0;
        while (true) {
            ArrayList<AbstractC1266770ixc> arrayList = LJFF;
            if (i >= arrayList.size()) {
                break;
            }
            try {
                try {
                    iLIZIZ |= arrayList.get(i).LIZIZ();
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.cr.cr.JavaCrashHandler", "ignoreTag", "java/lang/Throwable", ProfileManager.VERSION);
                }
                i++;
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.b.cr.cr.JavaCrashHandler", "ignoreTag", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return iLIZIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003e A[Catch: all -> 0x004a, TryCatch #2 {, blocks: (B:9:0x0019, B:15:0x002f, B:14:0x002c, B:21:0x0048, B:20:0x0045, B:18:0x003e, B:17:0x0033, B:4:0x0002, B:6:0x000b, B:11:0x0021, B:12:0x0027), top: B:26:0x0002, inners: #0, #1, #3 }] */
    @Override // java.lang.Thread.UncaughtExceptionHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void uncaughtException(java.lang.Thread r8, java.lang.Throwable r9) {
        /*
            r7 = this;
            monitor-enter(r7)
            r6 = 0
            java.util.concurrent.atomic.AtomicBoolean r1 = r7.LIZIZ     // Catch: java.lang.Throwable -> L32
            r0 = 1
            boolean r0 = r1.compareAndSet(r6, r0)     // Catch: java.lang.Throwable -> L32
            if (r0 == 0) goto L3e
            boolean r0 = r7.LIZ(r8, r9)     // Catch: java.lang.Throwable -> L32
            if (r0 == 0) goto L3e
            java.lang.String r5 = "1"
            java.lang.String r4 = "java/lang/Throwable"
            java.lang.String r3 = "afterIgnore"
            java.lang.String r2 = "c.b.cr.cr.JavaCrashHandler"
        L19:
            java.util.ArrayList<X.0ixc> r1 = X.C1265220iv7.LJFF     // Catch: java.lang.Throwable -> L4a
            int r0 = r1.size()     // Catch: java.lang.Throwable -> L4a
            if (r6 >= r0) goto L48
            java.lang.Object r0 = r1.get(r6)     // Catch: java.lang.Throwable -> L44
            X.0ixc r0 = (X.AbstractC1266770ixc) r0     // Catch: java.lang.Throwable -> L44
            r0.LIZ()     // Catch: java.lang.Throwable -> L2b
            goto L2f
        L2b:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r5)     // Catch: java.lang.Throwable -> L4a
        L2f:
            int r6 = r6 + 1
            goto L19
        L32:
            r4 = move-exception
            java.lang.String r3 = "c.b.cr.cr.JavaCrashHandler"
            java.lang.String r2 = "unc3exc"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L4a
        L3e:
            java.lang.Thread$UncaughtExceptionHandler r0 = r7.LIZ     // Catch: java.lang.Throwable -> L4a
            r0.uncaughtException(r8, r9)     // Catch: java.lang.Throwable -> L4a
            goto L48
        L44:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r5)     // Catch: java.lang.Throwable -> L4a
        L48:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L4a
            return
        L4a:
            r0 = move-exception
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L4a
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1265220iv7.uncaughtException(java.lang.Thread, java.lang.Throwable):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x024d A[Catch: all -> 0x0270, TRY_LEAVE, TryCatch #4 {all -> 0x0270, blocks: (B:99:0x0247, B:101:0x024d), top: B:190:0x0247 }] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0287 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:204:0x02db A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01db A[Catch: all -> 0x01f6, LOOP:1: B:80:0x01d7->B:82:0x01db, LOOP_END, TryCatch #8 {all -> 0x01f6, blocks: (B:79:0x01a2, B:82:0x01db, B:83:0x01e6, B:85:0x01ec, B:86:0x01f2), top: B:198:0x01a2 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01ec A[Catch: all -> 0x01f6, TryCatch #8 {all -> 0x01f6, blocks: (B:79:0x01a2, B:82:0x01db, B:83:0x01e6, B:85:0x01ec, B:86:0x01f2), top: B:198:0x01a2 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0230 A[Catch: all -> 0x0236, TRY_LEAVE, TryCatch #7 {all -> 0x0236, blocks: (B:91:0x022a, B:93:0x0230), top: B:196:0x022a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(java.lang.Thread r28, java.lang.Throwable r29) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 886
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1265220iv7.LIZ(java.lang.Thread, java.lang.Throwable):boolean");
    }
}
