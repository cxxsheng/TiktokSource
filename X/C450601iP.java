package X;

import com.GlobalProxyLancet;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.01iP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C450601iP {
    public static Set<int[]> LIZ() {
        try {
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.text.EmojiConsistency").getMethod("getEmojiConsistencySet", new Class[0]), null, new Object[0]);
            if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke == null) {
                return Collections.emptySet();
            }
            Set<int[]> set = (Set) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
            Iterator<int[]> it = set.iterator();
            while (it.hasNext()) {
                if (!(it.next() instanceof int[])) {
                    return Collections.emptySet();
                }
            }
            return set;
        } catch (Throwable unused) {
            return Collections.emptySet();
        }
    }
}
