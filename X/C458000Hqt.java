package X;

import android.app.ActivityThread;
import android.app.LoadedApk;
import android.content.Context;
import android.content.res.Resources;
import android.os.IBinder;
import android.os.UserHandle;
import com.GlobalProxyLancet;
import com.bytedance.mira.Mira;
import com.bytedance.mira.log.MiraLogger;
import java.io.File;
import java.lang.reflect.Constructor;

/* renamed from: X.0Hqt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C458000Hqt {
    public static volatile Constructor LIZ;
    public static final Class<?> LIZIZ;

    static {
        try {
            LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ContextImpl");
        } catch (Throwable th) {
            MiraLogger.LIZIZ("mira/load", "ContextImplHelper ContextImpl Class Init Fail.", th);
        }
    }

    public static Context LIZJ(Object obj) {
        try {
            return (Context) C02TI.LIZ(LIZIZ, "createAppContext", ActivityThread.class, LoadedApk.class).invoke(null, C457750HqU.LIZIZ(), obj);
        } catch (Throwable th) {
            MiraLogger.LIZIZ("mira/load", "ContextImplHelper oldCreateAppContext Fail.", th);
            return null;
        }
    }

    public static void LIZ(Context context) {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(Mira.LIZ, null);
            File[] fileArr = (File[]) C02TL.LIZIZ((Context) C02TL.LIZIZ(Mira.LIZ, "mBase"), "mExternalFilesDirs");
            if (fileArr != null && fileArr.length > 0) {
                File[] fileArr2 = new File[fileArr.length];
                File[] fileArr3 = new File[fileArr.length];
                for (int i = 0; i < fileArr.length; i++) {
                    File file = fileArr[i];
                    if (file != null) {
                        fileArr2[i] = new File(file, String.format("plugins/%s/files", context.getPackageName()));
                        fileArr3[i] = new File(file, String.format("plugins/%s/cache", context.getPackageName()));
                    }
                }
                C02TL.LJ(context, "mExternalFilesDirs", fileArr2);
                C02TL.LJ(context, "mExternalCacheDirs", fileArr3);
                MiraLogger.LIZJ("ContextImplHelper", "hackExternalDirsInContextImpl, baseContext.mExternalFilesDir and baseContext.mExternalCacheDir");
            }
        } catch (Exception e) {
            MiraLogger.LIZIZ("ContextImplHelper", "hackExternalDirsInContextImpl failed.", e);
        }
    }

    public static Context LIZIZ(Object obj) {
        try {
            if (LIZ == null) {
                Class<?> cls = LIZIZ;
                LIZ = cls.getDeclaredConstructor(cls, ActivityThread.class, LoadedApk.class, String.class, IBinder.class, UserHandle.class, Integer.TYPE, ClassLoader.class, String.class);
                LIZ.setAccessible(true);
            }
            Context context = (Context) LIZ.newInstance(null, C457750HqU.LIZIZ(), obj, null, null, null, 0, null, null);
            try {
                C02TI.LIZ(LIZIZ, "setResources", Resources.class).invoke(context, ((LoadedApk) obj).getResources());
                return context;
            } catch (Throwable th) {
                MiraLogger.LIZIZ("mira/load", "ContextImplHelper setResources Fail.", th);
                return context;
            }
        } catch (Throwable th2) {
            MiraLogger.LIZIZ("mira/load", "ContextImplHelper newCreateAppContextForHWMode Fail.", th2);
            return null;
        }
    }
}
