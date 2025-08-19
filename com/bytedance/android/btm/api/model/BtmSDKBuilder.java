package com.bytedance.android.btm.api.model;

import android.app.Activity;
import android.app.Application;
import com.bytedance.android.btm.api.depend.IALogDepend;
import com.bytedance.android.btm.api.depend.IAppLaunchDepend;
import com.bytedance.android.btm.api.depend.IAppLogDepend;
import com.bytedance.android.btm.api.depend.IExecutorDepend;
import com.bytedance.android.btm.api.depend.ILogDepend;
import com.bytedance.android.btm.api.depend.IMonitorDepend;
import com.bytedance.android.btm.api.depend.ISettingDepend;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function3;

/* loaded from: classes47.dex */
public final class BtmSDKBuilder {
    public IALogDepend aLogDepend;

    /* renamed from: app, reason: collision with root package name */
    public Application f5287app;
    public int appId;
    public IAppLaunchDepend appLaunchDepend;
    public IAppLogDepend appLogDepend;
    public ISettingDepend clientDataTrackerConfig;
    public boolean debug;
    public boolean enableBtmPageAnnotation;
    public IExecutorDepend executorDepend;
    public boolean hasLancet;
    public Activity inActivity;
    public ISettingDepend localTestSettingDepend;
    public ILogDepend logDepend;
    public IMonitorDepend monitorDepend;
    public ISettingDepend schemaSettingDepend;
    public ISettingDepend settingDepend;
    public Function3<? super Long, ? super Long, ? super String, ? extends Object> uploadALog;
    public String[] appIds = new String[0];
    public String defaultA = "";
    public boolean enableDebugCrash = true;
    public String deviceId = "";
    public String versionName = "";
    public String updateVersionCode = "";
    public Map<String, String> shareNodeCD = MapsKt__MapsKt.emptyMap();
    public String coldStartBPage = "";

    public final IALogDepend getALogDepend() {
        return this.aLogDepend;
    }

    public final Application getApp() {
        return this.f5287app;
    }

    public final int getAppId() {
        return this.appId;
    }

    public final String[] getAppIds() {
        return this.appIds;
    }

    public final IAppLaunchDepend getAppLaunchDepend() {
        return this.appLaunchDepend;
    }

    public final IAppLogDepend getAppLogDepend() {
        return this.appLogDepend;
    }

    public final ISettingDepend getClientDataTrackerConfig() {
        return this.clientDataTrackerConfig;
    }

    public final String getColdStartBPage() {
        return this.coldStartBPage;
    }

    public final boolean getDebug() {
        return this.debug;
    }

    public final String getDefaultA() {
        return this.defaultA;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final boolean getEnableBtmPageAnnotation() {
        return this.enableBtmPageAnnotation;
    }

    public final boolean getEnableDebugCrash() {
        return this.enableDebugCrash;
    }

    public final IExecutorDepend getExecutorDepend() {
        return this.executorDepend;
    }

    public final boolean getHasLancet() {
        return this.hasLancet;
    }

    public final Activity getInActivity() {
        return this.inActivity;
    }

    public final ISettingDepend getLocalTestSettingDepend() {
        return this.localTestSettingDepend;
    }

    public final ILogDepend getLogDepend() {
        return this.logDepend;
    }

    public final IMonitorDepend getMonitorDepend() {
        return this.monitorDepend;
    }

    public final ISettingDepend getSchemaSettingDepend() {
        return this.schemaSettingDepend;
    }

    public final ISettingDepend getSettingDepend() {
        return this.settingDepend;
    }

    public final Map<String, String> getShareNodeCD() {
        return this.shareNodeCD;
    }

    public final String getUpdateVersionCode() {
        return this.updateVersionCode;
    }

    public final Function3<Long, Long, String, Object> getUploadALog() {
        return this.uploadALog;
    }

    public final String getVersionName() {
        return this.versionName;
    }

    public final void setALogDepend(IALogDepend iALogDepend) {
        this.aLogDepend = iALogDepend;
    }

    public final void setApp(Application application) {
        this.f5287app = application;
    }

    public final void setAppId(int i) {
        this.appId = i;
    }

    public final void setAppIds(String[] strArr) {
        this.appIds = strArr;
    }

    public final void setAppLaunchDepend(IAppLaunchDepend iAppLaunchDepend) {
        this.appLaunchDepend = iAppLaunchDepend;
    }

    public final void setAppLogDepend(IAppLogDepend iAppLogDepend) {
        this.appLogDepend = iAppLogDepend;
    }

    public final void setClientDataTrackerConfig(ISettingDepend iSettingDepend) {
        this.clientDataTrackerConfig = iSettingDepend;
    }

    public final void setColdStartBPage(String str) {
        this.coldStartBPage = str;
    }

    public final void setDebug(boolean z) {
        this.debug = z;
    }

    public final void setDefaultA(String str) {
        this.defaultA = str;
    }

    public final void setDeviceId(String str) {
        this.deviceId = str;
    }

    public final void setEnableBtmPageAnnotation(boolean z) {
        this.enableBtmPageAnnotation = z;
    }

    public final void setEnableDebugCrash(boolean z) {
        this.enableDebugCrash = z;
    }

    public final void setExecutorDepend(IExecutorDepend iExecutorDepend) {
        this.executorDepend = iExecutorDepend;
    }

    public final void setHasLancet(boolean z) {
        this.hasLancet = z;
    }

    public final void setInActivity(Activity activity) {
        this.inActivity = activity;
    }

    public final void setLocalTestSettingDepend(ISettingDepend iSettingDepend) {
        this.localTestSettingDepend = iSettingDepend;
    }

    public final void setLogDepend(ILogDepend iLogDepend) {
        this.logDepend = iLogDepend;
    }

    public final void setMonitorDepend(IMonitorDepend iMonitorDepend) {
        this.monitorDepend = iMonitorDepend;
    }

    public final void setSchemaSettingDepend(ISettingDepend iSettingDepend) {
        this.schemaSettingDepend = iSettingDepend;
    }

    public final void setSettingDepend(ISettingDepend iSettingDepend) {
        this.settingDepend = iSettingDepend;
    }

    public final void setShareNodeCD(Map<String, String> map) {
        this.shareNodeCD = map;
    }

    public final void setUpdateVersionCode(String str) {
        this.updateVersionCode = str;
    }

    public final void setUploadALog(Function3<? super Long, ? super Long, ? super String, ? extends Object> function3) {
        this.uploadALog = function3;
    }

    public final void setVersionName(String str) {
        this.versionName = str;
    }
}
