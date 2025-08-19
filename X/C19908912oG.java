package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;

/* renamed from: X.12oG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19908912oG {
    public static Keva LIZ;
    public static boolean LIZIZ;

    public static Keva LIZ() {
        Keva keva = LIZ;
        if (keva == null && !LIZIZ) {
            if (C19908812oF.LIZ) {
                System.currentTimeMillis();
            }
            synchronized ("kv_solaria_portraits_cache") {
                if (LIZ == null) {
                    LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("kv_solaria_portraits_cache", 0);
                }
            }
            LIZIZ = true;
            if (C19908812oF.LIZ) {
                System.currentTimeMillis();
            }
            return LIZ;
        }
        return keva;
    }
}
