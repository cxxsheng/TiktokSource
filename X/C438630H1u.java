package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;

/* renamed from: X.0H1u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C438630H1u {
    public static boolean LIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(C438630H1u.class.getClassLoader(), str) == null) {
            return false;
        }
        return true;
    }
}
