package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.153b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C204992153b {
    public static void LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doGetGeckoPpeEnv() res = ");
        sb.append("");
        C1147990fs2.LIZLLL("lucky_env", StringBuilderCache.release(sb));
    }

    public static void LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doGetPpeEnv() res = ");
        sb.append("");
        C1147990fs2.LIZLLL("lucky_env", StringBuilderCache.release(sb));
    }

    public static void LIZJ(int i) {
        Keva repo;
        if (i != 1) {
            if (i == 2 && (repo = Keva.getRepo("hybrid_debug_settings")) != null) {
                repo.storeString("gecko_deployment", "online");
                return;
            }
            return;
        }
        Keva repo2 = Keva.getRepo("hybrid_debug_settings");
        if (repo2 == null) {
            return;
        }
        repo2.storeString("gecko_deployment", "local_test");
    }
}
