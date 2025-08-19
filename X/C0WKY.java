package X;

import android.app.Activity;
import com.bytedance.bdturing.BdTuringConfig;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0WKY, reason: invalid class name */
/* loaded from: classes14.dex */
public class C0WKY implements InterfaceC823360WBn {
    public final Activity LIZ;

    public void LIZIZ(C0WC0 c0wc0) {
        throw null;
    }

    public void LIZJ(int i, String str) {
        throw null;
    }

    public void LIZLLL() {
    }

    public C0WKY(Activity activity) {
        this.LIZ = activity;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0079  */
    @Override // X.InterfaceC823360WBn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(final X.C0WC0 r9) {
        /*
            Method dump skipped, instructions count: 434
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0WKY.LIZ(X.0WC0):void");
    }

    public static void LJ(JSONObject jSONObject, BdTuringConfig bdTuringConfig, Activity activity) throws JSONException {
        if (bdTuringConfig != null) {
            if (!jSONObject.has("app_name")) {
                jSONObject.put("app_name", bdTuringConfig.getAppName());
            }
            if (!jSONObject.has(Constants.EXTRA_KEY_APP_VERSION)) {
                jSONObject.put(Constants.EXTRA_KEY_APP_VERSION, bdTuringConfig.getAppVersion());
            }
            if (!jSONObject.has("version_code")) {
                jSONObject.put("version_code", bdTuringConfig.getAppVersionCode());
            }
            if (!jSONObject.has("version_name")) {
                jSONObject.put("version_name", bdTuringConfig.getAppVersion());
            }
            if (!jSONObject.has("aid")) {
                jSONObject.put("aid", bdTuringConfig.getAppId());
            }
            if (!jSONObject.has("iid")) {
                jSONObject.put("iid", bdTuringConfig.getInstallId());
            }
            if (!jSONObject.has("device_id")) {
                jSONObject.put("device_id", bdTuringConfig.getDeviceId());
            }
            if (!jSONObject.has("device_model")) {
                jSONObject.put("device_model", bdTuringConfig.getDeviceModel());
            }
            if (!jSONObject.has("device_brand")) {
                jSONObject.put("device_brand", bdTuringConfig.getDeviceBrand());
            }
            if (!jSONObject.has("os_type")) {
                jSONObject.put("os_type", bdTuringConfig.getOsType());
            }
            if (!jSONObject.has("os_version")) {
                jSONObject.put("os_version", bdTuringConfig.getOsVersion());
            }
            if (!jSONObject.has("channel")) {
                jSONObject.put("channel", bdTuringConfig.getChannel());
            }
            if (!jSONObject.has("region") && bdTuringConfig.getRegionType() != null) {
                jSONObject.put("region", bdTuringConfig.getRegionType().getName());
            }
            if (!jSONObject.has("sdk_version")) {
                jSONObject.put("sdk_version", bdTuringConfig.getSdkVersion());
            }
            if (!jSONObject.has("language")) {
                jSONObject.put("language", bdTuringConfig.getLanguage());
            }
            if (!jSONObject.has("locale")) {
                jSONObject.put("locale", bdTuringConfig.getLocale());
            }
        }
        if (!jSONObject.has("time")) {
            jSONObject.put("time", System.currentTimeMillis());
        }
        if (!jSONObject.has("device_platform")) {
            jSONObject.put("device_platform", "android");
        }
        if (!jSONObject.has("resolution") && activity != null) {
            jSONObject.put("resolution", C0WJV.LJIIIZ(activity));
        }
    }
}
