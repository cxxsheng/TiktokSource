package com.bytedance.android.ec.host.api.info;

import android.app.Activity;
import android.content.Context;
import kotlin.Deprecated;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public interface IECHostAppInfo {
    boolean checkPluginLoaded(String str);

    Activity chooseContext(Context context, boolean z);

    boolean fontLargeScale();

    Activity getActivityByLevel(int i);

    String getAppId();

    String getAppName();

    String getAppVersion();

    String getAppVersionName();

    Context getApplicationContext();

    String getBussinessVersionName();

    String getChannel();

    @Deprecated(message = "dont use， return wrong sometimes")
    Activity getCurrentActivity();

    Float getCurrentFontScale();

    String getECAppHostId();

    String getInstallId();

    String getServerDeviceId();

    String getSessionID();

    String getSessionKey();

    String getUpdateVersionCode();

    boolean isDebug();

    boolean isHostMainPage(Activity activity);

    boolean isLocalTest();

    boolean isNightMode();

    void notifyRnAndH5(JSONObject jSONObject);
}
