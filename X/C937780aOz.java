package X;

import android.content.Context;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aOz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C937780aOz {
    public final C937730aOu LIZ;
    public C937730aOu LIZIZ;
    public boolean LIZJ;
    public PthreadHandlerThreadV2 LIZLLL;
    public TransmitHandler LJ;
    public String LJFF;
    public volatile boolean LJI;
    public final RunnableC937790aP0 LJII;

    public final void LIZ() {
        if (this.LIZIZ == null) {
            Context contextLIZ = C937140aNx.LIZ();
            Intrinsics.checkNotNullExpressionValue(contextLIZ, "getContext()");
            this.LIZIZ = new C937730aOu(contextLIZ, "ttlive_sdk_shared_pref_cache_v2_test_mock");
        }
    }

    public final void LIZIZ() {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2;
        this.LIZJ = false;
        this.LJI = false;
        TransmitHandler transmitHandler = this.LJ;
        if (transmitHandler != null) {
            QmiHandler.removeCallbacks2(transmitHandler, this.LJII);
        }
        if (C937100aNt.LIZJ.LJI && (pthreadHandlerThreadV2 = this.LIZLLL) != null) {
            pthreadHandlerThreadV2.quit();
        }
        this.LIZLLL = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0039  */
    /* JADX WARN: Type inference failed for: r0v23, types: [X.0aP0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C937780aOz() {
        /*
            r9 = this;
            r9.<init>()
            X.0aOu r5 = new X.0aOu
            android.content.Context r4 = X.C937140aNx.LIZ()
            java.lang.String r0 = "getContext()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
            android.content.Context r7 = X.C937140aNx.LIZ()
            r8 = 0
            if (r7 == 0) goto L39
            java.lang.String r3 = com.ss.android.common.util.ToolUtils.getCurProcessName(r7)     // Catch: java.lang.Throwable -> L6c
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L6c
            java.lang.String r0 = r7.getPackageName()     // Catch: java.lang.Throwable -> L6c
            r1.append(r0)     // Catch: java.lang.Throwable -> L6c
            java.lang.String r0 = ":mini"
            r1.append(r0)     // Catch: java.lang.Throwable -> L6c
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L6c
            java.lang.String r0 = "processName"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)     // Catch: java.lang.Throwable -> L6c
            r1 = 2
            r0 = 0
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r3, r2, r8, r1, r0)     // Catch: java.lang.Throwable -> L6c
            goto L79
        L39:
            java.util.concurrent.atomic.AtomicBoolean r0 = X.C0IE2.LIZ
            goto L69
        L3c:
            if (r7 == 0) goto L39
            java.util.concurrent.atomic.AtomicBoolean r0 = X.C0IE2.LIZ
            boolean r0 = r0.getAndSet(r2)
            if (r0 != 0) goto L69
            android.content.Context r1 = r7.getApplicationContext()
            boolean r0 = com.ss.android.common.util.ToolUtils.isMainProcess(r1)
            if (r0 == 0) goto L69
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r3 = new com.ss.android.ugc.bytex.async.stack.TransmitHandler
            android.os.Looper r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()
            r3.<init>(r0)
            java.lang.String r0 = "SpRewriterKt_copySettingsForMiniProcessIfNeed"
            com.bytedance.qmi.handler.base.QmiHandler.setName2(r3, r0)
            X.0IE5 r2 = new X.0IE5
            r2.<init>()
            r0 = 120000(0x1d4c0, double:5.9288E-319)
            r3.postDelayed(r2, r0)
        L69:
            java.lang.String r0 = "ttlive_sdk_shared_pref_cache_v2"
            goto L95
        L6c:
            r6 = move-exception
            java.lang.String r3 = "c.b.a.l.co.set.v2.sto1.LocalUpdateManger"
            java.lang.String r2 = "isMiniProcess"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, r3, r2, r1, r0)
            r0 = 0
        L79:
            r2 = 1
            if (r0 == 0) goto L3c
            java.util.concurrent.atomic.AtomicBoolean r0 = X.C0IE2.LIZ
            if (r7 == 0) goto L93
            java.lang.String r0 = "ttlive_sdk_shared_pref_cache_v2_flags"
            android.content.SharedPreferences r0 = com.ss.android.ugc.aweme.keva.KevaSpAopHook.getSharedPreferences(r7, r0, r8)
            android.content.SharedPreferences$Editor r1 = r0.edit()
            java.lang.String r0 = "need_update_for_mini_process"
            android.content.SharedPreferences$Editor r0 = r1.putBoolean(r0, r2)
            r0.apply()
        L93:
            java.lang.String r0 = "ttlive_sdk_shared_pref_cache_v2_for_mini_process"
        L95:
            r5.<init>(r4, r0)
            r9.LIZ = r5
            java.lang.String r0 = "-1"
            r9.LJFF = r0
            X.0aP0 r0 = new X.0aP0
            r0.<init>()
            r9.LJII = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C937780aOz.<init>():void");
    }
}
