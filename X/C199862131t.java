package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;

/* renamed from: X.131t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C199862131t {
    public static Keva LIZ;
    public static boolean LIZIZ;

    public static Keva LIZ() {
        Keva keva = LIZ;
        if (keva == null && !LIZIZ) {
            synchronized ("repo_client_ai_track_kv") {
                if (LIZ == null) {
                    LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("repo_client_ai_track_kv", 0);
                }
            }
            LIZIZ = true;
            return LIZ;
        }
        return keva;
    }
}
