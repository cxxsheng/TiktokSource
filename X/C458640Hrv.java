package X;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.Mira;
import java.io.File;

/* renamed from: X.0Hrv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C458640Hrv {
    public static File LIZ;

    public static String LJ() {
        return LIZIZ(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(Mira.LIZ), ".patchs"));
    }

    public static String LJIIJ() {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir;
        Context context = Mira.LIZ;
        try {
            if ("mounted".equals(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState()) && (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, ".patchs")) != null) {
                return LIZIZ(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir);
            }
            return null;
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static String LJIIIIZZ(String str) {
        return LIZ(str);
    }

    public static String LIZIZ(File file) {
        if (file != null) {
            if (!file.exists()) {
                file.mkdirs();
            }
            return file.getPath();
        }
        return null;
    }

    public static String LIZJ(String str) {
        return new File(LIZ(str, "backup"), "base-1.apk").getPath();
    }

    public static String LIZ(String... strArr) {
        if (LIZ == null) {
            File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(Mira.LIZ), "plugins");
            LIZ = file;
            LIZIZ(file);
        }
        File file2 = LIZ;
        if (strArr.length > 0) {
            for (String str : strArr) {
                if (!TextUtils.isEmpty(str)) {
                    file2 = new File(file2, str);
                }
            }
        }
        return LIZIZ(file2);
    }

    public static String LJIIIZ(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("version-");
        sb.append(i);
        return LIZ(str, StringBuilderCache.release(sb));
    }

    public static String LJFF(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("version-");
        sb.append(i);
        return new File(LIZ(str, StringBuilderCache.release(sb), "main-fest"), "android.opt.local.xml").getPath();
    }

    public static String LJI(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("version-");
        sb.append(i);
        return new File(LIZ(str, StringBuilderCache.release(sb), "main-fest"), "android.opt.local.xml.tmp").getPath();
    }

    public static String LJII(String str, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("version-");
        sb.append(i);
        return LIZ(str, StringBuilderCache.release(sb), "lib");
    }

    public static String LJIIJJI(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("version-");
        sb.append(i);
        return LIZ(str, StringBuilderCache.release(sb), "secondary-dexes");
    }

    public static String LJIIL(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("version-");
        sb.append(i);
        return new File(LIZ(str, StringBuilderCache.release(sb), "apk"), "base-1.apk").getPath();
    }

    public static String LJIILIIL(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("version-");
        sb.append(i);
        return new File(LIZ(str, StringBuilderCache.release(sb), "apk", "temp"), "base-1.apk").getPath();
    }

    public static String LIZLLL(int i, String str) {
        if (C457930Hqm.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("version-");
            sb.append(i);
            return LIZ(str, StringBuilderCache.release(sb), "apk", "oat", C458650Hrw.LIZIZ());
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("version-");
        sb2.append(i);
        return LIZ(str, StringBuilderCache.release(sb2), "dalvik-cache");
    }

    public static boolean LJIILJJIL(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        if (LIZ == null) {
            File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(Mira.LIZ), "plugins");
            LIZ = file;
            LIZIZ(file);
        }
        sb.append(LIZ.getPath());
        String str2 = File.separator;
        sb.append(str2);
        sb.append(str);
        sb.append(str2);
        sb.append("version-");
        sb.append(i);
        return new File(StringBuilderCache.release(sb)).exists();
    }
}
