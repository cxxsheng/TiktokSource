package com.bytedance.android.gamecp.host_api.service;

import X.InterfaceC1422990n1a;
import X.InterfaceC2252571CzM;
import android.app.Activity;
import android.content.Context;
import android.graphics.Typeface;
import com.bytedance.android.gamecp.host_api.model.PushInfo;
import com.bytedance.android.gamecp.host_api.service.depend.IPluginInstallCallback;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes35.dex */
public interface IHostAppService extends IBaseHostService {
    void centerToast(Context context, String str, int i);

    void checkUploadPlugin(Context context, boolean z, IPluginInstallCallback iPluginInstallCallback);

    void cjPay(Context context, String str, String str2, Map<String, String> map, String str3, Map<String, String> map2, Map<String, String> map3, InterfaceC1422990n1a interfaceC1422990n1a);

    Activity[] getActivityStack();

    String getAppLogCurrentSessionId();

    Activity getCurrentActivity();

    float getDeviceScore();

    void getFont(Context context, String str, Function1<? super Typeface, Unit> function1);

    float getFontScale();

    Activity getMainActivity();

    Map<String, String> getNQEParams();

    Activity getPreviousActivity();

    Activity getResumedActivity();

    String getSessionId();

    Activity getTopActivity();

    Activity getValidTopActivity();

    boolean isAppBackground();

    boolean isPreinstall();

    void makeShowCustomToast(Context context, String str, int i);

    void registerLiveLifeCycleListener(InterfaceC2252571CzM interfaceC2252571CzM);

    void showLocalInnerPush(PushInfo pushInfo);

    void startFileCacheClean(Activity activity);
}
