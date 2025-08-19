package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.morpheus.mira.download.PreDownloadManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.plugin.common.util.PluginLogger;
import com.ss.android.ugc.aweme.plugin.experiment.PluginPreDownloadBeforeHostOptV2;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* renamed from: X.1Fjj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2319321Fjj {
    public static volatile boolean LIZ;
    public static final Object LIZIZ = new Object();

    public static void LIZ() {
        if (LIZ) {
            return;
        }
        synchronized (LIZIZ) {
            if (LIZ) {
                return;
            }
            LIZ = true;
            ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.1Fji
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        if (PluginPreDownloadBeforeHostOptV2.LIZ().LJI()) {
                            PluginLogger.LIZLLL("pre_download_plugin", "start tryPreDownloadPlugins");
                            PreDownloadManager.getInstance().tryPreDownloadPlugins();
                        }
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.plu.aut16.v2.con7.PreDownloadTrigger$tryPreDownload$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                    synchronized (C2319321Fjj.LIZIZ) {
                        C2319321Fjj.LIZ = false;
                    }
                }
            });
        }
    }
}
