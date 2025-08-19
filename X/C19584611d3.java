package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitor;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitorUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.monitor.IDownloadMonitorListener;
import com.ss.android.socialbase.downloader.service.DownloadServiceManager;
import com.ss.android.socialbase.downloader.service.IDownloadComponentManagerService;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11d3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19584611d3 implements IDownloadMonitorListener {
    public static final String[] LJFF = {String.valueOf(2993), String.valueOf(2891)};
    public static volatile C19584611d3 LJI = null;
    public static volatile boolean LJII = false;
    public InterfaceC19584711d4 LIZ;
    public String LIZIZ = "";
    public String LIZJ = "";
    public long LIZLLL;
    public volatile boolean LJ;

    public static C19584611d3 LIZ() {
        if (LJI == null) {
            synchronized (C19584611d3.class) {
                if (LJI == null) {
                    LJI = new C19584611d3();
                }
            }
        }
        return LJI;
    }

    public final void LIZIZ() {
        InterfaceC19584711d4 interfaceC19584711d4 = this.LIZ;
        if (interfaceC19584711d4 != null && interfaceC19584711d4.getContext() != null && !TextUtils.isEmpty(this.LIZ.getAid()) && !TextUtils.isEmpty(this.LIZ.getDeviceId())) {
            try {
                this.LIZIZ = this.LIZ.getDeviceId();
                this.LIZLLL = this.LIZ.getUpdateVersionCode();
                this.LIZJ = this.LIZ.getAid();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("device_id", this.LIZ.getDeviceId());
                jSONObject.put("host_aid", this.LIZ.getAid());
                jSONObject.put("channel", this.LIZ.getChannel());
                jSONObject.put(Constants.EXTRA_KEY_APP_VERSION, this.LIZ.getAppVersionName());
                jSONObject.put("update_version_code", String.valueOf(this.LIZ.getUpdateVersionCode()));
                jSONObject.put(Constants.PACKAGE_NAME, this.LIZ.getPackageName());
                jSONObject.put("oversea", "0");
                ((IDownloadComponentManagerService) DownloadServiceManager.getService(IDownloadComponentManagerService.class)).setAppInfo(this.LIZJ, this.LIZ.getChannel());
                this.LIZ.LIZ();
                for (String str : LJFF) {
                    SDKMonitorUtils.setConfigUrl(str, Arrays.asList(C1800190wpy.LIZ));
                    SDKMonitorUtils.setDefaultReportUrl(str, Arrays.asList(C1800190wpy.LIZIZ));
                    SDKMonitorUtils.initMonitor(this.LIZ.getContext(), str, jSONObject, new SDKMonitor.IGetExtendParams() { // from class: X.0jVy
                        @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
                        public final String getSessionId() {
                            return null;
                        }

                        @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
                        public final Map<String, String> getCommonParams() {
                            HashMap map = new HashMap();
                            map.put("host_aid", String.valueOf(this.LIZ.LIZ.getAid()));
                            map.put("oversea", "0");
                            return map;
                        }
                    });
                }
                LJII = true;
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.mon.dow55", "in", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Error:");
                sb.append(th);
                Logger.globalError("DownloadMonitor", "init", StringBuilderCache.release(sb));
                return;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Params Error:");
        sb2.append(this.LIZ);
        Logger.globalError("DownloadMonitor", "init", StringBuilderCache.release(sb2));
        if (!this.LJ) {
            this.LJ = true;
            ((IDownloadComponentManagerService) DownloadServiceManager.getService(IDownloadComponentManagerService.class)).submitScheduleTask(new Runnable() { // from class: X.11d5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZIZ();
                }
            }, 60L, TimeUnit.SECONDS);
        }
    }

    public final void LJI(JSONObject jSONObject) throws JSONException {
        if (TextUtils.isEmpty(jSONObject.optString(Constants.APP_ID))) {
            jSONObject.put(Constants.APP_ID, this.LIZJ);
        }
        if (TextUtils.isEmpty(jSONObject.optString("device_id"))) {
            jSONObject.put("device_id", this.LIZIZ);
            jSONObject.put("device_id_postfix", DownloadUtils.parseDevicePostfix(this.LIZIZ));
        }
        if (jSONObject.optInt("update_version") == 0) {
            jSONObject.put("update_version", this.LIZLLL);
        }
        JSONArray jSONArrayOptJSONArray = DownloadSetting.obtainGlobal().optJSONArray("download_vids");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            jSONObject.put("abhit", jSONArrayOptJSONArray);
        }
    }

    public static void LIZLLL(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) throws JSONException {
        jSONObject.put("monitor_version", 3);
        SDKMonitorUtils.getInstance(LJFF[1]).monitorEvent(str, jSONObject, jSONObject2, jSONObject3);
        if (Logger.alog()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ServiceName:");
            sb.append(str);
            sb.append(" Category:");
            sb.append(jSONObject);
            Logger.globalDebug("DownloadMonitor", "monitorDBEvent", StringBuilderCache.release(sb));
        }
    }

    public static void LJ(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) throws JSONException {
        jSONObject.put("monitor_version", 3);
        SDKMonitorUtils.getInstance(LJFF[1]).monitorEvent(str, jSONObject, jSONObject2, jSONObject3);
        if (Logger.alog()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ServiceName:");
            sb.append(str);
            sb.append(" Category:");
            sb.append(jSONObject);
            Logger.globalDebug("DownloadMonitor", "monitorDiskCache", StringBuilderCache.release(sb));
        }
    }

    public static void LIZJ(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) throws JSONException {
        jSONObject.put("monitor_version", 3);
        if (TextUtils.isEmpty(jSONObject.optString("event_page"))) {
            jSONObject.put("event_page", "UNKNOWN");
        }
        SDKMonitorUtils.getInstance(LJFF[1]).monitorEvent(str, jSONObject, jSONObject2, jSONObject3);
        if (Logger.alog()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ServiceName:");
            sb.append(str);
            sb.append(" Category:");
            sb.append(jSONObject);
            Logger.globalDebug("DownloadMonitor", "monitorAppEvent", StringBuilderCache.release(sb));
        }
    }

    public static void LJFF(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) throws JSONException {
        int iOptInt = jSONObject.optInt("download_status", 0);
        if (iOptInt != 2 && iOptInt != -3 && iOptInt != -4 && iOptInt != -1 && iOptInt != -2) {
            return;
        }
        jSONObject.put("monitor_version", 3);
        if (TextUtils.isEmpty(jSONObject.optString("event_page"))) {
            jSONObject.put("event_page", "UNKNOWN");
        }
        jSONObject.put("sdk_app_id", 2891);
        if (str.equals("download_failed")) {
            jSONObject.put("status", "download_fail");
            SDKMonitorUtils.getInstance(LJFF[1]).monitorEvent("download_common", jSONObject, jSONObject2, jSONObject3);
        }
        SDKMonitorUtils.getInstance(LJFF[1]).monitorEvent(str, jSONObject, jSONObject2, jSONObject3);
        if (Logger.alog()) {
            String strOptString = jSONObject.optString("event_page");
            int iOptInt2 = jSONObject.optInt("download_id");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ServiceName:");
            sb.append(str);
            sb.append(" Category:");
            sb.append(jSONObject);
            Logger.taskDebug("DownloadMonitor", iOptInt2, strOptString, "newMonitorEvent", StringBuilderCache.release(sb), true);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x006a, code lost:
    
        if (r6.equals("download_other_info") != false) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x002d A[Catch: all -> 0x0074, TryCatch #1 {all -> 0x0074, blocks: (B:2:0x0000, B:5:0x0006, B:13:0x0012, B:16:0x0016, B:17:0x001e, B:18:0x0021, B:20:0x002d, B:21:0x003f, B:22:0x0043, B:24:0x004b, B:25:0x004f, B:27:0x0057, B:28:0x005b, B:33:0x006c, B:31:0x0064, B:6:0x0007, B:8:0x000b, B:9:0x000e), top: B:43:0x0000, inners: #0 }] */
    @Override // com.ss.android.socialbase.downloader.monitor.IDownloadMonitorListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void monitorEvent(java.lang.String r6, org.json.JSONObject r7, org.json.JSONObject r8, org.json.JSONObject r9) {
        /*
            r5 = this;
            boolean r0 = X.C19584611d3.LJII     // Catch: java.lang.Throwable -> L74
            if (r0 != 0) goto L13
            java.lang.Class<X.11d3> r1 = X.C19584611d3.class
            monitor-enter(r1)     // Catch: java.lang.Throwable -> L74
            boolean r0 = X.C19584611d3.LJII     // Catch: java.lang.Throwable -> L10
            if (r0 != 0) goto Le
            r5.LIZIZ()     // Catch: java.lang.Throwable -> L10
        Le:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L10
            goto L13
        L10:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L10
            throw r0     // Catch: java.lang.Throwable -> L74
        L13:
            if (r7 != 0) goto L16
            return
        L16:
            r5.LJI(r7)     // Catch: java.lang.Throwable -> L74
            int r0 = r6.hashCode()     // Catch: java.lang.Throwable -> L74
            r2 = 0
            switch(r0) {
                case -1211139179: goto L43;
                case -343989178: goto L4f;
                case 569843319: goto L5b;
                case 1815408788: goto L64;
                default: goto L21;
            }     // Catch: java.lang.Throwable -> L74
        L21:
            java.lang.String r0 = "event_page"
            java.lang.String r0 = r7.optString(r0)     // Catch: java.lang.Throwable -> L74
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> L74
            if (r0 != 0) goto L3f
            java.lang.String r1 = "sdk_app_id"
            r0 = 2993(0xbb1, float:4.194E-42)
            r7.put(r1, r0)     // Catch: java.lang.Throwable -> L74
            java.lang.String[] r0 = X.C19584611d3.LJFF     // Catch: java.lang.Throwable -> L74
            r0 = r0[r2]     // Catch: java.lang.Throwable -> L74
            com.bytedance.framwork.core.sdkmonitor.SDKMonitor r0 = com.bytedance.framwork.core.sdkmonitor.SDKMonitorUtils.getInstance(r0)     // Catch: java.lang.Throwable -> L74
            r0.monitorEvent(r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L74
        L3f:
            LJFF(r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L74
            goto L70
        L43:
            java.lang.String r0 = "download_db"
            boolean r0 = r6.equals(r0)     // Catch: java.lang.Throwable -> L74
            if (r0 == 0) goto L21
            LIZLLL(r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L74
            goto L71
        L4f:
            java.lang.String r0 = "download_install_app"
            boolean r0 = r6.equals(r0)     // Catch: java.lang.Throwable -> L74
            if (r0 == 0) goto L21
            LIZJ(r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L74
            goto L72
        L5b:
            java.lang.String r0 = "download_disk_cache"
            boolean r0 = r6.equals(r0)     // Catch: java.lang.Throwable -> L74
            if (r0 == 0) goto L21
            goto L6c
        L64:
            java.lang.String r0 = "download_other_info"
            boolean r0 = r6.equals(r0)     // Catch: java.lang.Throwable -> L74
            if (r0 == 0) goto L21
        L6c:
            LJ(r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L74
            goto L73
        L70:
            return
        L71:
            return
        L72:
            return
        L73:
            return
        L74:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.soc26.mon.dow55"
            java.lang.String r2 = "moe"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
            java.lang.String r3 = "DownloadMonitor"
            java.lang.String r2 = "monitorEvent"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Error:"
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.socialbase.downloader.logger.Logger.globalError(r3, r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19584611d3.monitorEvent(java.lang.String, org.json.JSONObject, org.json.JSONObject, org.json.JSONObject):void");
    }
}
