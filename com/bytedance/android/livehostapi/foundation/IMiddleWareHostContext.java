package com.bytedance.android.livehostapi.foundation;

import X.C19RC;
import X.InterfaceC462501kK;
import android.content.Context;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.livehostapi.foundation.depend.HostLargeFontParam;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes25.dex */
public interface IMiddleWareHostContext extends IService {
    int appId();

    String appName();

    Context context();

    String ecHostAppId();

    String getChannel();

    String getDevicePlatform();

    String getEffectSDKVersion();

    Map<String, String> getFEParamExtra();

    <T> T getHostABValue(String str, String str2, T t2, T t3);

    C19RC getHostBoeParams();

    HostLargeFontParam getHostLargeFontModeParams();

    String getServerDeviceId();

    Map<String, Object> getSettings(List<String> list);

    int getTopSpaceHeight();

    Object getUgSettingsByKey(int i, String str);

    void getUgSettingsByKey(int i, List<String> list, InterfaceC462501kK interfaceC462501kK);

    int getUpdateVersionCode();

    String getVersionCode();

    String getVersionName();

    int hostAppId();

    void initDownloadableModelSupport();

    void initDownloadableModelSupportSafely();

    void initHostJsbRegister();

    boolean isBoe();

    Boolean isDarkMode();

    boolean isFoldDevice();

    boolean isLocalTest();

    boolean isNeedProtectUnderage();

    boolean isOscarRun(Context context);

    boolean isTransparentStatusBar();

    void linkNSForLive();

    int liveId();

    /* renamed from: com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static String $default$ecHostAppId(IMiddleWareHostContext iMiddleWareHostContext) {
            return "";
        }

        public static Map $default$getSettings(IMiddleWareHostContext iMiddleWareHostContext, List list) {
            return null;
        }

        public static Object $default$getUgSettingsByKey(IMiddleWareHostContext iMiddleWareHostContext, int i, String str) {
            return null;
        }

        public static int $default$hostAppId(IMiddleWareHostContext iMiddleWareHostContext) {
            return 0;
        }

        public static void $default$initHostJsbRegister(IMiddleWareHostContext iMiddleWareHostContext) {
        }

        public static Map $default$getFEParamExtra(IMiddleWareHostContext iMiddleWareHostContext) {
            return new HashMap();
        }
    }
}
