package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.android.ec.host.api.info.IECHostAppInfo;
import com.bytedance.android.ecom.service_annotation.ServiceDefaultImpl;
import org.json.JSONObject;

@ServiceDefaultImpl
/* renamed from: X.0NVo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C599250NVo implements IECHostAppInfo {
    @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
    public final boolean checkPluginLoaded(String str) {
        return false;
    }

    @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
    public final Activity chooseContext(Context context, boolean z) {
        return null;
    }

    @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
    public final boolean fontLargeScale() {
        return false;
    }

    @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
    public final Activity getActivityByLevel(int i) {
        return null;
    }

    @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
    public final String getAppId() {
        return "";
    }

    @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
    public final String getAppName() {
        return "";
    }

    @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
    public final String getAppVersion() {
        return "";
    }

    @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
    public final String getAppVersionName() {
        return "";
    }

    @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
    public final Context getApplicationContext() {
        return null;
    }

    @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
    public final String getBussinessVersionName() {
        return "";
    }

    @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
    public final String getChannel() {
        return "";
    }

    @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
    public final Activity getCurrentActivity() {
        return null;
    }

    @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
    public final Float getCurrentFontScale() {
        return null;
    }

    @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
    public final String getECAppHostId() {
        return null;
    }

    @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
    public final String getInstallId() {
        return "";
    }

    @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
    public final String getServerDeviceId() {
        return "";
    }

    @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
    public final String getSessionID() {
        return "";
    }

    @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
    public final String getSessionKey() {
        return "";
    }

    @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
    public final String getUpdateVersionCode() {
        return "";
    }

    @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
    public final boolean isDebug() {
        return false;
    }

    @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
    public final boolean isHostMainPage(Activity activity) {
        return false;
    }

    @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
    public final boolean isLocalTest() {
        return false;
    }

    @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
    public final boolean isNightMode() {
        return false;
    }

    @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
    public final void notifyRnAndH5(JSONObject jSONObject) {
    }
}
