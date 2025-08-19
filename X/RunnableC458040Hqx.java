package X;

import android.content.pm.PackageInfo;
import com.bytedance.mira.log.MiraLogger;
import com.bytedance.mira.plugin.Plugin;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;

/* renamed from: X.0Hqx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC458040Hqx implements Runnable {
    public CallbackRunnable _d_p;
    public final File a;

    @Override // java.lang.Runnable
    public final void run() {
        LIZ(this.a, true);
    }

    public RunnableC458040Hqx(File file) {
        this.a = file;
    }

    public static boolean LIZ(File file, boolean z) {
        PackageInfo packageInfoLIZIZ = C459310Ht0.LIZIZ(0, file);
        if (packageInfoLIZIZ != null) {
            Plugin pluginLIZJ = C458010Hqu.LIZIZ().LIZJ(packageInfoLIZIZ.packageName);
            if (pluginLIZJ != null) {
                return pluginLIZJ.LJIIL(file, packageInfoLIZIZ, z);
            }
            MiraLogger.LJ("mira/install", "PluginInstallRunnable cannot query valid plugin !!!");
            return false;
        }
        MiraLogger.LJ("mira/install", "PluginInstallRunnable read local file package info failed !!!");
        return false;
    }
}
