package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.monitor.MonitorManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import org.json.JSONObject;

/* renamed from: X.0ivc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1265530ivc {
    public static void LIZ(File file) {
        C1265600ivj appMonitor = MonitorManager.getAppMonitor();
        if (appMonitor == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        if (appMonitor.getVersionCode() != 0 && !TextUtils.isEmpty(appMonitor.getVersionName())) {
            try {
                jSONObject.put("version_code", appMonitor.getVersionCode());
                jSONObject.put("update_version_code", appMonitor.getUpdateVersionCode());
                jSONObject.put("version_name", appMonitor.getVersionName());
                jSONObject.put(Constants.EXTRA_KEY_APP_VERSION, appMonitor.getVersionName());
                jSONObject.put("manifest_version_code", appMonitor.getManifestVersionCode());
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cr.dumper.AppVersion", "dum", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        if (jSONObject.length() > 0) {
            C1265480ivX.LJI(new File(file, "version.json"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
    }
}
