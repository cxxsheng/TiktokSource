package X;

import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.config.NetConfig;
import com.bytedance.crash.entity.Header;
import com.bytedance.crash.event.EnsureReportData;
import com.bytedance.crash.monitor.MonitorManager;
import com.bytedance.crash.upload.CrashUploader;
import com.bytedance.crash.upload.UploaderUrl;
import com.bytedance.crash.util.FileUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0itA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1264010itA {
    public static final C1264010itA LIZIZ = new C1264010itA();
    public String LIZ;

    public final void LIZ(EnsureReportData ensureReportData, File file) throws JSONException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            int iMyPid = Process.myPid();
            C1265600ivj appMonitor = MonitorManager.getAppMonitor();
            JSONObject json = Header.createEventHeader(appMonitor, jCurrentTimeMillis, CrashType.NATIVE_CUSTOMIZE, iMyPid).getJson();
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(ensureReportData.toJsonObject(appMonitor));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("data", jSONArray);
            jSONObject.put("header", json);
            String str = this.LIZ;
            if (str != null && C1264460itt.LJIIIZ) {
                jSONObject.put("app_scene_info", str);
            }
            if (CrashUploader.uploadNativeExceptionLog(UploaderUrl.appendUrlParamsByHeader(NetConfig.getExceptionZipUploadUrl(), json), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), file)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SLIExceptionManager");
                sb.append("upload success");
                StringBuilderCache.release(sb);
                C1264610iu8.LIZ();
                FileUtils.deleteFile(file);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cr.ev.SLIExceptionManager", "up", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
