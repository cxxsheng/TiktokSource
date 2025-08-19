package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.134f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C199926134f {
    public static Keva LIZ;
    public static boolean LIZIZ;

    public static Keva LIZJ() {
        Keva keva = LIZ;
        if (keva == null && !LIZIZ) {
            synchronized ("repo_client_ai_kv") {
                if (LIZ == null) {
                    LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("repo_client_ai_kv", 0);
                }
            }
            LIZIZ = true;
            return LIZ;
        }
        return keva;
    }

    public static long LIZLLL(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return LJ(key, 0L);
    }

    public static String LJFF(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return LJI(key, "");
    }

    public static void LJIIIIZZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Keva kevaLIZJ = LIZJ();
        if (kevaLIZJ != null) {
            kevaLIZJ.erase(key);
        }
    }

    public static String[] LJII(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Keva kevaLIZJ = LIZJ();
        if (kevaLIZJ == null) {
            return null;
        }
        return kevaLIZJ.getStringArray(key, null);
    }

    public static float LIZ(String key, float f) {
        Intrinsics.checkNotNullParameter(key, "key");
        Keva kevaLIZJ = LIZJ();
        if (kevaLIZJ != null) {
            return kevaLIZJ.getFloat(key, f);
        }
        return f;
    }

    public static int LIZIZ(String key, int i) {
        Intrinsics.checkNotNullParameter(key, "key");
        Keva kevaLIZJ = LIZJ();
        if (kevaLIZJ != null) {
            return kevaLIZJ.getInt(key, i);
        }
        return i;
    }

    public static long LJ(String key, long j) {
        Intrinsics.checkNotNullParameter(key, "key");
        Keva kevaLIZJ = LIZJ();
        if (kevaLIZJ != null) {
            return kevaLIZJ.getLong(key, j);
        }
        return j;
    }

    public static void LJIIIZ(String key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        Keva kevaLIZJ = LIZJ();
        if (kevaLIZJ != null) {
            kevaLIZJ.storeBoolean(key, z);
        }
    }

    public static void LJIIJ(String key, float f) {
        Intrinsics.checkNotNullParameter(key, "key");
        Keva kevaLIZJ = LIZJ();
        if (kevaLIZJ != null) {
            kevaLIZJ.storeFloat(key, f);
        }
    }

    public static void LJIIJJI(String key, int i) {
        Intrinsics.checkNotNullParameter(key, "key");
        Keva kevaLIZJ = LIZJ();
        if (kevaLIZJ != null) {
            kevaLIZJ.storeInt(key, i);
        }
    }

    public static void LJIIL(String key, long j) {
        Intrinsics.checkNotNullParameter(key, "key");
        Keva kevaLIZJ = LIZJ();
        if (kevaLIZJ != null) {
            kevaLIZJ.storeLong(key, j);
        }
    }

    public static void LJIILJJIL(String key, String[] strArr) {
        Intrinsics.checkNotNullParameter(key, "key");
        Keva kevaLIZJ = LIZJ();
        if (kevaLIZJ != null) {
            kevaLIZJ.storeStringArray(key, strArr);
        }
    }

    public static String LJI(String key, String defaultValue) {
        String string;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        Keva kevaLIZJ = LIZJ();
        if (kevaLIZJ != null && (string = kevaLIZJ.getString(key, defaultValue)) != null) {
            return string;
        }
        return defaultValue;
    }

    public static void LJIILIIL(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Keva kevaLIZJ = LIZJ();
        if (kevaLIZJ != null) {
            kevaLIZJ.storeString(key, value);
        }
    }
}
