package X;

import android.app.ApplicationExitInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.util.FileUtils;
import com.bytedance.news.common.service.manager.ServiceManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.IApmAgent;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* renamed from: X.0imz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1260180imz {
    public static boolean LIZ;
    public static final List<ApplicationExitInfo> LIZIZ = new ArrayList();

    public static void LIZ() {
        String[] list;
        File file = new File(C1260170imy.LJFF, "exit_info");
        if (!file.exists() || (list = file.list()) == null) {
            return;
        }
        if (list.length > 50) {
            Arrays.sort(list);
            for (int i = 50; i < list.length; i++) {
                FileUtils.deleteFile(new File(file, list[i]));
            }
        }
    }

    public static long LIZIZ() {
        File file = new File(C1260170imy.LJFF, "lastReasonTime");
        long jLongValue = -1;
        if (file.exists()) {
            try {
                try {
                    jLongValue = Long.decode(FileUtils.LIZIZ(file)).longValue();
                    return jLongValue;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.cr.terminate.TerminateMonitor", "decodeWithCatch", "java/lang/Throwable", ProfileManager.VERSION);
                    return jLongValue;
                }
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.cr.terminate.ExitReasonMonitor", "getLastExitReasonTime", "java/io/IOException", ProfileManager.VERSION);
            }
        }
        return jLongValue;
    }

    public static List<ApplicationExitInfo> LIZJ() {
        List<ApplicationExitInfo> listLIZIZ;
        if (LIZ) {
            return LIZIZ;
        }
        LIZ = true;
        if (!C1255310if8.LIZ()) {
            return null;
        }
        try {
            listLIZIZ = C1255310if8.LIZIZ();
        } finally {
            try {
                LIZ();
                return LIZIZ;
            } finally {
            }
        }
        if (listLIZIZ == null) {
            return null;
        }
        long jLIZIZ = LIZIZ();
        for (ApplicationExitInfo applicationExitInfo : listLIZIZ) {
            if (applicationExitInfo.getTimestamp() < jLIZIZ) {
                break;
            }
            ((ArrayList) LIZIZ).add(applicationExitInfo);
            try {
                Iterator<InterfaceC1260190in0> it = C1260170imy.LJI.iterator();
                while (it.hasNext()) {
                    try {
                        it.next().LIZ();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.cr.terminate.TerminateMonitor", "callExitReasonCallbacks", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.cr.terminate.TerminateMonitor", "callExitReasonCallbacks", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        if (((ArrayList) LIZIZ).size() == 0) {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            try {
                IApmAgent iApmAgent = (IApmAgent) ServiceManager.getService(IApmAgent.class);
                if (iApmAgent != null) {
                    jSONObject.put(MiPushCommandMessage.KEY_REASON, ProfileManager.VERSION);
                    jSONObject2.put("time", jLIZIZ);
                    iApmAgent.monitorEvent("app_exit", jSONObject, null, null);
                }
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.b.cr.terminate.ExitReasonMonitor", "parseExitReason", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            Iterator<InterfaceC1260200in1> it2 = C1260170imy.LJII.iterator();
            while (it2.hasNext()) {
                try {
                    it2.next().LIZ();
                } catch (Throwable th4) {
                    CatcherTrace.reportThrowable(th4, "c.b.cr.terminate.TerminateMonitor", "callExitReasonCallback", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        } catch (Throwable th5) {
            CatcherTrace.reportThrowable(th5, "c.b.cr.terminate.TerminateMonitor", "callExitReasonCallback", "java/lang/Throwable", ProfileManager.VERSION);
        }
        try {
            FileUtils.LJI(new File(C1260170imy.LJFF, "lastReasonTime"), String.valueOf(System.currentTimeMillis()), false);
        } catch (Throwable th6) {
            CatcherTrace.reportThrowable(th6, "c.b.cr.terminate.ExitReasonMonitor", "setExitReasonTime", "java/lang/Throwable", ProfileManager.VERSION);
        }
        LIZ();
        return LIZIZ;
    }
}
