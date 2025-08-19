package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lynx.webview.internal.AppInfo;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.deviceregister.DeviceRegisterManager;

/* renamed from: X.19qo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21708319qo implements InterfaceC21699519pO {
    public final AppInfo LIZ() {
        AppInfo appInfo = new AppInfo();
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        appInfo.setAppId(String.valueOf(appContextManager.getAppId()));
        appInfo.setChannel(appContextManager.getChannel());
        appInfo.setUpdateVersionCode(String.valueOf(appContextManager.getUpdateVersionCode()));
        appInfo.setDeviceId(DeviceRegisterManager.getDeviceId());
        if (ToolUtils.isMainProcess(appContextManager.getApplicationContext())) {
            appInfo.setIsMainProcess(ProfileManager.VERSION);
        }
        return appInfo;
    }
}
