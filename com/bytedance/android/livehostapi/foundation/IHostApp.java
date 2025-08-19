package com.bytedance.android.livehostapi.foundation;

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
import com.bytedance.android.livehostapi.business.depend.openplatform.IHostOpenPlatformGameService;
import com.bytedance.android.livehostapi.foundation.depend.SwitchAccountSource;
import io.reactivex.Observable;
import java.io.File;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public interface IHostApp extends IMiddlewareHostApp, IHostAppForSaas {
    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    C0B4N avatarBorderController();

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    void centerIconToast(Context context, Map<String, Object> map);

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    void centerToast(Context context, String str, int i);

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    void centerToast(Context context, String str, int i, boolean z);

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    void checkAndShowGuide(FragmentActivity fragmentActivity, String str, String str2);

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    void checkBindHelpShow(FragmentActivity fragmentActivity, String str);

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    InterfaceC300730Bjo createHostWebViewHolder(Activity activity);

    void doActionWithToken(String str, String str2, String str3, JSONObject jSONObject, InterfaceC300720Bjn interfaceC300720Bjn);

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    void enterRecorderActivity(Activity activity);

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    List<Activity> getAllActivity();

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    List<Class> getAllLiveActivity();

    List<Class> getAllWatchLiveActivity();

    List<Class> getAllWatchLiveActivity(boolean z);

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    String getAudioAccessibilityServiceName();

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    String getBgBroadcastServiceName();

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    Activity getCurrentActivity();

    InterfaceC300740Bjp getGameCenterService();

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    Class getHostActivity(int i);

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    Typeface getHostTypeface(int i);

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    Class getLiveActivityClass();

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    Activity getMainActivity();

    IHostOpenPlatformGameService getOpenPlatformGameService();

    Activity getPreviousActivity();

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    Observable<String> getRecommendHashTag(C2360621HMb c2360621HMb);

    String getRecordServiceName();

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    int getRenderThreadId();

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    String getSessionId();

    String getTimingCloseActivityName();

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    Activity getTopActivity();

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    Uri getUriForFile(Context context, File file);

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    Boolean isHostPlaying();

    Boolean isHostUnMutePlaying();

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    void killChildProcess(Context context);

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    InterfaceC10936049j liveCircleView(Context context);

    void makeShowCustomToast(String str, int i, boolean z);

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    void openWallet(Activity activity);

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    void registerLiveLifeCycleListener(InterfaceC1269100j1N interfaceC1269100j1N);

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    Dialog selectHashTag(Context context, C2360621HMb c2360621HMb, InterfaceC2360691HMi interfaceC2360691HMi);

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    void sendHostLogEvent(String str, Bundle bundle);

    void setStartLivePageSize2Camera(int i);

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    boolean shouldUseScopedStorage();

    void showSwitchAccount(Activity activity, SwitchAccountSource switchAccountSource, List<String> list, C0VSU c0vsu);

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    void startBindMobileFullFragment(Activity activity, String str, String str2, InterfaceC1034210cuW interfaceC1034210cuW);

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    void startBindPhoneDialogFragment(Activity activity, String str, String str2, InterfaceC1034210cuW interfaceC1034210cuW);

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    void startBindSafeMobileFullFragment(Activity activity, String str, String str2, Bundle bundle, InterfaceC1034210cuW interfaceC1034210cuW);

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    boolean startVideoRecordActivity(Activity activity, String str);

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    void systemToast(Context context, String str, int i);

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    void transCloudControlCommand(JSONObject jSONObject);
}
