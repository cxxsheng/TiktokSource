package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* renamed from: X.0IFT, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IFT {
    public static C0IFT LIZIZ;
    public static boolean LIZJ;
    public C0IFS LIZ;

    public static C0IFT LJ() {
        if (LIZIZ == null) {
            synchronized (C0IFT.class) {
                if (LIZIZ == null) {
                    C0IFT c0ift = new C0IFT();
                    LIZIZ = c0ift;
                    int i = C460320Hud.LIZ;
                    int i2 = C460320Hud.LIZ;
                    c0ift.LIZ = new C0IFS(new C0IFX(i));
                    LIZJ = true;
                }
            }
        }
        return LIZIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0046 A[Catch: all -> 0x004a, TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x000c, B:8:0x0016, B:9:0x001b, B:10:0x0025, B:12:0x0029, B:15:0x003b, B:14:0x0033, B:16:0x0042, B:18:0x0046, B:19:0x0048), top: B:26:0x0003, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJI() {
        /*
            java.lang.Class<X.0IFT> r6 = X.C0IFT.class
            monitor-enter(r6)
            X.0IFT r5 = LJ()     // Catch: java.lang.Throwable -> L4a
            X.0IFS r2 = r5.LIZ     // Catch: java.lang.Throwable -> L4a
            r4 = 0
            if (r2 == 0) goto L42
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r0 = r2.n     // Catch: java.lang.Throwable -> L4a
            r1 = 1024(0x400, float:1.435E-42)
            boolean r0 = com.bytedance.qmi.handler.base.QmiHandler.hasMessages2(r0, r1)     // Catch: java.lang.Throwable -> L4a
            if (r0 == 0) goto L1b
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r0 = r2.n     // Catch: java.lang.Throwable -> L4a
            com.bytedance.qmi.handler.base.QmiHandler.removeMessages2(r0, r1)     // Catch: java.lang.Throwable -> L4a
        L1b:
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r0 = r2.n     // Catch: java.lang.Throwable -> L4a
            r0.sendEmptyMessage(r1)     // Catch: java.lang.Throwable -> L4a
            X.0IFS r3 = r5.LIZ     // Catch: java.lang.Throwable -> L4a
            r3.getClass()     // Catch: java.lang.Throwable -> L4a
            java.io.FileWriter r0 = r3.e     // Catch: java.io.IOException -> L32 java.lang.Throwable -> L4a
            if (r0 == 0) goto L3b
            r0.flush()     // Catch: java.io.IOException -> L32 java.lang.Throwable -> L4a
            java.io.FileWriter r0 = r3.e     // Catch: java.io.IOException -> L32 java.lang.Throwable -> L4a
            r0.close()     // Catch: java.io.IOException -> L32 java.lang.Throwable -> L4a
            goto L3b
        L32:
            r2 = move-exception
            java.lang.String r1 = "openSDK_LOG"
            java.lang.String r0 = "-->closeAppSpecificFileWriter() exception:"
            LIZLLL(r1, r0, r2)     // Catch: java.lang.Throwable -> L4a
        L3b:
            com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2 r0 = r3.f1603m     // Catch: java.lang.Throwable -> L4a
            r0.quit()     // Catch: java.lang.Throwable -> L4a
            r5.LIZ = r4     // Catch: java.lang.Throwable -> L4a
        L42:
            X.0IFT r0 = X.C0IFT.LIZIZ     // Catch: java.lang.Throwable -> L4a
            if (r0 == 0) goto L48
            X.C0IFT.LIZIZ = r4     // Catch: java.lang.Throwable -> L4a
        L48:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L4a
            return
        L4a:
            r0 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L4a
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0IFT.LJI():void");
    }

    public static final void LIZIZ(String str, String str2) {
        LJ().LIZ(2, str, str2, null);
    }

    public static final void LIZJ(String str, String str2) {
        LJ().LIZ(16, str, str2, null);
    }

    public static final void LJFF(String str, String str2) {
        LJ().LIZ(4, str, str2, null);
    }

    public static final void LJII(String str, String str2) {
        LJ().LIZ(1, str, str2, null);
    }

    public static final void LJIIIIZZ(String str, String str2) {
        LJ().LIZ(8, str, str2, null);
    }

    public static final void LIZLLL(String str, String str2, Throwable th) {
        LJ().LIZ(16, str, str2, th);
    }

    public final void LIZ(int i, String str, String str2, Throwable th) {
        C0IFS c0ifs;
        if (LIZJ) {
            String strLIZ = C0IFY.LIZ();
            if (!TextUtils.isEmpty(strLIZ)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strLIZ);
                sb.append(" SDK_VERSION:");
                sb.append("3.5.15.lite");
                String strRelease = StringBuilderCache.release(sb);
                if (this.LIZ == null) {
                    return;
                }
                new C0IFV() { // from class: X.0IFW
                    @Override // X.C0IFV
                    public final void LIZIZ(int i2, Thread thread, long j, String str3, String str4, Throwable th2) {
                    }

                    {
                        int i2 = C460320Hud.LIZ;
                    }
                }.LIZ(32, ThreadMethodProxy.currentThread(), System.currentTimeMillis(), "openSDK_LOG", strRelease, null);
                this.LIZ.LIZ(32, ThreadMethodProxy.currentThread(), System.currentTimeMillis(), "openSDK_LOG", strRelease, null);
                LIZJ = false;
            }
        }
        new C0IFV() { // from class: X.0IFW
            @Override // X.C0IFV
            public final void LIZIZ(int i2, Thread thread, long j, String str3, String str4, Throwable th2) {
            }

            {
                int i2 = C460320Hud.LIZ;
            }
        }.LIZ(i, ThreadMethodProxy.currentThread(), System.currentTimeMillis(), str, str2, th);
        int i2 = C460320Hud.LIZ;
        if (i != (60 & i) || (c0ifs = this.LIZ) == null) {
            return;
        }
        c0ifs.LIZ(i, ThreadMethodProxy.currentThread(), System.currentTimeMillis(), str, str2, th);
    }
}
