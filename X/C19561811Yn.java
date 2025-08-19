package X;

import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.download.event.AdEventHandler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11Yn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19561811Yn {
    public static volatile C19561811Yn LIZ;

    public static void LIZ(int i, int i2, C11XA c11xa) {
        if (c11xa == null) {
            return;
        }
        DownloadSetting downloadSettingObtain = DownloadSetting.obtain(c11xa.LJFF);
        if (downloadSettingObtain.optInt("report_api_hijack", 0) == 0) {
            return;
        }
        int i3 = i2 - i;
        if (i > 0 && i3 > downloadSettingObtain.optInt("check_api_hijack_version_code_diff", LivePhotoEditExperiments.DEFAULT)) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("version_code_diff", i3);
                jSONObject.put("installed_version_code", i2);
                jSONObject.put("hijack_type", 1);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.do.add1.mo.PackageManagerChecker", "checkVersionCode", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            C19531211Mt.LIZ.getClass();
            AdEventHandler.LJIIJJI(null, "api_hijack", jSONObject, c11xa);
        }
    }
}
