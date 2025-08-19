package X;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.LockOptAssetAB;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;

/* renamed from: X.0hli, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1220950hli {
    public static Field LJFF = null;
    public static Field LJI = null;
    public static Field LJII = null;
    public static Field LJIIIIZZ = null;
    public static Method LJIIIZ = null;
    public static Method LJIIJ = null;
    public static volatile boolean LJIIJJI = false;
    public static volatile boolean LJIIL = false;
    public static long LJIILIIL = -1;
    public volatile boolean LIZ;
    public final int LIZLLL;
    public volatile int LJ;
    public volatile int LIZJ = 1;
    public final Map<String, Context> LIZIZ = new ConcurrentHashMap();

    public final void LIZJ() {
        if (!LJIIL && LJI() != 0) {
            ((ConcurrentHashMap) this.LIZIZ).clear();
        }
    }

    public final int LJI() {
        if (this.LJ > -1) {
            return this.LJ;
        }
        this.LJ = LockOptAssetAB.LIZ(this.LIZLLL);
        return this.LJ;
    }

    public final String toString() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AssetLockOpt{page: ");
        int i = this.LIZLLL;
        Lazy lazy = LockOptAssetAB.LIZ;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i != 8) {
                            if (i != 16) {
                                str = "other";
                            } else {
                                str = "Poi";
                            }
                        } else {
                            str = "Live";
                        }
                    } else {
                        str = "Search";
                    }
                } else {
                    str = "Detail";
                }
            } else {
                str = "Main";
            }
        } else {
            str = "App";
        }
        sb.append(str);
        sb.append(", error: ");
        sb.append(LJIIL);
        sb.append(", installed: ");
        sb.append(LJIIJJI);
        sb.append("}");
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ() {
        /*
            boolean r0 = X.C1220950hli.LJIIL
            if (r0 != 0) goto L20
            boolean r0 = X.C1220950hli.LJIIJJI
            if (r0 != 0) goto L20
            java.lang.System.currentTimeMillis()
            java.lang.reflect.Field r0 = X.C1220950hli.LJFF
            r7 = 1
            if (r0 != 0) goto L21
            java.lang.Class<android.content.res.Configuration> r1 = android.content.res.Configuration.class
            java.lang.String r0 = "assetsSeq"
            java.lang.reflect.Field r0 = X.C625102Pe.LIZIZ(r1, r0)
            X.C1220950hli.LJFF = r0
            if (r0 != 0) goto L21
            X.C1220950hli.LJIIL = r7
        L1e:
            X.C1220950hli.LJIIJJI = r7
        L20:
            return
        L21:
            java.lang.reflect.Field r0 = X.C1220950hli.LJI
            if (r0 != 0) goto L34
            java.lang.Class<android.content.res.Resources$Theme> r1 = android.content.res.Resources.Theme.class
            java.lang.String r0 = "mThemeImpl"
            java.lang.reflect.Field r0 = X.C625102Pe.LIZIZ(r1, r0)
            X.C1220950hli.LJI = r0
            if (r0 != 0) goto L34
            X.C1220950hli.LJIIL = r7
            goto L1e
        L34:
            java.lang.reflect.Field r0 = X.C1220950hli.LJII
            java.lang.String r8 = "1"
            java.lang.String r6 = "ins2"
            java.lang.String r5 = "c.s.a.u.aw.op.inf4.ass"
            if (r0 != 0) goto L5f
            java.lang.String r0 = "android.content.res.ResourcesImpl$ThemeImpl"
            java.lang.Class r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(r0)     // Catch: java.lang.ClassNotFoundException -> L53
            if (r1 == 0) goto L5c
            java.lang.String r0 = "mThemeResId"
            java.lang.reflect.Field r0 = X.C625102Pe.LIZIZ(r1, r0)
            X.C1220950hli.LJII = r0
            if (r0 != 0) goto L5f
            X.C1220950hli.LJIIL = r7
            goto L1e
        L53:
            r1 = move-exception
            java.lang.String r0 = "java/lang/ClassNotFoundException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r6, r0, r8)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
        L5c:
            X.C1220950hli.LJIIL = r7
            goto L1e
        L5f:
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 29
            r9 = 0
            java.lang.String r4 = "java/lang/Throwable"
            if (r1 < r0) goto L87
            java.lang.reflect.Method r0 = X.C1220950hli.LJIIIZ
            if (r0 != 0) goto L9a
            java.lang.Class<android.content.pm.ApplicationInfo> r2 = android.content.pm.ApplicationInfo.class
            java.lang.String r1 = "getAllApkPaths"
            java.lang.Class[] r0 = new java.lang.Class[r9]     // Catch: java.lang.Throwable -> L79
            java.lang.reflect.Method r0 = X.C625102Pe.LIZJ(r2, r1, r0)     // Catch: java.lang.Throwable -> L79
            X.C1220950hli.LJIIIZ = r0     // Catch: java.lang.Throwable -> L79
            goto L80
        L79:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r5, r6, r4, r8)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L80:
            java.lang.reflect.Method r0 = X.C1220950hli.LJIIIZ
            if (r0 != 0) goto L9a
            X.C1220950hli.LJIIL = r7
            goto L1e
        L87:
            java.lang.reflect.Field r0 = X.C1220950hli.LJIIIIZZ
            if (r0 != 0) goto L9a
            java.lang.Class<android.content.pm.ApplicationInfo> r1 = android.content.pm.ApplicationInfo.class
            java.lang.String r0 = "sourceDir"
            java.lang.reflect.Field r0 = X.C625102Pe.LIZIZ(r1, r0)
            X.C1220950hli.LJIIIIZZ = r0
            if (r0 != 0) goto L9a
            X.C1220950hli.LJIIL = r7
            goto L1e
        L9a:
            java.lang.reflect.Method r0 = X.C1220950hli.LJIIJ
            if (r0 != 0) goto L1e
            java.lang.Class<android.content.res.AssetManager> r3 = android.content.res.AssetManager.class
            java.lang.String r2 = "addAssetPathAsSharedLibrary"
            java.lang.Class[] r1 = new java.lang.Class[r7]     // Catch: java.lang.Throwable -> Laf
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            r1[r9] = r0     // Catch: java.lang.Throwable -> Laf
            java.lang.reflect.Method r0 = X.C625102Pe.LIZJ(r3, r2, r1)     // Catch: java.lang.Throwable -> Laf
            X.C1220950hli.LJIIJ = r0     // Catch: java.lang.Throwable -> Laf
            goto Lb6
        Laf:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r5, r6, r4, r8)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        Lb6:
            java.lang.reflect.Method r0 = X.C1220950hli.LJIIJ
            if (r0 != 0) goto L1e
            X.C1220950hli.LJIIL = r7
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1220950hli.LIZIZ():void");
    }

    public C1220950hli(int i) {
        this.LJ = -1;
        this.LIZLLL = i;
        if (C1220930hlg.LJ) {
            this.LJ = LockOptAssetAB.LIZ(i);
        }
        if (LJIILIIL == -1) {
            LJIILIIL = ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()).getId();
        }
    }

    public static void LIZ(AssetManager assetManager) {
        PackageInfo currentWebViewPackage;
        ApplicationInfo applicationInfo;
        String[] strArr;
        PackageInfo currentWebViewPackage2;
        ApplicationInfo applicationInfo2;
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            if (LJIIIZ != null && (currentWebViewPackage2 = WebView.getCurrentWebViewPackage()) != null && (applicationInfo2 = currentWebViewPackage2.applicationInfo) != null) {
                try {
                    strArr = (String[]) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LJIIIZ, applicationInfo2, new Object[0]);
                    if (strArr == null) {
                        return;
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.op.inf4.ass", "gwevalapkpat5", "java/lang/Throwable", ProfileManager.VERSION);
                    return;
                }
            } else {
                return;
            }
        } else if (LJIIIIZZ != null && i >= 26 && (currentWebViewPackage = WebView.getCurrentWebViewPackage()) != null && (applicationInfo = currentWebViewPackage.applicationInfo) != null) {
            try {
                String str = (String) LJIIIIZZ.get(applicationInfo);
                if (str != null) {
                    strArr = new String[]{str};
                } else {
                    return;
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.op.inf4.ass", "gwevsodir", "java/lang/Throwable", ProfileManager.VERSION);
                return;
            }
        } else {
            return;
        }
        if (strArr.length > 0) {
            for (String str2 : strArr) {
                Method method = LJIIJ;
                if (method != null) {
                    try {
                        ((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, assetManager, new Object[]{str2})).intValue();
                    } catch (Throwable th3) {
                        CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.op.inf4.ass", "aass1patassha1lib", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            }
        }
    }

    public final Resources LJII(InterfaceC1220940hlh interfaceC1220940hlh) {
        int iLJI;
        String name;
        if (LJIIL || interfaceC1220940hlh == null || (iLJI = LJI()) == 0 || (name = ThreadMethodProxy.currentThread().getName()) == null || TextUtils.equals(name, "main")) {
            return null;
        }
        if (iLJI != 1) {
            if (iLJI != 2) {
                if (iLJI != 3) {
                    return null;
                }
                if (!TextUtils.equals(name, "LegoHandler") && !TextUtils.equals(name, "AsyncInflateHandler")) {
                    return LIZLLL(interfaceC1220940hlh, "other");
                }
                return LIZLLL(interfaceC1220940hlh, name);
            }
            if (!TextUtils.equals(name, "LegoHandler") && !TextUtils.equals(name, "AsyncInflateHandler")) {
                return LIZLLL(interfaceC1220940hlh, "other");
            }
            return LIZLLL(interfaceC1220940hlh, "common");
        }
        return LIZLLL(interfaceC1220940hlh, "other");
    }

    public final Resources.Theme LJIIIIZZ(InterfaceC1220940hlh interfaceC1220940hlh) {
        int iLJI;
        String name;
        if (LJIIL || interfaceC1220940hlh == null || (iLJI = LJI()) == 0) {
            return null;
        }
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        if (threadCurrentThread.getId() == LJIILIIL || (name = threadCurrentThread.getName()) == null) {
            return null;
        }
        if (iLJI != 1) {
            if (iLJI != 2) {
                if (iLJI != 3) {
                    return null;
                }
                if (!TextUtils.equals(name, "LegoHandler") && !TextUtils.equals(name, "AsyncInflateHandler")) {
                    return LJ(interfaceC1220940hlh, "other");
                }
                return LJ(interfaceC1220940hlh, name);
            }
            if (!TextUtils.equals(name, "LegoHandler") && !TextUtils.equals(name, "AsyncInflateHandler")) {
                return LJ(interfaceC1220940hlh, "other");
            }
            return LJ(interfaceC1220940hlh, "common");
        }
        return LJ(interfaceC1220940hlh, "other");
    }

    public final Resources LIZLLL(InterfaceC1220940hlh interfaceC1220940hlh, String str) {
        Context contextLJFF = LJFF(interfaceC1220940hlh, str);
        if (contextLJFF != null) {
            return contextLJFF.getResources();
        }
        return null;
    }

    public final Resources.Theme LJ(InterfaceC1220940hlh interfaceC1220940hlh, String str) {
        Context contextLJFF = LJFF(interfaceC1220940hlh, str);
        if (contextLJFF != null) {
            return contextLJFF.getTheme();
        }
        return null;
    }

    public final Context LJFF(InterfaceC1220940hlh interfaceC1220940hlh, String str) {
        Configuration configuration;
        Context context = null;
        if (LJIIL || interfaceC1220940hlh == null) {
            return null;
        }
        Context context2 = (Context) ((ConcurrentHashMap) this.LIZIZ).get(str);
        if (context2 == null) {
            System.currentTimeMillis();
            Context contextLIZIZ = interfaceC1220940hlh.LIZIZ();
            Resources resourcesLIZJ = interfaceC1220940hlh.LIZJ();
            Resources.Theme themeLIZLLL = interfaceC1220940hlh.LIZLLL();
            if (contextLIZIZ != null && resourcesLIZJ != null && (configuration = resourcesLIZJ.getConfiguration()) != null) {
                try {
                    LIZIZ();
                    if (!LJIIL) {
                        Configuration configuration2 = new Configuration();
                        configuration2.setTo(configuration);
                        int iIntValue = ((Integer) LJFF.get(configuration2)).intValue();
                        int i = this.LIZJ;
                        this.LIZJ = i + 1;
                        LJFF.set(configuration2, Integer.valueOf(iIntValue + i));
                        Context contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext(contextLIZIZ, configuration2);
                        int iIntValue2 = ((Integer) LJII.get(LJI.get(themeLIZLLL))).intValue();
                        if (iIntValue2 <= 0) {
                            LJIIL = true;
                        } else {
                            contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext.setTheme(iIntValue2);
                            if (this.LIZLLL == 0) {
                                if (!this.LIZ) {
                                    this.LIZ = true;
                                    LIZ(resourcesLIZJ.getAssets());
                                }
                                LIZ(contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext.getAssets());
                            }
                            context = contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext;
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.op.inf4.ass", "cct", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    LJIIL = true;
                }
            }
            if (context != null) {
                ((ConcurrentHashMap) this.LIZIZ).put(str, context);
            }
            return context;
        }
        return context2;
    }
}
