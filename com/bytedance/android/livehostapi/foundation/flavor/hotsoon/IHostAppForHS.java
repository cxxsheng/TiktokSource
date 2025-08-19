package com.bytedance.android.livehostapi.foundation.flavor.hotsoon;

import X.InterfaceC1034210cuW;
import X.InterfaceC1269100j1N;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.base.IService;
import java.io.File;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public interface IHostAppForHS extends IService {
    void centerToast(Context context, String str, int i);

    void checkAndShowGuide(FragmentActivity fragmentActivity, String str, String str2);

    void checkBindHelpShow(FragmentActivity fragmentActivity, String str);

    void enterRecorderActivity(Activity activity);

    List<Class> getAllLiveActivity();

    String getAudioAccessibilityServiceName();

    String getBgBroadcastServiceName();

    Activity getCurrentActivity();

    Class getHostActivity(int i);

    String getSessionId();

    Activity getTopActivity();

    Uri getUriForFile(Context context, File file);

    void openWallet(Activity activity);

    void registerLiveLifeCycleListener(InterfaceC1269100j1N interfaceC1269100j1N);

    boolean shouldUseScopedStorage();

    void startBindMobileFullFragment(Activity activity, String str, String str2, InterfaceC1034210cuW interfaceC1034210cuW);

    void startBindPhoneDialogFragment(Activity activity, String str, String str2, InterfaceC1034210cuW interfaceC1034210cuW);

    boolean startVideoRecordActivity(Activity activity, String str);

    void systemToast(Context context, String str, int i);

    void transCloudControlCommand(JSONObject jSONObject);
}
