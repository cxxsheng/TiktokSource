package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01YR, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01YR {
    public static final Keva LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("mall_category_tab_config", 0);

    public static String LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Keva keva = LIZ;
        if (keva != null) {
            return keva.getString(key, "");
        }
        return null;
    }
}
