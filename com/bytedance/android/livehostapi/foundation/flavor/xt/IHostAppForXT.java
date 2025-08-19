package com.bytedance.android.livehostapi.foundation.flavor.xt;

import X.InterfaceC1034210cuW;
import X.InterfaceC1269100j1N;
import android.app.Activity;
import android.content.Context;
import com.bytedance.android.live.base.IService;
import java.util.List;

/* loaded from: classes34.dex */
public interface IHostAppForXT extends IService {
    void centerToast(Context context, String str, int i);

    void centerToast(Context context, String str, int i, boolean z);

    List<Class> getAllLiveActivity();

    String getAudioAccessibilityServiceName();

    String getBgBroadcastServiceName();

    Activity getCurrentActivity();

    Class getHostActivity(int i);

    Class getLiveActivityClass();

    Activity getTopActivity();

    void registerLiveLifeCycleListener(InterfaceC1269100j1N interfaceC1269100j1N);

    boolean shouldUseScopedStorage();

    void startBindMobileFullFragment(Activity activity, String str, String str2, InterfaceC1034210cuW interfaceC1034210cuW);

    void systemToast(Context context, String str, int i);
}
