package Y;

import X.C1262440iqd;
import X.C1262450iqe;
import X.C1262470iqg;
import X.InterfaceC1262480iqh;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes21.dex */
public class ARunnableS36S0400000_27 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$1(ARunnableS36S0400000_27 aRunnableS36S0400000_27) {
        C1262440iqd c1262440iqd = (C1262440iqd) aRunnableS36S0400000_27.l0;
        C1262450iqe c1262450iqe = (C1262450iqe) aRunnableS36S0400000_27.l1;
        C1262470iqg c1262470iqg = (C1262470iqg) aRunnableS36S0400000_27.l2;
        InterfaceC1262480iqh interfaceC1262480iqh = (InterfaceC1262480iqh) aRunnableS36S0400000_27.l3;
        c1262440iqd.getClass();
        c1262450iqe.getClass();
        c1262450iqe.LIZLLL = "<PERIODIC>";
        try {
            try {
                c1262470iqg.getClass();
                interfaceC1262480iqh.LIZ(c1262450iqe);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ja.exp2.met5.ta.tas13", "lambda$schedulePeriodicTask$0", "java/lang/Exception", ProfileManager.VERSION);
                C1262440iqd.LIZ(e, c1262450iqe);
            }
        } finally {
            c1262450iqe.LIZIZ = System.currentTimeMillis();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void run$0(Y.ARunnableS36S0400000_27 r12) {
        /*
            java.lang.Object r2 = r12.l0
            android.content.Context r2 = (android.content.Context) r2
            java.lang.Object r10 = r12.l1
            java.util.List r10 = (java.util.List) r10
            java.lang.Object r9 = r12.l2
            java.util.List r9 = (java.util.List) r9
            java.lang.Object r8 = r12.l3
            java.util.List r8 = (java.util.List) r8
            r12 = 0
            com.ss.android.ugc.aweme.framework.services.IRetrofitService r7 = com.ss.android.ugc.aweme.services.RetrofitService.createIRetrofitServicebyMonsterPlugin(r12)
            java.lang.String r0 = "https://rig.bytedance.net"
            com.ss.android.ugc.aweme.framework.services.IRetrofit r1 = r7.createNewRetrofit(r0)
            java.lang.Class<com.ss.android.ugc.aweme.method_trace.MethodTraceLauncher$MethodTraceApi> r0 = com.ss.android.ugc.aweme.method_trace.MethodTraceLauncher.MethodTraceApi.class
            java.lang.Object r5 = r1.create(r0)
            com.ss.android.ugc.aweme.method_trace.MethodTraceLauncher$MethodTraceApi r5 = (com.ss.android.ugc.aweme.method_trace.MethodTraceLauncher.MethodTraceApi) r5
            X.0HFs r1 = X.C442250HFs.LIZIZ(r2)
            java.lang.String r0 = "JENKINS_BUILD_RESULT"
            java.lang.String r6 = r1.LIZ(r0)
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            java.lang.String r4 = "1"
            java.lang.String r3 = "lam17stupdat4"
            java.lang.String r2 = "c.s.a.u.aw.met15.met16"
            r11 = 0
            if (r0 != 0) goto L60
            com.ss.android.ugc.aweme.framework.services.IRetrofit r1 = r7.createNewRetrofit(r6)     // Catch: java.lang.Exception -> L57
            java.lang.Class<com.ss.android.ugc.aweme.method_trace.MethodTraceLauncher$GetMrIdApi> r0 = com.ss.android.ugc.aweme.method_trace.MethodTraceLauncher.GetMrIdApi.class
            java.lang.Object r0 = r1.create(r0)     // Catch: java.lang.Exception -> L57
            com.ss.android.ugc.aweme.method_trace.MethodTraceLauncher$GetMrIdApi r0 = (com.ss.android.ugc.aweme.method_trace.MethodTraceLauncher.GetMrIdApi) r0     // Catch: java.lang.Exception -> L57
            com.google.common.util.concurrent.ListenableFuture r0 = r0.getMrId(r6)     // Catch: java.lang.Exception -> L57
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Exception -> L57
            com.ss.android.ugc.aweme.method_trace.MethodTraceLauncher$BuildInfoStruct r0 = (com.ss.android.ugc.aweme.method_trace.MethodTraceLauncher.BuildInfoStruct) r0     // Catch: java.lang.Exception -> L57
            X.0ikG r0 = r0.a     // Catch: java.lang.Exception -> L57
            if (r0 == 0) goto L60
            java.lang.String r7 = r0.LIZ     // Catch: java.lang.Exception -> L57
            goto L61
        L57:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
        L60:
            r7 = r11
        L61:
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            if (r0 != 0) goto Lf3
            java.util.HashMap r6 = new java.util.HashMap     // Catch: java.lang.Throwable -> Led
            r6.<init>()     // Catch: java.lang.Throwable -> Led
            java.lang.String r1 = "build_uuid"
            java.lang.String r0 = com.bytedance.mt.protector.MethodTrace.sBuildUUID     // Catch: java.lang.Throwable -> Led
            r6.put(r1, r0)     // Catch: java.lang.Throwable -> Led
            java.lang.String r1 = "session_id"
            java.lang.String r0 = com.ss.android.ugc.aweme.method_trace.MethodTraceLauncher.LIZ     // Catch: java.lang.Throwable -> Led
            r6.put(r1, r0)     // Catch: java.lang.Throwable -> Led
            java.lang.String r0 = "device_id"
            r6.put(r0, r11)     // Catch: java.lang.Throwable -> Led
            java.lang.String r0 = "method_trace"
            r6.put(r0, r11)     // Catch: java.lang.Throwable -> Led
            java.lang.String r1 = "version_name"
            X.0I25 r0 = com.ss.android.ugc.aweme.method_trace.MethodTraceLauncher.LIZJ     // Catch: java.lang.Throwable -> Led
            r0.getClass()     // Catch: java.lang.Throwable -> Led
            java.lang.String r0 = "35.5.0"
            r6.put(r1, r0)     // Catch: java.lang.Throwable -> Led
            java.lang.String r1 = "method_sum"
            java.lang.Integer r0 = java.lang.Integer.valueOf(r12)     // Catch: java.lang.Throwable -> Led
            r6.put(r1, r0)     // Catch: java.lang.Throwable -> Led
            java.lang.String r1 = "apm_keys"
            java.lang.Object[] r0 = r10.toArray()     // Catch: java.lang.Throwable -> Led
            r6.put(r1, r0)     // Catch: java.lang.Throwable -> Led
            java.lang.String r1 = "libra_keys"
            java.lang.Object[] r0 = r9.toArray()     // Catch: java.lang.Throwable -> Led
            r6.put(r1, r0)     // Catch: java.lang.Throwable -> Led
            java.lang.String r1 = "settings_keys"
            java.lang.Object[] r0 = r8.toArray()     // Catch: java.lang.Throwable -> Led
            r6.put(r1, r0)     // Catch: java.lang.Throwable -> Led
            java.lang.String r0 = "mr_id"
            r6.put(r0, r7)     // Catch: java.lang.Throwable -> Led
            com.bytedance.iac.iacGen.api.MainStructureApi r0 = X.C156X.LIZ()     // Catch: java.lang.Throwable -> Led
            X.0VsU r0 = r0.LIZIZ()     // Catch: java.lang.Throwable -> Led
            r0.getClass()     // Catch: java.lang.Throwable -> Led
            java.lang.String r1 = "aid"
            r0 = 1128(0x468, float:1.58E-42)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> Led
            r6.put(r1, r0)     // Catch: java.lang.Throwable -> Led
            java.lang.String r1 = "aos"
            java.lang.String r0 = "Android"
            r6.put(r1, r0)     // Catch: java.lang.Throwable -> Led
            com.google.gson.Gson r0 = new com.google.gson.Gson     // Catch: java.lang.Throwable -> Led
            r0.<init>()     // Catch: java.lang.Throwable -> Led
            java.lang.String r1 = r0.toJson(r6)     // Catch: java.lang.Throwable -> Led
            java.lang.String r0 = "application/json; charset=utf-8"
            okhttp3.MediaType r0 = okhttp3.MediaType.parse(r0)     // Catch: java.lang.Throwable -> Led
            okhttp3.RequestBody r0 = okhttp3.RequestBody.create(r0, r1)     // Catch: java.lang.Throwable -> Led
            r5.postMethodTrace(r0)     // Catch: java.lang.Throwable -> Led
            return
        Led:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Throwable"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)
        Lf3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ARunnableS36S0400000_27.run$0(Y.ARunnableS36S0400000_27):void");
    }

    public ARunnableS36S0400000_27(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
    }
}
