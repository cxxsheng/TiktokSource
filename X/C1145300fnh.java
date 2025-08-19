package X;

import android.net.Uri;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.miniapp_api.services.InitType;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fnh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1145300fnh {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Uri uri = Uri.parse(schema);
        if (!Intrinsics.areEqual("microapp", uri.getHost()) && !Intrinsics.areEqual("microgame", uri.getHost())) {
            return false;
        }
        return true;
    }

    public static void LIZ(final Function1 function1, int i) {
        final long j;
        if ((i & 1) != 0) {
            j = 30000;
        } else {
            j = 0;
        }
        if ((i & 2) != 0) {
            function1 = null;
        }
        MiniAppServiceProxy.inst().getService().initMiniApp(InitType.ALL, "ug_init");
        ThreadPoolHelper.getDefaultExecutor().execute(new Runnable() { // from class: X.0HtU
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws InterruptedException {
                ALog.i("MiniAppHelper", "checkMiniAppInstalled START. timeoutMills={" + j + '}');
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                boolean z = false;
                IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
                while (true) {
                    try {
                        if (iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginInstalled("com.ss.android.ugc.aweme.miniapp")) {
                            ALog.i("MiniAppHelper", "checkMiniAppInstalled INSTALLED. cost:{" + (SystemClock.elapsedRealtime() - jElapsedRealtime) + '}');
                            z = true;
                            break;
                        }
                        Thread.sleep(300L);
                        if (SystemClock.elapsedRealtime() - jElapsedRealtime >= j) {
                            ALog.w("MiniAppHelper", "checkMiniAppInstalled TIMEOUT");
                            break;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.ut.MiniAppHelper$initMiniApp$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        ALog.w("MiniAppHelper", "checkMiniAppInstalled EXCEPTION");
                    }
                }
                Function1<Boolean, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(Boolean.valueOf(z));
                }
            }
        });
    }
}
