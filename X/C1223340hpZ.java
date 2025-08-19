package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hpZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1223340hpZ {
    public static final Keva LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("storage_key_auto_scan_when_paused_helper", 1);

    @JvmStatic
    public static final boolean LIZ(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        return LIZ.getBoolean(uid, true);
    }
}
