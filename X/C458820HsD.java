package X;

import android.content.SharedPreferences;
import android.os.Build;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.Mira;
import com.bytedance.mira.log.MiraLogger;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import dalvik.system.BaseDexClassLoader;
import dalvik.system.PathClassLoader;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* renamed from: X.0HsD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C458820HsD {
    public static SharedPreferences LIZ;

    public static void LIZLLL(ClassLoader classLoader, ClassLoader classLoader2) {
        try {
            Field fieldLIZ = C02TL.LIZ(ClassLoader.class, "parent");
            if (fieldLIZ != null) {
                fieldLIZ.set(classLoader, classLoader2);
            }
        } catch (Exception unused) {
        }
    }

    public static void LIZ(String str, String str2) {
        if (LIZ == null) {
            LIZ = KevaSpAopHook.getSharedPreferences(Mira.LIZ, "plugin_oat_file_info", 0);
        }
        LIZ.edit().putString(str, str2).apply();
    }

    public static void LIZJ(String str, String str2, String str3) {
        String str4;
        if (C457930Hqm.LJ() && C440040H7f.LIZJ(Mira.LIZ)) {
            C458800HsB c458800HsB = C457700HqP.LIZ().LIZLLL;
            boolean z = false;
            if (LIZ == null) {
                LIZ = KevaSpAopHook.getSharedPreferences(Mira.LIZ, "plugin_oat_file_info", 0);
            }
            if (LIZ.getString(str2, null) == null) {
                z = true;
            }
            if ((c458800HsB == null || !c458800HsB.LJIILJJIL) && z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(" markAndClearBuildProduct do nothing for apk:");
                sb.append(str2);
                MiraLogger.LIZJ("mira/load", StringBuilderCache.release(sb));
            } else {
                if (Build.VERSION.SDK_INT >= 26) {
                    str4 = ".odex";
                } else {
                    str4 = ".dex";
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str3);
                sb2.append(File.separator);
                sb2.append(C458650Hrw.LIZLLL(str2));
                String strRelease = StringBuilderCache.release(sb2);
                String strReplace = strRelease.replace(str4, ".vdex");
                File file = new File(strRelease);
                File file2 = new File(strReplace);
                if (file.exists()) {
                    boolean zCom_ss_android_ugc_aweme_lancet_FileLancet_delete = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(str);
                    sb3.append(" markAndClearBuildProduct do del odex:");
                    sb3.append(strRelease);
                    sb3.append(" >>> ");
                    sb3.append(zCom_ss_android_ugc_aweme_lancet_FileLancet_delete);
                    MiraLogger.LIZJ("mira/load", StringBuilderCache.release(sb3));
                }
                if (file2.exists()) {
                    boolean zCom_ss_android_ugc_aweme_lancet_FileLancet_delete2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(str);
                    sb4.append(" markAndClearBuildProduct do del vdex:");
                    sb4.append(strReplace);
                    sb4.append(" >>> ");
                    sb4.append(zCom_ss_android_ugc_aweme_lancet_FileLancet_delete2);
                    MiraLogger.LIZJ("mira/load", StringBuilderCache.release(sb4));
                }
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(str);
                sb5.append(" markAndClearBuildProduct do del for apk:");
                sb5.append(str2);
                MiraLogger.LIZJ("mira/load", StringBuilderCache.release(sb5));
            }
            LIZ(str2, str3);
        }
    }

    public static PathClassLoader LIZIZ(String str, String str2, String str3, String str4, ClassLoader classLoader) {
        boolean z;
        boolean z2;
        boolean z3;
        int i = Build.VERSION.SDK_INT;
        if (i <= 23) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            try {
                PathClassLoader pathClassLoader = new PathClassLoader("", str4, classLoader);
                Object obj = C02TL.LIZ(BaseDexClassLoader.class, "pathList").get(pathClassLoader);
                Method methodLIZ = C02TI.LIZ(obj.getClass(), "makeDexElements", ArrayList.class, File.class, ArrayList.class);
                ArrayList arrayList = new ArrayList();
                arrayList.add(new File(str2));
                C02TL.LIZ(obj.getClass(), "dexElements").set(obj, (Object[]) methodLIZ.invoke(obj, arrayList, new File(str3), new ArrayList()));
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(" buildInnerClassLoader isAndroidLM, create PathClassLoader by makeDexElements success~");
                MiraLogger.LIZJ("mira/load", StringBuilderCache.release(sb));
                return pathClassLoader;
            } catch (Exception e) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append(" buildInnerClassLoader isAndroidLM, create PathClassLoader by makeDexElements fail! >>> ");
                sb2.append(Log.getStackTraceString(e));
                MiraLogger.LIZJ("mira/load", StringBuilderCache.release(sb2));
                return new PathClassLoader(str2, str4, classLoader);
            }
        }
        if (i >= 24 && i <= 25) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            if (i >= 31 || (i == 30 && Build.VERSION.PREVIEW_SDK_INT > 0)) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z3) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(str);
                sb3.append(" buildInnerClassLoader isNotAndroidN, create PathClassLoader by new success~");
                MiraLogger.LIZJ("mira/load", StringBuilderCache.release(sb3));
                return new PathClassLoader(str2, str4, null);
            }
        }
        try {
            LIZJ(str, str2, str3);
            PathClassLoader pathClassLoader2 = new PathClassLoader("", str4, null);
            Object obj2 = C02TL.LIZ(BaseDexClassLoader.class, "pathList").get(pathClassLoader2);
            C02TI.LIZ(obj2.getClass(), "addDexPath", String.class, File.class).invoke(obj2, str2, new File(str3));
            if (C457930Hqm.LJ() && C440040H7f.LIZJ(Mira.LIZ)) {
                LIZ(str2, null);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(str);
                sb4.append(" clearMark do for apk:");
                sb4.append(str2);
                MiraLogger.LIZJ("mira/load", StringBuilderCache.release(sb4));
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(str);
            sb5.append(" buildInnerClassLoader isAndroidN or isAndroidS, create PathClassLoader by addDexPath success~");
            MiraLogger.LIZJ("mira/load", StringBuilderCache.release(sb5));
            return pathClassLoader2;
        } catch (Exception e2) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(str);
            sb6.append(" buildInnerClassLoader isAndroidN or isAndroidS, create PathClassLoader by addDexPath fail! >>> ");
            sb6.append(Log.getStackTraceString(e2));
            MiraLogger.LIZJ("mira/load", StringBuilderCache.release(sb6));
            return new PathClassLoader(str2, str4, null);
        }
    }
}
