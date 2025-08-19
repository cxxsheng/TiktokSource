package X;

import android.os.Build;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttve.nativePort.TELogcat;

/* renamed from: X.0vvP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1765120vvP {
    public static String LIZ = "VESDK-";
    public static byte LIZIZ = 7;

    public static String LJFF(String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            try {
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("%[^n]+n").matcher(str).find()) {
                    str = str.replace("%", "*");
                    return str;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ve.VELogUtil", "getSafeString", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return str;
    }

    public static void LIZ(String str, String str2) {
        if ((LIZIZ & 8) != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LIZ);
            sb.append(str);
            TELogcat.Log((byte) 8, StringBuilderCache.release(sb), str2);
        }
    }

    public static void LIZJ(String str, String str2) {
        if ((LIZIZ & 1) != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LIZ);
            sb.append(str);
            TELogcat.Log((byte) 1, StringBuilderCache.release(sb), str2);
        }
    }

    public static void LJI(String str, String str2) {
        if ((LIZIZ & 4) != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LIZ);
            sb.append(str);
            TELogcat.Log((byte) 4, StringBuilderCache.release(sb), str2);
        }
    }

    public static void LJII(String str, String str2) {
        if ((LIZIZ & 16) != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LIZ);
            sb.append(str);
            TELogcat.Log((byte) 16, StringBuilderCache.release(sb), str2);
        }
    }

    public static void LJIIIIZZ(String str, String str2) {
        if ((LIZIZ & 2) != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LIZ);
            sb.append(str);
            TELogcat.Log((byte) 2, StringBuilderCache.release(sb), str2);
        }
    }

    public static void LIZIZ(Class<?> cls, String str, Throwable th) {
        if ((LIZIZ & 1) != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LIZ);
            sb.append(cls.getSimpleName());
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append("\n***StackTrace***\n");
            sb2.append(Log.getStackTraceString(th));
            TELogcat.Log((byte) 1, strRelease, StringBuilderCache.release(sb2));
        }
    }

    public static void LIZLLL(String str, String str2, Throwable th) {
        if ((LIZIZ & 1) != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LIZ);
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str2);
            sb2.append("\n***StackTrace***\n");
            sb2.append(Log.getStackTraceString(th));
            TELogcat.Log((byte) 1, strRelease, StringBuilderCache.release(sb2));
        }
    }

    public static String LJ(String str, String str2, C1765170vvU... c1765170vvUArr) {
        StringBuilder sb = new StringBuilder(String.format("%s; (Msg): {%s}; ", str, str2));
        for (C1765170vvU c1765170vvU : c1765170vvUArr) {
            if (c1765170vvU != null) {
                sb.append(String.format("(%s): {%s}[%s], ", c1765170vvU.LIZ, c1765170vvU.LIZIZ, c1765170vvU.LIZJ));
            }
        }
        sb.append("_for_auto_analysis_");
        return sb.toString();
    }
}
