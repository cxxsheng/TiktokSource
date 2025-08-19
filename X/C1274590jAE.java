package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.libcore.context.SAppContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;

/* renamed from: X.0jAE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1274590jAE {
    public final InterfaceC1274610jAG LIZ;

    public static void LJ() {
        SAppContext.LIZ.isDebug();
    }

    public static boolean LIZLLL() {
        boolean zExists = false;
        try {
            File fileLIZJ = LIZJ(false);
            if (fileLIZJ != null) {
                zExists = new File(fileLIZJ, "scalpel_launch_auto_open").exists();
                return zExists;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sca8.simplelaunch.SlowLauncherAutoStartManager", "localSlowLaunchProbeIsOpen", "java/lang/Exception", ProfileManager.VERSION);
        }
        return zExists;
    }

    public static void LIZ() {
        try {
            File fileLIZJ = LIZJ(false);
            if (fileLIZJ != null) {
                File file = new File(fileLIZJ, "scalpel_launch_status.txt");
                if (file.exists()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sca8.simplelaunch.SlowLauncherAutoStartManager", "clearHistoryLaunchStatus", "java/lang/Exception", ProfileManager.VERSION);
        }
        LJ();
    }

    public static void LIZIZ() {
        try {
            File fileLIZJ = LIZJ(false);
            if (fileLIZJ != null) {
                File file = new File(fileLIZJ, "scalpel_launch_auto_open");
                if (file.exists()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                }
                File file2 = new File(fileLIZJ, "Jarvis_launch_auto_open");
                if (file2.exists()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                }
                LIZ();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sca8.simplelaunch.SlowLauncherAutoStartManager", "closeAutoOpenLaunchProbeAndJarvis", "java/lang/Exception", ProfileManager.VERSION);
        }
        LJ();
    }

    public C1274590jAE(InterfaceC1274610jAG interfaceC1274610jAG) {
        this.LIZ = interfaceC1274610jAG;
    }

    public static File LIZJ(boolean z) {
        String strRelease;
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir;
        Context context = SAppContext.LIZ.context();
        if (context != null && (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, null)) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir);
            sb.append("/scalpel/probe/");
            sb.append((Object) "slow_launch");
            sb.append("/state");
            strRelease = StringBuilderCache.release(sb);
            if (strRelease == null) {
                return null;
            }
        } else {
            strRelease = "";
        }
        File file = new File(strRelease);
        if (!file.exists() && z) {
            file.mkdirs();
        }
        return file;
    }
}
