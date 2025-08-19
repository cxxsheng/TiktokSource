package X;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.RouteMonitorManager;
import com.ss.android.ugc.route_monitor.utils.Logger;
import java.io.File;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0icK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractC1253570icK {
    public JSONObject LIZ = new JSONObject();
    public File LIZIZ;
    public File LIZJ;
    public final Executor LIZLLL;

    public boolean LIZIZ(JSONObject jSONObject) {
        return true;
    }

    public abstract String LIZLLL();

    public abstract String LJ();

    public String LJFF() {
        return "route_monitor_data.json";
    }

    public AbstractC1253570icK() {
        ExecutorService executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
        Intrinsics.checkExpressionValueIsNotNull(executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor, "Executors.newSingleThreadExecutor()");
        this.LIZLLL = executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor;
    }

    public JSONObject LIZ(JSONObject jSONObject) throws JSONException {
        if (jSONObject.optInt("report_reason", -1) != 0) {
            jSONObject.put("report_reason", 0);
        }
        return jSONObject;
    }

    public final void LJI(final Context context) {
        this.LIZIZ = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), LJ());
        File file = this.LIZIZ;
        if (file == null) {
            Intrinsics.throwUninitializedPropertyAccessException("localDataSaveDir");
        }
        this.LIZJ = new File(file, LJFF());
        this.LIZLLL.execute(new Runnable() { // from class: X.0icL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                JSONObject jSONObjectOptJSONObject;
                C1253590icM.LIZJ.LIZIZ(context);
                try {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    File file2 = this.a.LIZJ;
                    if (file2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("localDataSaveFile");
                    }
                    String strLIZ = C0HL2.LIZ(file2);
                    if (strLIZ == null || strLIZ.length() == 0) {
                        strLIZ = "{}";
                    }
                    synchronized (this.a) {
                        this.a.LIZ = new JSONObject(strLIZ);
                        Iterator<String> itKeys = this.a.LIZ.keys();
                        Intrinsics.checkExpressionValueIsNotNull(itKeys, "localDataJson.keys()");
                        while (itKeys.hasNext()) {
                            String routeSession = itKeys.next();
                            try {
                                Intrinsics.checkExpressionValueIsNotNull(routeSession, "routeSession");
                                if (routeSession.length() != 0 && C1252660iar.LIZJ(routeSession) == null && (jSONObjectOptJSONObject = this.a.LIZ.optJSONObject(routeSession)) != null) {
                                    AbstractC1253570icK abstractC1253570icK = this.a;
                                    if (jSONObjectOptJSONObject == null) {
                                        Intrinsics.throwNpe();
                                    }
                                    String strLIZLLL = abstractC1253570icK.LIZLLL();
                                    AbstractC1253570icK abstractC1253570icK2 = this.a;
                                    if (jSONObjectOptJSONObject == null) {
                                        Intrinsics.throwNpe();
                                    }
                                    abstractC1253570icK.LJIIIZ(routeSession, strLIZLLL, abstractC1253570icK2.LIZ(jSONObjectOptJSONObject));
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.route_monitor.ut.BasicRouteMonitorDataReporter$initReport$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                Logger.LIZJ.LIZ(th);
                            }
                        }
                    }
                    Logger logger = Logger.LIZJ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("initReport() cost time = ");
                    sb.append(SystemClock.uptimeMillis() - jUptimeMillis);
                    logger.i("RouteMonitorDataReporter", StringBuilderCache.release(sb));
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.route_monitor.ut.BasicRouteMonitorDataReporter$initReport$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    Logger.LIZJ.LIZ(th2);
                }
            }
        });
    }

    public void LJIIJ(Throwable th) {
        String strJoinToString$default;
        synchronized (this) {
            try {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.LIZ);
                if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString != null && strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.length() != 0) {
                    File file = this.LIZJ;
                    if (file == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("localDataSaveFile");
                    }
                    C0HL2.LIZIZ(file, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.route_monitor.ut.BasicRouteMonitorDataReporter", "sadtloc", "java/lang/Throwable", ProfileManager.VERSION);
                AbstractC1252760ib1 abstractC1252760ib1LIZ = C1250900iY1.LIZ();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("exception_name", th2.getClass().getName());
                String message = th2.getMessage();
                if (message == null) {
                    message = "";
                }
                jSONObject.put("exception_msg", message);
                StackTraceElement[] stackTrace = th.getStackTrace();
                if (stackTrace == null || (strJoinToString$default = ArraysKt___ArraysKt.joinToString$default(stackTrace, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)) == null) {
                    strJoinToString$default = "";
                }
                jSONObject.put("calling_stack", strJoinToString$default);
                abstractC1252760ib1LIZ.LJJIII("route_monitor_exception", jSONObject);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIIIZZ(org.json.JSONObject r6) throws org.json.JSONException {
        /*
            com.ss.android.ugc.route_monitor.RouteMonitorManager r0 = com.ss.android.ugc.route_monitor.RouteMonitorManager.LJIIJJI
            android.app.Application r0 = r0.LIZLLL()
            java.lang.String r5 = r0.getPackageName()
            java.lang.String r0 = "RouteMonitorManager.app.packageName"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r5, r0)
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
            int r0 = android.os.Build.VERSION.SDK_INT
            r4 = 30
            if (r0 < r4) goto L6c
            java.util.List<android.app.ApplicationExitInfo> r0 = X.C1253590icM.LIZ
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L6c
            int r0 = r5.length()
            if (r0 != 0) goto L72
            java.util.List<android.app.ApplicationExitInfo> r0 = X.C1253590icM.LIZ
            java.lang.Object r1 = kotlin.collections.CollectionsKt.first(r0)
            android.app.ApplicationExitInfo r1 = (android.app.ApplicationExitInfo) r1
            if (r1 == 0) goto L6c
        L32:
            int r0 = android.os.Build.VERSION.SDK_INT
            if (r0 < r4) goto L6c
            java.lang.String r0 = "timestamp"
            long r4 = r1.getTimestamp()
            r3.put(r0, r4)
            java.lang.String r2 = "process"
            java.lang.String r0 = r1.getProcessName()
            r3.put(r2, r0)
            java.lang.String r2 = "reason"
            int r0 = r1.getReason()
            r3.put(r2, r0)
            java.lang.String r2 = "status"
            int r0 = r1.getStatus()
            r3.put(r2, r0)
            java.lang.String r2 = "importance"
            int r0 = r1.getImportance()
            r3.put(r2, r0)
            java.lang.String r2 = "description"
            java.lang.String r0 = r1.getDescription()
            r3.put(r2, r0)
        L6c:
            java.lang.String r0 = "last_process_exit_info"
            r6.put(r0, r3)
            return
        L72:
            java.util.List<android.app.ApplicationExitInfo> r0 = X.C1253590icM.LIZ
            java.util.Iterator r2 = r0.iterator()
        L78:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L6c
            java.lang.Object r1 = r2.next()
            android.app.ApplicationExitInfo r1 = (android.app.ApplicationExitInfo) r1
            java.lang.String r0 = r1.getProcessName()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
            if (r0 == 0) goto L78
            goto L32
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1253570icK.LJIIIIZZ(org.json.JSONObject):void");
    }

    public final void LJII(String str, JSONObject jSONObject) {
        LIZJ(str, jSONObject);
    }

    private final void LIZJ(String str, JSONObject jSONObject) throws JSONException {
        Logger logger = Logger.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doReport() called with: eventName = ");
        sb.append(str);
        sb.append(", data = ");
        sb.append(jSONObject);
        logger.i("RouteMonitorDataReporter", StringBuilderCache.release(sb));
        if (jSONObject != null && LIZIZ(jSONObject)) {
            String strOptString = jSONObject.optString("appid", "");
            Intrinsics.checkExpressionValueIsNotNull(strOptString, "reportData.optString(\"appid\", \"\")");
            if (strOptString.length() == 0) {
                jSONObject.put("appid", RouteMonitorManager.LJIIJJI.LJ().LIZLLL());
            }
            String strOptString2 = jSONObject.optString("device_id", "");
            Intrinsics.checkExpressionValueIsNotNull(strOptString2, "reportData.optString(\"device_id\", \"\")");
            if (strOptString2.length() == 0) {
                jSONObject.put("device_id", RouteMonitorManager.LJIIJJI.LJ().LJIIIIZZ());
            }
            String strOptString3 = jSONObject.optString("sdk_version", "");
            Intrinsics.checkExpressionValueIsNotNull(strOptString3, "reportData.optString(\"sdk_version\", \"\")");
            if (strOptString3.length() == 0) {
                jSONObject.put("sdk_version", "1.7.0-alpha.416");
            }
            C1250900iY1.LIZ().LJJIII(str, jSONObject);
        }
    }

    public final void LJIIIZ(String str, String str2, JSONObject jSONObject) {
        LIZJ(str2, jSONObject);
        if (!TextUtils.isEmpty(str)) {
            this.LIZLLL.execute(new RunnableC1253020ibR(this, str, new Throwable()));
        }
    }
}
