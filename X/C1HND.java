package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1HND, reason: invalid class name */
/* loaded from: classes48.dex */
public abstract class C1HND implements InterfaceC20309014Rx {
    public static Class LIZJ(String str) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str);
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getClazz(");
            sb.append(str);
            sb.append("): ");
            sb.append(e.getLocalizedMessage());
            if (StringBuilderCache.release(sb) != null) {
                C1HNS.LIZ.getClass();
                return null;
            }
            return null;
        }
    }
}
