package X;

import android.app.Application;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.reparo.core.PatchEventReporter;
import com.bytedance.reparo.core.common.event.Event;
import com.bytedance.reparo.secondary.Logger;
import com.bytedance.reparo.secondary.MonitorService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.IOException;
import java.util.HashSet;
import java.util.concurrent.ScheduledExecutorService;
import org.json.JSONException;

/* renamed from: X.1G7D, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G7D {
    public static void LIZ(final Application application, final C0IH3 c0ih3, final ScheduledExecutorService scheduledExecutorService) throws IOException {
        String strLIZ = C0H7X.LIZ(application);
        boolean zEquals = TextUtils.equals(application.getPackageName(), C0H7X.LIZ(application));
        Event.LJIILJJIL = strLIZ;
        Event.LJIILL = Boolean.valueOf(zEquals);
        HashSet<String> hashSet = Logger.LIZIZ;
        hashSet.add(Logger.class.getName());
        hashSet.add(C2331381G7p.class.getName());
        hashSet.add(C2331391G7q.class.getName());
        hashSet.add(C2272181Dpt.class.getName());
        if (!(C2331381G7p.LIZ instanceof C2272181Dpt)) {
            C2331381G7p.LIZ = Logger.LIZ;
        }
        C1G7G c1g7g = new C1G7G();
        C1G7J.LIZ = c1g7g;
        PatchEventReporter.LIZIZ = c1g7g;
        C21750619xd.LJ = scheduledExecutorService;
        C21750619xd.LJFF = application;
        MonitorService.LIZLLL = c0ih3;
        MonitorService.LJ = application;
        C2331291G7g.LIZJ = new C1G8C() { // from class: X.1G8B
        };
        scheduledExecutorService.execute(new Runnable() { // from class: X.0IH7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                Application application2 = application;
                MonitorService.LIZLLL = c0ih3;
                MonitorService.LJ = application2;
                MonitorService.LIZ();
            }
        });
        scheduledExecutorService.execute(new Runnable() { // from class: X.0ix9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C1266470ix8.LIZ(application);
                    if (!MonitorService.LIZJ) {
                        C1252560iah c1252560iahLIZ = C1252580iaj.LIZ();
                        c1252560iahLIZ.LIZ(Message.obtain(c1252560iahLIZ.LIZLLL, new Runnable() { // from class: X.0ixU
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                MonitorService.LIZJ();
                            }
                        }), ImSdkSlowDbOpCostLimitSettings.DEFAULT);
                    }
                } catch (NoClassDefFoundError e) {
                    CatcherTrace.reportThrowable(e, "c.b.reparo.secondary.NpthService$1", "ru", "java/lang/NoClassDefFoundError", ProfileManager.VERSION);
                    C1266490ixA.LIZ = true;
                }
            }
        });
    }
}
