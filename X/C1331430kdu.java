package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;

/* renamed from: X.0kdu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1331430kdu {
    public static final HashMap<String, Boolean> LIZ = new HashMap<>();
    public static final HashMap<String, Long> LIZIZ;
    public static final HashMap<String, String> LIZJ;

    static {
        new HashMap();
        LIZIZ = new HashMap<>();
        LIZJ = new HashMap<>();
    }

    public static boolean LIZLLL() {
        if (LIZ("aweme_app", "use_dynamic_cover")) {
            return true;
        }
        String strLJ = LJ("aweme_app", "use_dynamic_cover");
        HashMap<String, Boolean> map = LIZ;
        if (map.containsKey(strLJ)) {
            return map.get(strLJ).booleanValue();
        }
        return KevaSpAopHook.getSharedPreferences(C840820Wrt.LIZJ(), "aweme_app", 0).getBoolean("use_dynamic_cover", true);
    }

    public static boolean LIZ(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            return false;
        }
        return true;
    }

    public static String LJ(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }

    public static String LIZJ(String str, String str2) {
        if (LIZ(str, str2)) {
            return "";
        }
        String strLJ = LJ(str, str2);
        HashMap<String, String> map = LIZJ;
        if (map.containsKey(strLJ)) {
            return map.get(strLJ);
        }
        return KevaSpAopHook.getSharedPreferences(C840820Wrt.LIZJ(), str, 0).getString(str2, "");
    }

    public static void LJI(String str, String str2, String str3) {
        KevaSpAopHook.getSharedPreferences(C840820Wrt.LIZJ(), str, 0).edit().putString(str2, str3).apply();
        LIZJ.put(LJ(str, str2), str3);
    }

    public static long LIZIZ(long j, String str, String str2) {
        if (LIZ(str, str2)) {
            return j;
        }
        String strLJ = LJ(str, str2);
        HashMap<String, Long> map = LIZIZ;
        if (map.containsKey(strLJ)) {
            return map.get(strLJ).longValue();
        }
        return KevaSpAopHook.getSharedPreferences(C840820Wrt.LIZJ(), str, 0).getLong(str2, j);
    }

    public static void LJFF(long j, String str, String str2) {
        KevaSpAopHook.getSharedPreferences(C840820Wrt.LIZJ(), str, 0).edit().putLong(str2, j).apply();
        LIZIZ.put(LJ(str, str2), Long.valueOf(j));
    }
}
