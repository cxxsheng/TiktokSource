package com.bytedance.android.livehostapi.foundation.flavor.douyin;

import X.C0B4N;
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
import android.os.Bundle;
import com.bytedance.android.live.base.IService;
import io.reactivex.Observable;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public interface IHostAppForDouyin extends IService {
    C0B4N avatarBorderController();

    void centerIconToast(Context context, Map<String, Object> map);

    void centerToast(Context context, String str, int i);

    InterfaceC300730Bjo createHostWebViewHolder(Activity activity);

    void doActionWithToken(String str, String str2, String str3, JSONObject jSONObject, InterfaceC300720Bjn interfaceC300720Bjn);

    List<Class> getAllLiveActivity();

    List<Class> getAllWatchLiveActivity();

    String getAudioAccessibilityServiceName();

    String getBgBroadcastServiceName();

    Activity getCurrentActivity();

    Long getDelayTimeDirect(String str);

    InterfaceC300740Bjp getGameCenterService();

    Class getHostActivity(int i);

    Activity getMainActivity();

    Map<String, String> getNQEParams();

    Observable<String> getRecommendHashTag(C2360621HMb c2360621HMb);

    String getRecordServiceName();

    String getSessionId();

    Activity getTopActivity();

    Boolean isHostPlaying();

    Boolean isHostUnMutePlaying();

    InterfaceC10936049j liveCircleView(Context context);

    void openWallet(Activity activity);

    void registerLiveLifeCycleListener(InterfaceC1269100j1N interfaceC1269100j1N);

    Dialog selectHashTag(Context context, C2360621HMb c2360621HMb, InterfaceC2360691HMi interfaceC2360691HMi);

    void sendHostLogEvent(String str, Bundle bundle);

    boolean shouldUseScopedStorage();

    void startBindMobileFullFragment(Activity activity, String str, String str2, InterfaceC1034210cuW interfaceC1034210cuW);

    void startBindPhoneDialogFragment(Activity activity, String str, String str2, InterfaceC1034210cuW interfaceC1034210cuW);

    boolean startVideoRecordActivity(Activity activity, String str);

    void systemToast(Context context, String str, int i);
}
