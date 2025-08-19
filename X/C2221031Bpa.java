package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Bpa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2221031Bpa {
    public static Keva LIZ;

    public static long LIZ() {
        return LIZIZ().getLong("scan_cache_size", 0L);
    }

    public static Keva LIZIZ() {
        if (LIZ == null) {
            LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("disk_clean_state", 1);
        }
        Keva keva = LIZ;
        Intrinsics.checkNotNull(keva);
        return keva;
    }
}
