package com.bytedance.android.livehostapi.foundation;

import X.C0B4N;
import X.C2360621HMb;
import X.InterfaceC1034210cuW;
import X.InterfaceC10936049j;
import X.InterfaceC1269100j1N;
import X.InterfaceC2360691HMi;
import X.InterfaceC300730Bjo;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.livehostapi.foundation.depend.ITTNetNQEConfigHelper;
import com.bytedance.android.livehostapi.foundation.depend.IToolsPluginInstallCallback;
import io.reactivex.Observable;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public interface IMiddlewareHostApp extends IService {
    C0B4N avatarBorderController();

    void centerIconToast(Context context, Map<String, Object> map);

    void centerToast(Context context, String str, int i);

    void centerToast(Context context, String str, int i, boolean z);

    void checkAndShowGuide(FragmentActivity fragmentActivity, String str, String str2);

    void checkBindHelpShow(FragmentActivity fragmentActivity, String str);

    InterfaceC300730Bjo createHostWebViewHolder(Activity activity);

    void enterRecorderActivity(Activity activity);

    List<Activity> getAllActivity();

    List<Class> getAllLiveActivity();

    long getAppStorageByMB();

    String getAudioAccessibilityServiceName();

    String getBgBroadcastServiceName();

    Activity getCurrentActivity();

    Long getDelayTimeDirect(String str);

    Class getHostActivity(int i);

    Typeface getHostTypeface(int i);

    Class getLiveActivityClass();

    Activity getMainActivity();

    Map<String, String> getNQEParams();

    Observable<String> getRecommendHashTag(C2360621HMb c2360621HMb);

    int getRenderThreadId();

    String getSessionId();

    ITTNetNQEConfigHelper getTTNetNQEConfigHelper();

    Activity getTopActivity();

    long getTotalStorageByMB();

    Uri getUriForFile(Context context, File file);

    void installToolsPlugin(Context context, IToolsPluginInstallCallback iToolsPluginInstallCallback);

    Boolean isAvatarAnimRunning();

    Boolean isHostPlaying();

    boolean isToolsPluginReady();

    void killChildProcess(Context context);

    InterfaceC10936049j liveCircleView(Context context);

    void openWallet(Activity activity);

    void registerLiveLifeCycleListener(InterfaceC1269100j1N interfaceC1269100j1N);

    String replaceBrand(int i);

    String replaceBrand(int i, HashMap<String, String> map);

    String replaceBrand(String str);

    String replaceBrand(String str, HashMap<String, String> map);

    Dialog selectHashTag(Context context, C2360621HMb c2360621HMb, InterfaceC2360691HMi interfaceC2360691HMi);

    void sendHostLogEvent(String str, Bundle bundle);

    boolean shouldUseScopedStorage();

    void startBindMobileFullFragment(Activity activity, String str, String str2, InterfaceC1034210cuW interfaceC1034210cuW);

    void startBindPhoneDialogFragment(Activity activity, String str, String str2, InterfaceC1034210cuW interfaceC1034210cuW);

    void startBindSafeMobileFullFragment(Activity activity, String str, String str2, Bundle bundle, InterfaceC1034210cuW interfaceC1034210cuW);

    boolean startVideoRecordActivity(Activity activity, String str);

    void systemToast(Context context, String str, int i);

    void transCloudControlCommand(JSONObject jSONObject);
}
