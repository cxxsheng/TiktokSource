package com.bytedance.android.livesdk;

import X.C0B4N;
import X.C0VSU;
import X.C2360621HMb;
import X.InterfaceC1034210cuW;
import X.InterfaceC10936049j;
import X.InterfaceC1269100j1N;
import X.InterfaceC2360691HMi;
import X.InterfaceC300720Bjn;
import X.InterfaceC300730Bjo;
import X.InterfaceC300740Bjp;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.depend.IPluginInstallCallback;
import com.bytedance.android.livehostapi.business.depend.openplatform.IHostOpenPlatformGameService;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livehostapi.foundation.IHostAppForSaas;
import com.bytedance.android.livehostapi.foundation.depend.ITTNetNQEConfigHelper;
import com.bytedance.android.livehostapi.foundation.depend.IToolsPluginInstallCallback;
import com.bytedance.android.livehostapi.foundation.depend.SwitchAccountSource;
import io.reactivex.Observable;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public class HostAppWrapper implements IHostApp {
    public IHostApp hostApp;

    @Override // com.bytedance.android.livehostapi.foundation.IHostAppForSaas
    public final /* synthetic */ void checkUploadPlugin(Context context, Boolean bool, IPluginInstallCallback iPluginInstallCallback) {
        IHostAppForSaas.CC.$default$checkUploadPlugin(this, context, bool, null);
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public C0B4N avatarBorderController() {
        return this.hostApp.avatarBorderController();
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public List<Activity> getAllActivity() {
        return this.hostApp.getAllActivity();
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public List<Class> getAllLiveActivity() {
        return this.hostApp.getAllLiveActivity();
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp
    public List<Class> getAllWatchLiveActivity() {
        return this.hostApp.getAllWatchLiveActivity();
    }

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public long getAppStorageByMB() {
        return this.hostApp.getAppStorageByMB();
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public String getAudioAccessibilityServiceName() {
        return this.hostApp.getAudioAccessibilityServiceName();
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public String getBgBroadcastServiceName() {
        return this.hostApp.getBgBroadcastServiceName();
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public Activity getCurrentActivity() {
        return this.hostApp.getCurrentActivity();
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp
    public InterfaceC300740Bjp getGameCenterService() {
        return this.hostApp.getGameCenterService();
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public Class getLiveActivityClass() {
        return this.hostApp.getLiveActivityClass();
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public Activity getMainActivity() {
        return this.hostApp.getMainActivity();
    }

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public Map<String, String> getNQEParams() {
        return this.hostApp.getNQEParams();
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp
    public IHostOpenPlatformGameService getOpenPlatformGameService() {
        return this.hostApp.getOpenPlatformGameService();
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp
    public Activity getPreviousActivity() {
        return this.hostApp.getPreviousActivity();
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp
    public String getRecordServiceName() {
        return this.hostApp.getRecordServiceName();
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public int getRenderThreadId() {
        return this.hostApp.getRenderThreadId();
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public String getSessionId() {
        return this.hostApp.getSessionId();
    }

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public ITTNetNQEConfigHelper getTTNetNQEConfigHelper() {
        return this.hostApp.getTTNetNQEConfigHelper();
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp
    public String getTimingCloseActivityName() {
        return this.hostApp.getTimingCloseActivityName();
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public Activity getTopActivity() {
        return this.hostApp.getTopActivity();
    }

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public long getTotalStorageByMB() {
        return this.hostApp.getTotalStorageByMB();
    }

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public Boolean isAvatarAnimRunning() {
        return this.hostApp.isAvatarAnimRunning();
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public Boolean isHostPlaying() {
        return this.hostApp.isHostPlaying();
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp
    public Boolean isHostUnMutePlaying() {
        return this.hostApp.isHostUnMutePlaying();
    }

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public boolean isToolsPluginReady() {
        return this.hostApp.isToolsPluginReady();
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public boolean shouldUseScopedStorage() {
        return this.hostApp.shouldUseScopedStorage();
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public InterfaceC300730Bjo createHostWebViewHolder(Activity activity) {
        return this.hostApp.createHostWebViewHolder(activity);
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public void enterRecorderActivity(Activity activity) {
        this.hostApp.enterRecorderActivity(activity);
    }

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public Long getDelayTimeDirect(String str) {
        return this.hostApp.getDelayTimeDirect(str);
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public Class getHostActivity(int i) {
        return this.hostApp.getHostActivity(i);
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public Typeface getHostTypeface(int i) {
        return this.hostApp.getHostTypeface(i);
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public Observable<String> getRecommendHashTag(C2360621HMb c2360621HMb) {
        return this.hostApp.getRecommendHashTag(c2360621HMb);
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public void killChildProcess(Context context) {
        this.hostApp.killChildProcess(context);
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public InterfaceC10936049j liveCircleView(Context context) {
        return this.hostApp.liveCircleView(context);
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public void registerLiveLifeCycleListener(InterfaceC1269100j1N interfaceC1269100j1N) {
        this.hostApp.registerLiveLifeCycleListener(interfaceC1269100j1N);
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp
    public void setStartLivePageSize2Camera(int i) {
        IHostApp iHostApp = this.hostApp;
        if (iHostApp != null) {
            iHostApp.setStartLivePageSize2Camera(i);
        }
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public void transCloudControlCommand(JSONObject jSONObject) {
        this.hostApp.transCloudControlCommand(jSONObject);
    }

    public HostAppWrapper(IHostApp iHostApp) {
        this.hostApp = iHostApp;
        ServiceManager.registerService(IHostApp.class, this);
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp
    public List<Class> getAllWatchLiveActivity(boolean z) {
        return this.hostApp.getAllWatchLiveActivity(z);
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public void openWallet(Activity activity) {
        if (LiveFlavorUtils.isDouyin) {
            this.hostApp.openWallet(activity);
        } else {
            TTLiveSDKContext.getLiveService().openWallet(activity, "");
        }
    }

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public String replaceBrand(String str) {
        return this.hostApp.replaceBrand(str);
    }

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public String replaceBrand(int i) {
        return this.hostApp.replaceBrand(i);
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public void centerIconToast(Context context, Map<String, Object> map) {
        this.hostApp.centerIconToast(context, map);
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public void checkBindHelpShow(FragmentActivity fragmentActivity, String str) {
        this.hostApp.checkBindHelpShow(fragmentActivity, str);
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public Uri getUriForFile(Context context, File file) {
        return this.hostApp.getUriForFile(context, file);
    }

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public void installToolsPlugin(Context context, IToolsPluginInstallCallback iToolsPluginInstallCallback) {
        this.hostApp.installToolsPlugin(context, iToolsPluginInstallCallback);
    }

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public String replaceBrand(String str, HashMap<String, String> map) {
        return this.hostApp.replaceBrand(str, map);
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public void sendHostLogEvent(String str, Bundle bundle) {
        this.hostApp.sendHostLogEvent(str, bundle);
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public boolean startVideoRecordActivity(Activity activity, String str) {
        return this.hostApp.startVideoRecordActivity(activity, str);
    }

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public String replaceBrand(int i, HashMap<String, String> map) {
        return this.hostApp.replaceBrand(i, map);
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public void checkAndShowGuide(FragmentActivity fragmentActivity, String str, String str2) {
        this.hostApp.checkAndShowGuide(fragmentActivity, str, str2);
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp
    public void makeShowCustomToast(String str, int i, boolean z) {
        this.hostApp.makeShowCustomToast(str, i, z);
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public Dialog selectHashTag(Context context, C2360621HMb c2360621HMb, InterfaceC2360691HMi interfaceC2360691HMi) {
        return this.hostApp.selectHashTag(context, c2360621HMb, interfaceC2360691HMi);
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public void systemToast(Context context, String str, int i) {
        this.hostApp.systemToast(context, str, i);
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public void centerToast(Context context, String str, int i) {
        this.hostApp.centerToast(context, str, i);
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public void centerToast(Context context, String str, int i, boolean z) {
        this.hostApp.centerToast(context, str, i, z);
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp
    public void showSwitchAccount(Activity activity, SwitchAccountSource switchAccountSource, List<String> list, C0VSU c0vsu) {
        this.hostApp.showSwitchAccount(activity, switchAccountSource, list, c0vsu);
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public void startBindMobileFullFragment(Activity activity, String str, String str2, InterfaceC1034210cuW interfaceC1034210cuW) {
        this.hostApp.startBindMobileFullFragment(activity, str, str2, interfaceC1034210cuW);
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public void startBindPhoneDialogFragment(Activity activity, String str, String str2, InterfaceC1034210cuW interfaceC1034210cuW) {
        this.hostApp.startBindPhoneDialogFragment(activity, str, str2, interfaceC1034210cuW);
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp
    public void doActionWithToken(String str, String str2, String str3, JSONObject jSONObject, InterfaceC300720Bjn interfaceC300720Bjn) {
        this.hostApp.doActionWithToken(str, str2, str3, jSONObject, interfaceC300720Bjn);
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public void startBindSafeMobileFullFragment(Activity activity, String str, String str2, Bundle bundle, InterfaceC1034210cuW interfaceC1034210cuW) {
        this.hostApp.startBindSafeMobileFullFragment(activity, str, str2, bundle, interfaceC1034210cuW);
    }
}
