package X;

import Y.ACallableS221S0000000_27;
import android.app.Application;
import android.os.Build;
import android.text.TextUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.io.FileUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;

/* renamed from: X.0jC6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1275750jC6 {
    public static String LIZ;
    public static boolean LIZIZ;
    public static volatile boolean LIZJ;
    public static long LIZLLL = -1;

    public static String LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(ApplicationHolder.getApplication()).getPath());
        sb.append(File.separator);
        sb.append("shader_cache/");
        return StringBuilderCache.release(sb);
    }

    public static String LIZJ() {
        if (TextUtils.isEmpty(LIZ)) {
            String packageName = ApplicationHolder.getApplication().getPackageName();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("/data/user_de/0/");
            sb.append(packageName);
            sb.append("/code_cache/");
            LIZ = StringBuilderCache.release(sb);
        }
        return LIZ;
    }

    public static void LJ() {
        LIZLLL = System.currentTimeMillis();
        if (!LIZIZ && Build.VERSION.SDK_INT >= 28 && C1275740jC5.LIZ().LIZJ()) {
            Task.callInBackground(new ACallableS221S0000000_27(6));
        }
    }

    public static void LJFF() {
        String str;
        System.nanoTime();
        if (C1263420isD.LIZIZ == -1) {
            C1263420isD.LIZIZ = C1263420isD.LIZJ("release_build_version_for_shader_preload");
        }
        int i = C1263420isD.LIZIZ;
        if (i != 3 && i != 2) {
            return;
        }
        LIZIZ = true;
        LIZLLL(LIZJ());
        boolean zLIZ = false;
        if (i == 2) {
            if (C1275740jC5.LIZ().LIZJ() && C1275740jC5.LIZ().LJFF()) {
                zLIZ = LIZ(LIZIZ(), LIZJ(), false);
            }
        } else {
            zLIZ = LIZ("shader_cache/", LIZJ(), true);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preload from ");
        if (i == 2) {
            str = "backup ";
        } else {
            str = "asset ";
        }
        sb.append(str);
        sb.append(zLIZ);
        StringBuilderCache.release(sb);
    }

    public static void LIZLLL(String str) {
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        FileUtils.chmod(file.getPath(), 777);
        if (C1275740jC5.LIZJ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("com.android.skia.shaders_cache");
            FileUtils.chmod(StringBuilderCache.release(sb), 777);
        }
        if (C1275740jC5.LIZIZ()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append("com.android.opengl.shaders_cache");
            FileUtils.chmod(StringBuilderCache.release(sb2), 777);
        }
    }

    public static boolean LIZ(String str, String str2, boolean z) {
        boolean zLIZIZ;
        boolean zLIZIZ2;
        if (z) {
            if (C1275740jC5.LIZJ()) {
                Application application = ApplicationHolder.getApplication();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append("com.android.skia.shaders_cache");
                String strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str2);
                sb2.append("com.android.skia.shaders_cache");
                zLIZIZ = C0HGG.LIZJ(application, strRelease, StringBuilderCache.release(sb2));
            } else {
                zLIZIZ = false;
            }
            if (!C1275740jC5.LIZIZ()) {
                return false;
            }
            Application application2 = ApplicationHolder.getApplication();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(str);
            sb3.append("com.android.opengl.shaders_cache");
            String strRelease2 = StringBuilderCache.release(sb3);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(str2);
            sb4.append("com.android.opengl.shaders_cache");
            zLIZIZ2 = C0HGG.LIZJ(application2, strRelease2, StringBuilderCache.release(sb4));
        } else {
            if (C1275740jC5.LIZJ()) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(str);
                sb5.append("com.android.skia.shaders_cache");
                String strRelease3 = StringBuilderCache.release(sb5);
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(str2);
                sb6.append("com.android.skia.shaders_cache");
                zLIZIZ = C0HGG.LIZIZ(strRelease3, StringBuilderCache.release(sb6));
            } else {
                zLIZIZ = false;
            }
            if (!C1275740jC5.LIZIZ()) {
                return false;
            }
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(str);
            sb7.append("com.android.opengl.shaders_cache");
            String strRelease4 = StringBuilderCache.release(sb7);
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append(str2);
            sb8.append("com.android.opengl.shaders_cache");
            zLIZIZ2 = C0HGG.LIZIZ(strRelease4, StringBuilderCache.release(sb8));
        }
        if (!zLIZIZ2 || !zLIZIZ) {
            return false;
        }
        return true;
    }
}
