package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.0gBw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1160330gBw {
    public static final Set<String> LIZ = new HashSet(Arrays.asList("addCommonParams", "putCommonParams", "getSDKCommonParams", "openSchema", "openLynxDialog", "getServerTime", "getSettingsService", "checkIsCrossZoneUser", "getRedirectSchema", "getAccountAllData", "getActHash", "getTaskTabFragment", "getLuckyLynxView", "getGeckoOfflinePath", "executeTask", "stashTask", "stashPopTaskByType", "stashPopTaskById", "stashPopTaskByUniqueType", "getGeckoOfflinePath", "showDebugTool", "hideDebugTool"));
    public static final Set<String> LIZIZ = new HashSet(Arrays.asList("updateSettings", "registerServerTimeListener", "registerNotifyCheckCrossCallback"));

    public static <T> T LIZ(Class<T> cls, T t2) {
        try {
            return (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(cls.getClassLoader(), cls.getInterfaces(), new C1160320gBv(t2));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc38.api.man.LuckyInitOptimizeHelper", "createProxy", "java/lang/Throwable", ProfileManager.VERSION);
            return t2;
        }
    }
}
