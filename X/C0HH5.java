package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.bdinstall.BDInstallProvider;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0HH5, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HH5 {
    public static final Map<String, String> LIZJ = new ConcurrentHashMap();
    public static final Map<String, List<C0HH9>> LIZLLL = new ConcurrentHashMap();
    public static final C0HH8 LJ = new AbstractC442510HGs<C0HH5>() { // from class: X.0HH8
        @Override // X.AbstractC442510HGs
        public final C0HH5 LIZ(Object[] objArr) {
            return new C0HH5((Context) objArr[0]);
        }
    };
    public final Context LIZ;
    public final AtomicBoolean LIZIZ = new AtomicBoolean(false);

    public C0HH5(Context context) {
        this.LIZ = context;
    }

    public static C0HH5 LIZ(Context context) {
        return LJ.LIZIZ(context);
    }

    public final void LIZJ(final String str, String str2, String str3) {
        try {
            SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(this.LIZ, "ug_install_op_pref", 0).edit();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append("_");
            sb.append(str);
            editorEdit.putString(StringBuilderCache.release(sb), str3).apply();
            Uri contentUri = BDInstallProvider.getContentUri(this.LIZ, "install_info_change");
            if (contentUri == null) {
                return;
            }
            final Uri uriBuild = contentUri.buildUpon().appendQueryParameter("key", str2).appendQueryParameter("aid", str).appendQueryParameter("value", str3).build();
            final int[] iArr = new int[1];
            new Runnable() { // from class: X.0HH7
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        this.d.LIZ.getContentResolver().notifyChange(uriBuild, null);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.bdinstall.SubpSyncManager$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        int[] iArr2 = iArr;
                        int i = iArr2[0] + 1;
                        iArr2[0] = i;
                        if (i <= 4) {
                            C0I9Q.LIZ(this + "retry " + iArr[0] + " times after 1 second");
                            C442550HGw.LIZIZ(str).postDelayed(this, 1000L);
                        }
                    }
                }
            }.run();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdinstall.SubpSyncManager", "sendSubpEvent", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            C0I9Q.LIZJ("sendSubpEvent error", e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(java.lang.String r14, java.lang.String r15, X.C0HH9 r16) {
        /*
            r13 = this;
            java.util.concurrent.atomic.AtomicBoolean r0 = r13.LIZIZ
            r4 = 0
            r3 = 1
            boolean r0 = r0.compareAndSet(r4, r3)
            if (r0 == 0) goto L70
            android.content.Context r1 = r13.LIZ
            java.lang.String r0 = "install_info_change"
            android.net.Uri r2 = com.bytedance.bdinstall.BDInstallProvider.getContentUri(r1, r0)
            if (r2 == 0) goto L70
            android.content.Context r0 = r13.LIZ
            android.content.ContentResolver r9 = r0.getContentResolver()
            X.0HH6 r1 = new X.0HH6
            java.util.Map<java.lang.String, android.os.Handler> r0 = X.C442550HGw.LIZLLL
            java.lang.String r0 = X.C442550HGw.LIZ(r0)
            android.os.Handler r0 = X.C442550HGw.LIZIZ(r0)
            r1.<init>(r0)
            com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier.captureAndSet(r1)
            r5 = 100600(0x188f8, float:1.4097E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r5, r9)
            if (r0 != 0) goto L77
            r0 = 3
            java.lang.Object[] r10 = new java.lang.Object[r0]
            r10[r4] = r2
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r10[r3] = r0
            r0 = 2
            r10[r0] = r1
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r5, r9, r10)
            if (r0 != 0) goto L77
            com.bytedance.helios.statichook.api.HeliosApiHook r5 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r5.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r12 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V"
            r12.<init>(r4, r0)
            r0 = 1720803292(0x66915fdc, float:3.432557E23)
            r12.setHashTokenValue(r0)
            r12.psm = r4
            r6 = 100600(0x188f8, float:1.4097E-40)
            java.lang.String r7 = "android/content/ContentResolver"
            java.lang.String r8 = "registerContentObserver"
            java.lang.String r11 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r5.preInvoke(r6, r7, r8, r9, r10, r11, r12)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L77
        L70:
            boolean r0 = android.text.TextUtils.isEmpty(r15)
            if (r0 == 0) goto L7b
            return
        L77:
            r9.registerContentObserver(r2, r3, r1)
            goto L70
        L7b:
            monitor-enter(r13)
            java.util.Map<java.lang.String, java.util.List<X.0HH9>> r1 = X.C0HH5.LIZLLL     // Catch: java.lang.Throwable -> Le1
            r0 = r1
            java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0     // Catch: java.lang.Throwable -> Le1
            java.lang.Object r0 = r0.get(r15)     // Catch: java.lang.Throwable -> Le1
            java.util.List r0 = (java.util.List) r0     // Catch: java.lang.Throwable -> Le1
            if (r0 != 0) goto L93
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Le1
            r0.<init>()     // Catch: java.lang.Throwable -> Le1
            java.util.concurrent.ConcurrentHashMap r1 = (java.util.concurrent.ConcurrentHashMap) r1     // Catch: java.lang.Throwable -> Le1
            r1.put(r15, r0)     // Catch: java.lang.Throwable -> Le1
        L93:
            r3 = r16
            r0.add(r3)     // Catch: java.lang.Throwable -> Le1
            java.util.Map<java.lang.String, java.lang.String> r1 = X.C0HH5.LIZJ     // Catch: java.lang.Throwable -> Le1
            r0 = r1
            java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0     // Catch: java.lang.Throwable -> Le1
            boolean r0 = r0.containsKey(r15)     // Catch: java.lang.Throwable -> Le1
            if (r0 == 0) goto Lb2
            java.util.concurrent.ConcurrentHashMap r1 = (java.util.concurrent.ConcurrentHashMap) r1     // Catch: java.lang.Throwable -> Le1
            java.lang.Object r0 = r1.get(r15)     // Catch: java.lang.Throwable -> Le1
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> Le1
            if (r3 == 0) goto Lb0
            r3.LIZ(r0, r14)     // Catch: java.lang.Throwable -> Le1
        Lb0:
            monitor-exit(r13)     // Catch: java.lang.Throwable -> Le1
            return
        Lb2:
            android.content.Context r2 = r13.LIZ     // Catch: java.lang.Throwable -> Le1
            java.lang.String r1 = "ug_install_op_pref"
            r0 = 0
            android.content.SharedPreferences r2 = com.ss.android.ugc.aweme.keva.KevaSpAopHook.getSharedPreferences(r2, r1, r0)     // Catch: java.lang.Throwable -> Le1
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Le1
            r1.append(r15)     // Catch: java.lang.Throwable -> Le1
            java.lang.String r0 = "_"
            r1.append(r0)     // Catch: java.lang.Throwable -> Le1
            r1.append(r14)     // Catch: java.lang.Throwable -> Le1
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Le1
            r0 = 0
            java.lang.String r1 = r2.getString(r1, r0)     // Catch: java.lang.Throwable -> Le1
            boolean r0 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> Le1
            if (r0 != 0) goto Ldf
            if (r3 == 0) goto Ldf
            r3.LIZ(r1, r14)     // Catch: java.lang.Throwable -> Le1
        Ldf:
            monitor-exit(r13)     // Catch: java.lang.Throwable -> Le1
            return
        Le1:
            r0 = move-exception
            monitor-exit(r13)     // Catch: java.lang.Throwable -> Le1
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0HH5.LIZIZ(java.lang.String, java.lang.String, X.0HH9):void");
    }
}
