package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13A6, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13A6 {
    public static Keva LIZ;
    public static boolean LIZIZ;

    public static Keva LIZJ() {
        Keva keva = LIZ;
        if (keva == null && !LIZIZ) {
            synchronized ("repo_client_ai_train_kv") {
                if (LIZ == null) {
                    LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("repo_client_ai_train_kv", 0);
                }
            }
            LIZIZ = true;
            return LIZ;
        }
        return keva;
    }

    public static int LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return LIZIZ(key);
    }

    public static int LIZIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Keva kevaLIZJ = LIZJ();
        if (kevaLIZJ == null) {
            return 0;
        }
        return kevaLIZJ.getInt(key, 0);
    }

    public static String[] LIZLLL(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Keva kevaLIZJ = LIZJ();
        if (kevaLIZJ == null) {
            return null;
        }
        return kevaLIZJ.getStringArray(key, null);
    }

    public static void LJ(String key, int i) {
        Intrinsics.checkNotNullParameter(key, "key");
        Keva kevaLIZJ = LIZJ();
        if (kevaLIZJ != null) {
            kevaLIZJ.storeInt(key, i);
        }
    }

    public static void LJFF(String key, String[] strArr) {
        Intrinsics.checkNotNullParameter(key, "key");
        Keva kevaLIZJ = LIZJ();
        if (kevaLIZJ != null) {
            kevaLIZJ.storeStringArray(key, strArr);
        }
    }
}
