package X;

import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.lynx.webview.internal.TTWebContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* renamed from: X.19pn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class C21702019pn {
    public String LIZ = ProfileManager.VERSION;
    public String LIZIZ = ProfileManager.VERSION;
    public String LIZJ = ProfileManager.VERSION;
    public String LIZLLL = "NULL";
    public String LJ = GeckoXAdapter.INVALID_BUCKET_ID;
    public String LJFF = "0";
    public String LJI = "0";

    /* JADX WARN: Removed duplicated region for block: B:13:0x0046 A[PHI: r1
      0x0046: PHI (r1v2 java.lang.String) = (r1v1 java.lang.String), (r1v6 java.lang.String) binds: [B:8:0x0019, B:12:0x0044] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZIZ() {
        /*
            r4 = this;
            java.lang.String r1 = r4.LJ
            r1.getClass()
            java.lang.String r0 = "1128"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L58
            java.lang.String r0 = "2329"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L58
            java.lang.String r3 = "https://settings.ttwebview.com"
        L17:
            java.lang.String r1 = X.C21701619pj.LJIIIZ
            if (r1 != 0) goto L46
            com.bytedance.lynx.webview.internal.TTWebContext r0 = com.bytedance.lynx.webview.internal.TTWebContext.getInstance()
            com.bytedance.lynx.webview.internal.SdkSharedPrefs r0 = r0.getSdkSharedPrefs()
            android.content.SharedPreferences r2 = r0.LIZIZ
            java.lang.String r1 = "should_override_origin_setting_for_debug"
            r0 = 0
            boolean r0 = r2.getBoolean(r1, r0)
            if (r0 == 0) goto L47
            com.bytedance.lynx.webview.internal.TTWebContext r0 = com.bytedance.lynx.webview.internal.TTWebContext.getInstance()
            com.bytedance.lynx.webview.internal.SdkSharedPrefs r0 = r0.getSdkSharedPrefs()
            android.content.SharedPreferences r2 = r0.LIZIZ
            java.lang.String r1 = "override_origin_setting_for_debug"
            java.lang.String r0 = ""
            java.lang.String r1 = r2.getString(r1, r0)
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L47
        L46:
            r3 = r1
        L47:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r3)
            java.lang.String r0 = "/service/settings/v2/?"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            return r0
        L58:
            java.lang.String r3 = "https://api.amemv.com"
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21702019pn.LIZIZ():java.lang.String");
    }

    public final String LIZ(String str) {
        if (!TextUtils.isEmpty(this.LIZ) && !TextUtils.isEmpty(this.LIZLLL) && !TextUtils.isEmpty(this.LJ) && !TextUtils.isEmpty(this.LJFF)) {
            try {
                TTWebContext tTWebContext = TTWebContext.getInstance();
                C21701619pj c21701619pjLJ = C21701619pj.LJ();
                String strOptString = "0";
                synchronized (c21701619pjLJ) {
                    JSONObject jSONObjectLJFF = c21701619pjLJ.LJFF();
                    if (jSONObjectLJFF != null) {
                        strOptString = jSONObjectLJFF.optString("settings_time", "0");
                    }
                }
                this.LJI = strOptString;
                StringBuilder sb = new StringBuilder();
                if (!TextUtils.isEmpty(str)) {
                    sb.append(str);
                }
                sb.append("app=1&caller_name=tt_webview&sdk_version_code=");
                sb.append(Uri.encode(C21704419qB.LIZ));
                sb.append("&sdk_upto_so_versioncode=");
                sb.append(Uri.encode(tTWebContext.LJIIL(true)));
                sb.append("&sdk_load_so_versioncode=");
                sb.append(Uri.encode(TTWebContext.LJIIJJI(true)));
                sb.append("&os_type=android&os_api=");
                sb.append(Build.VERSION.SDK_INT);
                sb.append("&target_api=");
                sb.append(tTWebContext.LIZ.getApplicationInfo().targetSdkVersion);
                sb.append("&host_abi=");
                sb.append(TTWebContext.LJII());
                sb.append("&settings_time=");
                sb.append(Uri.encode(this.LJI));
                sb.append("&device_platform=");
                sb.append(Uri.encode(Build.MODEL));
                sb.append("&device_manufacturer=");
                sb.append(Uri.encode(Build.MANUFACTURER));
                sb.append("&os_version=");
                sb.append(Uri.encode(Build.VERSION.RELEASE));
                sb.append("&package_name=");
                sb.append(Uri.encode(tTWebContext.LIZ.getPackageName()));
                sb.append("&deviceid=");
                sb.append(Uri.encode(this.LIZ));
                sb.append("&device_id=");
                sb.append(Uri.encode(this.LIZ));
                if (!TextUtils.isEmpty(this.LIZIZ)) {
                    sb.append("&user_id=");
                    sb.append(Uri.encode(this.LIZIZ));
                }
                if (!TextUtils.isEmpty(this.LIZJ)) {
                    sb.append("&tenant_id=");
                    sb.append(Uri.encode(this.LIZJ));
                }
                sb.append("&channel=");
                sb.append(Uri.encode(this.LIZLLL));
                sb.append("&aid=");
                sb.append(Uri.encode(this.LJ));
                sb.append("&app_version_code=");
                sb.append(Uri.encode(this.LJFF));
                sb.append("&update_version_code=");
                sb.append(Uri.encode(this.LJFF));
                sb.append("&sdk_scc_version=24&kernel_scc_version=");
                sb.append(TTWebContext.getInstance().LJIIJ());
                sb.append("&request_time=");
                long jCurrentTimeMillis = System.currentTimeMillis();
                TTWebContext.getInstance().getSdkSharedPrefs().LIZIZ.edit().putLong("setting_request_time", jCurrentTimeMillis).apply();
                sb.append(jCurrentTimeMillis);
                return sb.toString();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ly.we.in.JsonConfigManager$ConfigUrlBuilder", "getSettingQueryString", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return "";
            }
        }
        throw new NullPointerException("deviceId or channel or aid or appVersionCode can't be empty!");
    }
}
