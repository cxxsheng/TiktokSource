package X;

import android.content.Context;
import android.os.Process;
import android.os.StatFs;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.config.NetConfig;
import com.bytedance.crash.entity.Header;
import com.bytedance.crash.event.EnsureReportData;
import com.bytedance.crash.monitor.EventMonitor;
import com.bytedance.crash.monitor.MonitorManager;
import com.bytedance.crash.upload.CrashUploader;
import com.bytedance.crash.upload.UploaderUrl;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.xiaomi.push.BuildConfig;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0it7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1263980it7 {
    public static C1263980it7 LIZIZ;
    public final EventMonitor LIZ;

    public static long LIZ(StatFs statFs) {
        if (HeliosOptimize.shouldSkip(104020, statFs)) {
            return statFs.getFreeBytes();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(104020, statFs, objArr)) {
            return statFs.getFreeBytes();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()J");
        extraInfo.setHashTokenValue(-1801133908);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(104020, "android/os/StatFs", "getFreeBytes", statFs, objArr, "long", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104020, "android/os/StatFs", "getFreeBytes", statFs, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Long) resultPreInvoke.getReturnValue()).longValue();
        }
        long freeBytes = statFs.getFreeBytes();
        heliosApiHook.postInvoke(104020, "android/os/StatFs", "getFreeBytes", statFs, objArr, Long.valueOf(freeBytes), extraInfo, true);
        return freeBytes;
    }

    public static void LIZLLL(Throwable th) {
        LIZJ("NPTH_CATCH_NEW", th);
    }

    public C1263980it7(Context context) {
        EventMonitor eventMonitorCreateEventMonitor = MonitorManager.createEventMonitor(context, "2010", 4020163L, 4020163L, C284240AyJ.LIZ);
        this.LIZ = eventMonitorCreateEventMonitor;
        eventMonitorCreateEventMonitor.setChannel(BuildConfig.BUILD_TYPE);
        C1265600ivj appMonitor = MonitorManager.getAppMonitor();
        if (appMonitor != null) {
            eventMonitorCreateEventMonitor.setDeviceId(appMonitor.getDeviceId("0"));
        }
    }

    public static void LIZJ(String str, Throwable th) {
        C1263980it7 c1263980it7 = LIZIZ;
        if (c1263980it7 != null) {
            c1263980it7.LIZ.reportEnsure(str, th);
        }
    }

    public static void LIZIZ(String str, Throwable th) {
        C1263980it7 c1263980it7 = LIZIZ;
        if (c1263980it7 == null) {
            return;
        }
        EventMonitor eventMonitor = c1263980it7.LIZ;
        try {
            EnsureReportData ensureReportData = new EnsureReportData(th, null, 0, str, true, null, ThreadMethodProxy.currentThread().getName(), "EnsureNotReachHere", "core_exception_monitor", BgAudioManagerClient.API_CALLBACK_EXCEPTION);
            final JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(ensureReportData.toJsonObject(eventMonitor));
            jSONObject.put("data", jSONArray);
            JSONObject json = Header.createEventHeader(eventMonitor, System.currentTimeMillis(), CrashType.ENSURE, Process.myPid()).getJson();
            jSONObject.put("header", json);
            final String strAppendUrlParamsByHeader = UploaderUrl.appendUrlParamsByHeader(NetConfig.getExceptionUploadUrl(), json);
            if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
                HandlerThreadC1252510iac.post(new Runnable() { // from class: X.0inB
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            if (CrashUploader.uploadEvent(strAppendUrlParamsByHeader, jSONObject)) {
                                C1260280in9.LIZIZ().LIZLLL();
                            }
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.b.cr.dia1.NpthMonitor$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    }
                });
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.cr.dia1.NpthMonitor", "directReportInnerException", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [long] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(java.lang.String r5, java.lang.Throwable r6) {
        /*
            java.lang.String r4 = "c.b.cr.dia1.NpthMonitor"
            java.lang.String r3 = "1"
            java.lang.String r2 = "java/lang/Throwable"
            java.io.File r0 = android.os.Environment.getDataDirectory()     // Catch: java.lang.Throwable -> L26
            android.os.StatFs r1 = new android.os.StatFs     // Catch: java.lang.Throwable -> L1f
            java.lang.String r0 = r0.getPath()     // Catch: java.lang.Throwable -> L1f
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L1f
            long r3 = LIZ(r1)     // Catch: java.lang.Throwable -> L1f
            r1 = 25165824(0x1800000, double:1.2433569E-316)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 < 0) goto L2c
            goto L2e
        L1f:
            r1 = move-exception
            java.lang.String r0 = "getFileFreeSize"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r0, r2, r3)     // Catch: java.lang.Throwable -> L26
            goto L2c
        L26:
            r1 = move-exception
            java.lang.String r0 = "getInnerFreeSizeReal"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r0, r2, r3)
        L2c:
            r3 = 1
            goto L2f
        L2e:
            r3 = 0
        L2f:
            X.0it7 r0 = X.C1263980it7.LIZIZ
            if (r0 == 0) goto L4b
            com.bytedance.crash.monitor.EventMonitor r2 = r0.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r5)
            java.lang.String r0 = "_"
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.reportEnsure(r0, r6)
        L4b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1263980it7.LJ(java.lang.String, java.lang.Throwable):void");
    }
}
