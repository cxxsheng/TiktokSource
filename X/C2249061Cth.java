package X;

import Y.AObjectS62S1100000_28;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.AbsOpenResultCallback;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.transfer.RouterSyncSecuidLancet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Cth, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2249061Cth {
    public static C2249061Cth LJFF;
    public final C1B0I LIZ = new C1B0I();
    public static final LinkedHashMap<String, InterfaceC1271760j5f> LIZIZ = new LinkedHashMap<>();
    public static final Set<InterfaceC2249141Ctp> LIZJ = new LinkedHashSet();
    public static final C1256260igf LIZLLL = new C1256250ige<InterfaceC2249151Ctq>() { // from class: X.0igf
    };
    public static volatile boolean LJ = false;
    public static boolean LJI = false;

    public static void LIZLLL() {
        if (LJFF == null) {
            synchronized (C2249061Cth.class) {
                if (LJFF == null) {
                    LJFF = new C2249061Cth();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0040 A[Catch: all -> 0x004f, LOOP:0: B:18:0x003a->B:20:0x0040, LOOP_END, TryCatch #0 {, blocks: (B:17:0x0034, B:18:0x003a, B:20:0x0040, B:21:0x004a, B:22:0x004d, B:13:0x0020, B:14:0x0024, B:16:0x002a), top: B:27:0x0020 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ() {
        /*
            boolean r0 = X.C2249061Cth.LJ
            if (r0 == 0) goto L5
            return
        L5:
            r1 = 0
            java.lang.Class<com.ss.android.ugc.aweme.router.IRouterManagerConfig> r0 = com.ss.android.ugc.aweme.router.IRouterManagerConfig.class
            java.lang.Object r0 = com.ss.android.ugc.MonsterSingleTon.getServiceFromMap(r0, r1)
            if (r0 == 0) goto L1a
            com.ss.android.ugc.aweme.router.IRouterManagerConfig r0 = (com.ss.android.ugc.aweme.router.IRouterManagerConfig) r0
        L10:
            java.util.List r0 = r0.LIZ()
            java.util.LinkedHashMap<java.lang.String, X.0j5f> r2 = X.C2249061Cth.LIZIZ
            monitor-enter(r2)
            if (r0 == 0) goto L34
            goto L20
        L1a:
            com.ss.android.ugc.aweme.launcher.config.impl.RouterManagerConfigImpl r0 = new com.ss.android.ugc.aweme.launcher.config.impl.RouterManagerConfigImpl
            r0.<init>()
            goto L10
        L20:
            java.util.Iterator r1 = r0.iterator()     // Catch: java.lang.Throwable -> L4f
        L24:
            boolean r0 = r1.hasNext()     // Catch: java.lang.Throwable -> L4f
            if (r0 == 0) goto L34
            java.lang.Object r0 = r1.next()     // Catch: java.lang.Throwable -> L4f
            X.1Ctp r0 = (X.InterfaceC2249141Ctp) r0     // Catch: java.lang.Throwable -> L4f
            r0.initialize()     // Catch: java.lang.Throwable -> L4f
            goto L24
        L34:
            java.util.Set<X.1Ctp> r0 = X.C2249061Cth.LIZJ     // Catch: java.lang.Throwable -> L4f
            java.util.Iterator r1 = r0.iterator()     // Catch: java.lang.Throwable -> L4f
        L3a:
            boolean r0 = r1.hasNext()     // Catch: java.lang.Throwable -> L4f
            if (r0 == 0) goto L4a
            java.lang.Object r0 = r1.next()     // Catch: java.lang.Throwable -> L4f
            X.1Ctp r0 = (X.InterfaceC2249141Ctp) r0     // Catch: java.lang.Throwable -> L4f
            r0.initialize()     // Catch: java.lang.Throwable -> L4f
            goto L3a
        L4a:
            r0 = 1
            X.C2249061Cth.LJ = r0     // Catch: java.lang.Throwable -> L4f
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L4f
            return
        L4f:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L4f
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2249061Cth.LIZJ():void");
    }

    public final boolean LJIIIZ(String str) {
        return LJIIJJI(null, str);
    }

    public static void LIZIZ(InterfaceC1271760j5f interfaceC1271760j5f, String str) {
        LinkedHashMap<String, InterfaceC1271760j5f> linkedHashMap = LIZIZ;
        synchronized (linkedHashMap) {
            linkedHashMap.put(str, interfaceC1271760j5f);
        }
    }

    public static void LIZ(Class cls, String str) {
        C2249041Ctf c2249041Ctf = new C2249041Ctf(AppContextManager.INSTANCE.getApplicationContext(), str, cls);
        c2249041Ctf.e = LJI;
        LinkedHashMap<String, InterfaceC1271760j5f> linkedHashMap = LIZIZ;
        synchronized (linkedHashMap) {
            if (linkedHashMap.get(str) == null) {
                linkedHashMap.put(str, c2249041Ctf);
            }
        }
    }

    public final boolean LJI(Activity activity, String str) {
        RouterSyncSecuidLancet.LIZIZ().LIZ(str);
        return LJII(activity, str, new AObjectS62S1100000_28(activity, str, 0));
    }

    public static void LJ(String str, boolean z) throws JSONException {
        String str2;
        try {
            if (TextUtils.isEmpty(str)) {
                str = "empty url";
            }
            JSONObject jSONObject = new JSONObject();
            if (z) {
                str2 = "smartrouter";
            } else {
                str2 = "all";
            }
            jSONObject.put("type", str2);
            jSONObject.put("open_url", str);
            MonitorUtils.monitorEvent("in_app_router_no_matched", null, null, jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ro.rou24", "mo", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00b5, code lost:
    
        LJ(r4, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00b8, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(java.lang.String r7, java.util.HashMap r8) {
        /*
            r6 = this;
            com.ss.android.ugc.aweme.router.IRouterSyncSecuidInvoker r0 = com.ss.android.ugc.aweme.transfer.RouterSyncSecuidLancet.LIZIZ()
            r0.LIZ(r7)
            if (r8 == 0) goto L32
            X.1B0H r3 = new X.1B0H
            r3.<init>(r7)
            java.util.Set r0 = r8.entrySet()
            java.util.Iterator r2 = r0.iterator()
        L16:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L34
            java.lang.Object r0 = r2.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            r3.LIZIZ(r1, r0)
            goto L16
        L32:
            r4 = r7
            goto L38
        L34:
            java.lang.String r4 = r3.LIZJ()
        L38:
            java.lang.String r1 = "launch_log"
            java.lang.String r0 = "run: RouterManager"
            com.ss.android.agilelogger.ALog.i(r1, r0)
            com.bytedance.ies.ugc.appcontext.AppContextManager r1 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r0 = r1.getApplicationContext()
            X.0fe6 r0 = X.C1139350fe6.LIZIZ(r0)
            r0.LJ(r4)
            r0 = 1
            boolean[] r5 = new boolean[r0]
            android.content.Context r0 = r1.getApplicationContext()
            com.bytedance.router.SmartRoute r1 = com.bytedance.router.SmartRouter.buildRoute(r0, r4)
            X.1Ctl r0 = new X.1Ctl
            r0.<init>()
            r1.withCallback(r0)
            r1.open()
            r3 = 0
            boolean r0 = r5[r3]
            if (r0 != 0) goto Lad
            LIZJ()
            X.0igf r1 = X.C2249061Cth.LIZLLL
            X.1Ctq r0 = r1.LIZ()
            if (r0 == 0) goto L7a
            X.1Ctq r0 = r1.LIZ()
            java.lang.String r7 = r0.redirect(r7)
        L7a:
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            if (r0 == 0) goto L81
            return
        L81:
            java.util.LinkedHashMap<java.lang.String, X.0j5f> r0 = X.C2249061Cth.LIZIZ
            java.util.Set r0 = r0.keySet()
            java.util.Iterator r2 = r0.iterator()
        L8b:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lb5
            java.lang.Object r1 = r2.next()
            java.lang.String r1 = (java.lang.String) r1
            boolean r0 = X.C022H.LIZJ(r1, r7)
            if (r0 == 0) goto L8b
            java.util.LinkedHashMap<java.lang.String, X.0j5f> r0 = X.C2249061Cth.LIZIZ
            java.lang.Object r0 = r0.get(r1)
            X.0j5f r0 = (X.InterfaceC1271760j5f) r0
            if (r0 == 0) goto Lb5
            boolean r0 = r0.open(r4)
            r5[r3] = r0
        Lad:
            boolean r0 = r5[r3]
            if (r0 != 0) goto Lb4
            LJ(r4, r3)
        Lb4:
            return
        Lb5:
            LJ(r4, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2249061Cth.LJFF(java.lang.String, java.util.HashMap):void");
    }

    public final boolean LJIIJJI(Context context, String str) {
        RouterSyncSecuidLancet.LIZIZ().LIZ(str);
        ALog.i("launch_log", "run: RouterManager");
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        C1139350fe6.LIZIZ(appContextManager.getApplicationContext()).LJ(str);
        final boolean[] zArr = new boolean[1];
        if (context == null) {
            context = appContextManager.getApplicationContext();
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, str);
        smartRouteBuildRoute.withCallback(new AbsOpenResultCallback() { // from class: X.1Ctk
            @Override // com.bytedance.router.AbsOpenResultCallback, com.bytedance.router.OpenResultCallback
            public final void onSuccess() {
                zArr[0] = true;
            }

            @Override // com.bytedance.router.AbsOpenResultCallback, com.bytedance.router.OpenResultCallback
            public final void onFail(String str2, String str3) throws JSONException {
                zArr[0] = false;
                this.LIZIZ.getClass();
                C2249061Cth.LJ(str2, true);
            }
        });
        smartRouteBuildRoute.open();
        if (!zArr[0]) {
            LIZJ();
            C1256260igf c1256260igf = LIZLLL;
            if (c1256260igf.LIZ() != null) {
                str = c1256260igf.LIZ().redirect(str);
            }
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            Iterator<String> it = LIZIZ.keySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                String next = it.next();
                if (C022H.LIZJ(next, str)) {
                    InterfaceC1271760j5f interfaceC1271760j5f = LIZIZ.get(next);
                    if (interfaceC1271760j5f != null) {
                        zArr[0] = interfaceC1271760j5f.open(str);
                    }
                }
            }
            LJ(str, false);
            return false;
        }
        if (!zArr[0]) {
            LJ(str, false);
        }
        return zArr[0];
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x007d, code lost:
    
        LJ(r7, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0080, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJII(android.app.Activity r6, java.lang.String r7, kotlin.jvm.functions.Function1<java.lang.String, com.bytedance.router.SmartRoute> r8) throws org.json.JSONException {
        /*
            r5 = this;
            java.lang.String r1 = "launch_log"
            java.lang.String r0 = "run: RouterManager"
            com.ss.android.agilelogger.ALog.i(r1, r0)
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r0 = r0.getApplicationContext()
            X.0fe6 r0 = X.C1139350fe6.LIZIZ(r0)
            r0.LJ(r7)
            r0 = 1
            boolean[] r3 = new boolean[r0]
            java.lang.Object r1 = r8.invoke(r7)
            com.bytedance.router.SmartRoute r1 = (com.bytedance.router.SmartRoute) r1
            X.1Ctj r0 = new X.1Ctj
            r0.<init>()
            r1.withCallback(r0)
            r1.open()
            r4 = 0
            boolean r0 = r3[r4]
            if (r0 != 0) goto L73
            LIZJ()
            X.0igf r1 = X.C2249061Cth.LIZLLL
            X.1Ctq r0 = r1.LIZ()
            if (r0 == 0) goto L40
            X.1Ctq r0 = r1.LIZ()
            java.lang.String r7 = r0.redirect(r7)
        L40:
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            if (r0 == 0) goto L47
            return r4
        L47:
            java.util.LinkedHashMap<java.lang.String, X.0j5f> r0 = X.C2249061Cth.LIZIZ
            java.util.Set r0 = r0.keySet()
            java.util.Iterator r2 = r0.iterator()
        L51:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L7d
            java.lang.Object r1 = r2.next()
            java.lang.String r1 = (java.lang.String) r1
            boolean r0 = X.C022H.LIZJ(r1, r7)
            if (r0 == 0) goto L51
            java.util.LinkedHashMap<java.lang.String, X.0j5f> r0 = X.C2249061Cth.LIZIZ
            java.lang.Object r0 = r0.get(r1)
            X.0j5f r0 = (X.InterfaceC1271760j5f) r0
            if (r0 == 0) goto L7d
            boolean r0 = r0.LIZIZ(r6, r7)
            r3[r4] = r0
        L73:
            boolean r0 = r3[r4]
            if (r0 != 0) goto L7a
            LJ(r7, r4)
        L7a:
            boolean r0 = r3[r4]
            return r0
        L7d:
            LJ(r7, r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2249061Cth.LJII(android.app.Activity, java.lang.String, kotlin.jvm.functions.Function1):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0099, code lost:
    
        LJ(r8, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x009c, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIIIZZ(androidx.fragment.app.FragmentActivity r6, android.view.View r7, java.lang.String r8) throws org.json.JSONException {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.router.IRouterSyncSecuidInvoker r0 = com.ss.android.ugc.aweme.transfer.RouterSyncSecuidLancet.LIZIZ()
            r0.LIZ(r8)
            int r0 = r7.getWidth()
            int r1 = r0 / 2
            int r0 = r7.getHeight()
            int r0 = r0 / 2
            r4 = 0
            X.1EAQ r2 = androidx.core.app.ActivityOptionsCompat.LIZJ(r7, r1, r0, r4, r4)
            java.lang.String r1 = "launch_log"
            java.lang.String r0 = "run: RouterManager"
            com.ss.android.agilelogger.ALog.i(r1, r0)
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r0 = r0.getApplicationContext()
            X.0fe6 r0 = X.C1139350fe6.LIZIZ(r0)
            r0.LJ(r8)
            r0 = 1
            boolean[] r3 = new boolean[r0]
            com.bytedance.router.SmartRoute r1 = com.bytedance.router.SmartRouter.buildRoute(r6, r8)
            android.os.Bundle r0 = r2.toBundle()
            r1.withBundleAnimation(r0)
            X.1Ctn r0 = new X.1Ctn
            r0.<init>()
            r1.withCallback(r0)
            r1.open()
            boolean r0 = r3[r4]
            if (r0 != 0) goto L8f
            LIZJ()
            X.0igf r1 = X.C2249061Cth.LIZLLL
            X.1Ctq r0 = r1.LIZ()
            if (r0 == 0) goto L5c
            X.1Ctq r0 = r1.LIZ()
            java.lang.String r8 = r0.redirect(r8)
        L5c:
            boolean r0 = android.text.TextUtils.isEmpty(r8)
            if (r0 == 0) goto L63
            return r4
        L63:
            java.util.LinkedHashMap<java.lang.String, X.0j5f> r0 = X.C2249061Cth.LIZIZ
            java.util.Set r0 = r0.keySet()
            java.util.Iterator r2 = r0.iterator()
        L6d:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L99
            java.lang.Object r1 = r2.next()
            java.lang.String r1 = (java.lang.String) r1
            boolean r0 = X.C022H.LIZJ(r1, r8)
            if (r0 == 0) goto L6d
            java.util.LinkedHashMap<java.lang.String, X.0j5f> r0 = X.C2249061Cth.LIZIZ
            java.lang.Object r0 = r0.get(r1)
            X.0j5f r0 = (X.InterfaceC1271760j5f) r0
            if (r0 == 0) goto L99
            boolean r0 = r0.LIZ(r6, r7, r8)
            r3[r4] = r0
        L8f:
            boolean r0 = r3[r4]
            if (r0 != 0) goto L96
            LJ(r8, r4)
        L96:
            boolean r0 = r3[r4]
            return r0
        L99:
            LJ(r8, r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2249061Cth.LJIIIIZZ(androidx.fragment.app.FragmentActivity, android.view.View, java.lang.String):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x00a1, code lost:
    
        LJ(r10, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00a4, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIJ(android.app.Activity r8, int r9, java.lang.String r10) throws org.json.JSONException {
        /*
            r7 = this;
            com.ss.android.ugc.aweme.router.IRouterSyncSecuidInvoker r0 = com.ss.android.ugc.aweme.transfer.RouterSyncSecuidLancet.LIZIZ()
            r0.LIZ(r10)
            java.lang.String r1 = "launch_log"
            java.lang.String r0 = "run: RouterManager"
            com.ss.android.agilelogger.ALog.i(r1, r0)
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r0 = r0.getApplicationContext()
            X.0fe6 r0 = X.C1139350fe6.LIZIZ(r0)
            r0.LJ(r10)
            r6 = 1
            boolean[] r4 = new boolean[r6]
            com.bytedance.router.SmartRoute r1 = com.bytedance.router.SmartRouter.buildRoute(r8, r10)
            X.1Ctm r0 = new X.1Ctm
            r0.<init>()
            r1.withCallback(r0)
            r1.open(r9)
            r3 = 0
            boolean r0 = r4[r3]
            if (r0 != 0) goto L90
            LIZJ()
            X.0igf r1 = X.C2249061Cth.LIZLLL
            X.1Ctq r0 = r1.LIZ()
            if (r0 == 0) goto L45
            X.1Ctq r0 = r1.LIZ()
            java.lang.String r10 = r0.redirect(r10)
        L45:
            boolean r0 = android.text.TextUtils.isEmpty(r10)
            if (r0 == 0) goto L4c
            return r3
        L4c:
            java.util.LinkedHashMap<java.lang.String, X.0j5f> r0 = X.C2249061Cth.LIZIZ
            java.util.Set r0 = r0.keySet()
            java.util.Iterator r5 = r0.iterator()
        L56:
            boolean r0 = r5.hasNext()
            r2 = 0
            if (r0 == 0) goto La1
            java.lang.Object r1 = r5.next()
            java.lang.String r1 = (java.lang.String) r1
            boolean r0 = X.C022H.LIZJ(r1, r10)
            if (r0 == 0) goto L56
            java.util.LinkedHashMap<java.lang.String, X.0j5f> r0 = X.C2249061Cth.LIZIZ
            java.lang.Object r1 = r0.get(r1)
            X.0j5f r1 = (X.InterfaceC1271760j5f) r1
            if (r1 == 0) goto La1
            boolean r0 = r1 instanceof X.C2249041Ctf
            if (r0 == 0) goto L9a
            X.1Ctf r1 = (X.C2249041Ctf) r1
            X.1Ctg r0 = new X.1Ctg
            r0.<init>()
            r0.LJ = r6
            r0.LIZ = r3
            r0.LIZIZ = r3
            r0.LIZLLL = r3
            r0.LIZJ = r9
            r1.d = r0
            boolean r0 = r1.LIZJ(r8, r2, r10)
            r4[r3] = r0
        L90:
            boolean r0 = r4[r3]
            if (r0 != 0) goto L97
            LJ(r10, r3)
        L97:
            boolean r0 = r4[r3]
            return r0
        L9a:
            boolean r0 = r1.LIZIZ(r8, r10)
            r4[r3] = r0
            goto L90
        La1:
            LJ(r10, r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2249061Cth.LJIIJ(android.app.Activity, int, java.lang.String):boolean");
    }
}
