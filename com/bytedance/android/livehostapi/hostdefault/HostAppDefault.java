package com.bytedance.android.livehostapi.hostdefault;

import X.C0B4N;
import X.C0VSU;
import X.C1606010rmm;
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
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public class HostAppDefault implements IHostApp {
    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public C0B4N avatarBorderController() {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public void centerIconToast(Context context, Map<String, Object> map) {
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public void centerToast(Context context, String str, int i) {
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public void centerToast(Context context, String str, int i, boolean z) {
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public void checkAndShowGuide(FragmentActivity fragmentActivity, String str, String str2) {
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public void checkBindHelpShow(FragmentActivity fragmentActivity, String str) {
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostAppForSaas
    public final /* synthetic */ void checkUploadPlugin(Context context, Boolean bool, IPluginInstallCallback iPluginInstallCallback) {
        IHostAppForSaas.CC.$default$checkUploadPlugin(this, context, bool, null);
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public InterfaceC300730Bjo createHostWebViewHolder(Activity activity) {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp
    public void doActionWithToken(String str, String str2, String str3, JSONObject jSONObject, InterfaceC300720Bjn interfaceC300720Bjn) {
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public void enterRecorderActivity(Activity activity) {
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public List<Class> getAllLiveActivity() {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp
    public List<Class> getAllWatchLiveActivity() {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp
    public List<Class> getAllWatchLiveActivity(boolean z) {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public long getAppStorageByMB() {
        return 0L;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public String getAudioAccessibilityServiceName() {
        return "";
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public String getBgBroadcastServiceName() {
        return "";
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public Activity getCurrentActivity() {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp
    public InterfaceC300740Bjp getGameCenterService() {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public Class getHostActivity(int i) {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public Typeface getHostTypeface(int i) {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public Class getLiveActivityClass() {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public Activity getMainActivity() {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public Map<String, String> getNQEParams() {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp
    public IHostOpenPlatformGameService getOpenPlatformGameService() {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp
    public Activity getPreviousActivity() {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public Observable<String> getRecommendHashTag(C2360621HMb c2360621HMb) {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp
    public String getRecordServiceName() {
        return "";
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public int getRenderThreadId() {
        return -1;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public String getSessionId() {
        return "";
    }

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public ITTNetNQEConfigHelper getTTNetNQEConfigHelper() {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp
    public String getTimingCloseActivityName() {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public Activity getTopActivity() {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public long getTotalStorageByMB() {
        return 0L;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public Uri getUriForFile(Context context, File file) {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public boolean isToolsPluginReady() {
        return true;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public void killChildProcess(Context context) {
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public InterfaceC10936049j liveCircleView(Context context) {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp
    public void makeShowCustomToast(String str, int i, boolean z) {
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public void openWallet(Activity activity) {
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public void registerLiveLifeCycleListener(InterfaceC1269100j1N interfaceC1269100j1N) {
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public Dialog selectHashTag(Context context, C2360621HMb c2360621HMb, InterfaceC2360691HMi interfaceC2360691HMi) {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public void sendHostLogEvent(String str, Bundle bundle) {
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp
    public void setStartLivePageSize2Camera(int i) {
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public boolean shouldUseScopedStorage() {
        return false;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp
    public void showSwitchAccount(Activity activity, SwitchAccountSource switchAccountSource, List<String> list, C0VSU c0vsu) {
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public void startBindMobileFullFragment(Activity activity, String str, String str2, InterfaceC1034210cuW interfaceC1034210cuW) {
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public void startBindPhoneDialogFragment(Activity activity, String str, String str2, InterfaceC1034210cuW interfaceC1034210cuW) {
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public void startBindSafeMobileFullFragment(Activity activity, String str, String str2, Bundle bundle, InterfaceC1034210cuW interfaceC1034210cuW) {
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public boolean startVideoRecordActivity(Activity activity, String str) {
        return false;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public void systemToast(Context context, String str, int i) {
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public void transCloudControlCommand(JSONObject jSONObject) {
    }

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public Boolean isAvatarAnimRunning() {
        return Boolean.FALSE;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public Boolean isHostPlaying() {
        return Boolean.FALSE;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp
    public Boolean isHostUnMutePlaying() {
        return Boolean.FALSE;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public List<Activity> getAllActivity() {
        return new LinkedList();
    }

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public Long getDelayTimeDirect(String str) {
        return 0L;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public String replaceBrand(int i) {
        return replaceBrand(C1606010rmm.LIZ.getString(i));
    }

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public String replaceBrand(String str) {
        if (str == null) {
            return "";
        }
        return str.replace("{social_brand}", "日常");
    }

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public void installToolsPlugin(Context context, IToolsPluginInstallCallback iToolsPluginInstallCallback) {
        iToolsPluginInstallCallback.onSuccess();
    }

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public String replaceBrand(int i, HashMap<String, String> map) {
        return replaceBrand(C1606010rmm.LIZ.getString(i), map);
    }

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public String replaceBrand(String str, HashMap<String, String> map) {
        if (str == null) {
            return "";
        }
        return str.replace("{social_brand}", "日常");
    }
}
