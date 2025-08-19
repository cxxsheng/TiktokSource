package X;

import com.GlobalProxyLancet;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.01hg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C446101hg {
    public static final Map<String, Class<?>> LIZ = new ConcurrentHashMap();

    public static Class<?> LIZ(String str) {
        Map<String, Class<?>> map = LIZ;
        Class<?> cls = (Class) ((ConcurrentHashMap) map).get(str);
        if (cls == null) {
            Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str);
            ((ConcurrentHashMap) map).put(str, clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName);
            return clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
        }
        return cls;
    }
}
