package X;

import android.app.Application;
import android.os.Looper;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.reparo.core.ClassModifier;
import com.bytedance.reparo.core.WandTrick;
import com.bytedance.reparo.core.exception.JavaLoadException;
import com.bytedance.reparo.core.exception.PatchException;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1G7g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2331291G7g extends AbstractC2331471G7y<C2331301G7h> {
    public static C1G8C LIZJ;
    public C2331301G7h LIZIZ;

    public C2331291G7g(C1G7Q c1g7q) {
        super(c1g7q);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1G7o, X.1G7s] */
    public static void LIZ(final C2331301G7h c2331301G7h, final AbstractC2331411G7s abstractC2331411G7s, final C2331441G7v c2331441G7v) {
        final ?? r0 = new AbstractC2331411G7s() { // from class: X.1G7o
            /* JADX WARN: Removed duplicated region for block: B:17:0x0049  */
            @Override // X.AbstractC2331411G7s
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final int LIZ() throws java.lang.NoSuchMethodException, java.lang.SecurityException {
                /*
                    r6 = this;
                    java.lang.String r5 = "hotfix"
                    int r1 = android.os.Build.VERSION.SDK_INT
                    r0 = 24
                    if (r1 < r0) goto L41
                    r3 = 0
                    java.lang.String r0 = "com.bytedance.common.jato.jit.JitBlock"
                    java.lang.Class r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(r0)     // Catch: java.lang.Exception -> L25
                    if (r2 == 0) goto L41
                    java.lang.String r1 = "lightJitBlockStart"
                    java.lang.Class[] r0 = new java.lang.Class[r3]     // Catch: java.lang.Exception -> L23
                    r2.getDeclaredMethod(r1, r0)     // Catch: java.lang.Exception -> L23
                    java.lang.String r1 = "lightJitBlockStop"
                    java.lang.Class[] r0 = new java.lang.Class[r3]     // Catch: java.lang.Exception -> L23
                    java.lang.reflect.Method r1 = r2.getDeclaredMethod(r1, r0)     // Catch: java.lang.Exception -> L23
                    if (r1 == 0) goto L41
                    goto L37
                L23:
                    r4 = move-exception
                    goto L26
                L25:
                    r4 = move-exception
                L26:
                    java.lang.String r3 = "c.b.reparo.co.loa6.JavaLoader$1"
                    java.lang.String r2 = "ru"
                    java.lang.String r1 = "java/lang/Exception"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                    java.lang.String r0 = "JitBlock class not found"
                    X.C2331381G7p.LJ(r5, r0)
                    goto L41
                L37:
                    java.lang.String r0 = "stop JitBlock"
                    X.C2331381G7p.LJ(r5, r0)
                    java.lang.Object[] r0 = new java.lang.Object[r3]
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r1, r2, r0)
                L41:
                    X.1G7s r0 = r1
                    boolean r0 = r0.LIZJ()
                    if (r0 == 0) goto L56
                    X.1G7h r1 = r3
                    r1.getClass()
                    r0 = 1
                    r1.LIZ = r0
                    X.1G7a r0 = r2
                    r0.LIZLLL()
                L56:
                    X.1G7s r0 = r1
                    int r0 = r0.LIZ
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2331371G7o.LIZ():int");
            }

            @Override // X.AbstractC2331411G7s
            public final boolean LIZIZ(int i) {
                return abstractC2331411G7s.LIZIZ(i);
            }
        };
        Runnable runnable = new Runnable() { // from class: X.1G7n
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                for (int i = 0; i < 5; i++) {
                    try {
                        if (!r0.LIZJ()) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("doRetryTask times ");
                            sb.append(i);
                            C2331381G7p.LIZJ("hotfix", StringBuilderCache.release(sb));
                            SystemClock.sleep(5000L);
                        } else {
                            return;
                        }
                    } catch (PatchException e) {
                        CatcherTrace.reportThrowable(e, "c.b.reparo.co.loa6.JavaLoader$2", "ru", "com/bytedance/reparo/core/exception/PatchException", ProfileManager.VERSION);
                        C2331391G7q.LIZJ("reparo", e);
                        c2331441G7v.LIZ(e);
                        return;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.reparo.co.loa6.JavaLoader$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        C2331391G7q.LIZJ("reparo", th);
                        c2331441G7v.LIZ(new JavaLoadException(String.format("load java patch %s failed.", c2331301G7h.LIZIZ.getAbsolutePath()), th, 103));
                        return;
                    }
                }
                C2331231G7a c2331231G7a = c2331441G7v;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Retry load java patch \"%s\" failed, code =");
                sb2.append(r0.LIZ);
                c2331231G7a.LIZ(new JavaLoadException(String.format(StringBuilderCache.release(sb2), c2331301G7h.LIZIZ.getAbsolutePath()), 105));
            }
        };
        if (r0.LIZJ()) {
            return;
        }
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
            C1G81.LIZ().execute(runnable);
        } else {
            runnable.run();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v7, types: [X.1G7s] */
    public final void LIZIZ(C2331301G7h c2331301G7h, C2331441G7v c2331441G7v, C1G7H c1g7h) {
        AbstractC2331411G7s abstractC2331411G7sLIZ;
        String strLIZ = "java/lang/Throwable";
        try {
            WandTrick wandTrickLIZLLL = WandTrick.LIZLLL();
            C1G7Q c1g7q = this.LIZ;
            Application application = c1g7q.LIZ;
            boolean z = c1g7q.LJI;
            C2331311G7i c2331311G7i = c2331301G7h.LIZJ;
            strLIZ = wandTrickLIZLLL.LIZ(application, z, c2331311G7i.LIZ, c2331311G7i.LIZIZ, c2331311G7i.LIZJ, c2331311G7i.LIZLLL, c1g7h, c2331301G7h.LIZLLL);
            abstractC2331411G7sLIZ = strLIZ;
        } catch (ClassModifier.ClassVerifingException e) {
            CatcherTrace.reportThrowable(e, "c.b.reparo.co.loa6.JavaLoader", "loadPatchInternal", "com/bytedance/reparo/core/ClassModifier$ClassVerifingException", ProfileManager.VERSION);
            try {
                WandTrick wandTrickLIZLLL2 = WandTrick.LIZLLL();
                C1G7Q c1g7q2 = this.LIZ;
                Application application2 = c1g7q2.LIZ;
                boolean z2 = c1g7q2.LJI;
                C2331311G7i c2331311G7i2 = c2331301G7h.LIZJ;
                abstractC2331411G7sLIZ = wandTrickLIZLLL2.LIZ(application2, z2, c2331311G7i2.LIZ, c2331311G7i2.LIZIZ, c2331311G7i2.LIZJ, c2331311G7i2.LIZLLL, c1g7h, c2331301G7h.LIZLLL);
            } catch (PatchException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.reparo.co.loa6.JavaLoader", "loadPatchInternal", "com/bytedance/reparo/core/exception/PatchException", ProfileManager.VERSION);
                throw e2;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.reparo.co.loa6.JavaLoader", "loadPatchInternal", strLIZ, ProfileManager.VERSION);
                throw new JavaLoadException(String.format("load java patch %s failed2.", c2331301G7h.LIZIZ.getAbsolutePath()), th, 103);
            }
        } catch (PatchException e3) {
            CatcherTrace.reportThrowable(e3, "c.b.reparo.co.loa6.JavaLoader", "loadPatchInternal", "com/bytedance/reparo/core/exception/PatchException", ProfileManager.VERSION);
            throw e3;
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.reparo.co.loa6.JavaLoader", "loadPatchInternal", strLIZ, ProfileManager.VERSION);
            throw new JavaLoadException(String.format("load java patch %s failed.", c2331301G7h.LIZIZ.getAbsolutePath()), th2, 103);
        }
        try {
            LIZ(c2331301G7h, abstractC2331411G7sLIZ, c2331441G7v);
            this.LIZIZ = c2331301G7h;
        } catch (PatchException e4) {
            CatcherTrace.reportThrowable(e4, "c.b.reparo.co.loa6.JavaLoader", "loadPatchInternal", "com/bytedance/reparo/core/exception/PatchException", ProfileManager.VERSION);
            throw e4;
        } catch (Exception e5) {
            CatcherTrace.reportThrowable(e5, "c.b.reparo.co.loa6.JavaLoader", "loadPatchInternal", "java/lang/Exception", ProfileManager.VERSION);
            throw new JavaLoadException(String.format("load java patch %s failed.", c2331301G7h.LIZIZ.getAbsolutePath()), e5, 103);
        }
    }
}
