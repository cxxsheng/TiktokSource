package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.02NV, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02NV {
    public static final ConcurrentHashMap<String, String> LIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, Boolean> LIZIZ = new ConcurrentHashMap<>();

    public static boolean LIZ(String str) {
        ConcurrentHashMap<String, Boolean> concurrentHashMap = LIZIZ;
        Boolean bool = concurrentHashMap.get(str);
        if (bool != null) {
            return bool.booleanValue();
        }
        String str2 = LIZ.get(str);
        if (str2 == null) {
            return false;
        }
        File file = new File(str2);
        if (file.exists() && file.isFile()) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_JatoBoostLancet_load(str2);
                concurrentHashMap.put(str, Boolean.TRUE);
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.PluginFullPathSoLoader", "isPluginSoLoaded", "java/lang/Exception", ProfileManager.VERSION);
                LIZIZ.put(str, Boolean.FALSE);
            }
        }
        return false;
    }
}
