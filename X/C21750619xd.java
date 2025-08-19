package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.reparo.secondary.MonitorService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.io.IOException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19xd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21750619xd {
    public static final C21750619xd LIZLLL = new C21750619xd();
    public static ScheduledExecutorService LJ = null;
    public static Context LJFF = null;
    public final Set<String> LIZ = new HashSet();
    public boolean LIZIZ = false;
    public JSONObject LIZJ = null;

    public static C21750619xd LIZ() {
        final C21750619xd c21750619xd = LIZLLL;
        if (!c21750619xd.LIZIZ) {
            c21750619xd.LIZIZ = true;
            try {
                File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(LJFF), "reparo-root/localConfig");
                if (file.exists()) {
                    c21750619xd.LIZJ = new JSONObject(C0HT2.LJIIIIZZ(file));
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.reparo.secondary.MonitorConfig", "initLocalConfig", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (c21750619xd.LIZJ == null) {
                c21750619xd.LIZJ = new JSONObject();
            }
            LJ.schedule(new Runnable() { // from class: X.19xe
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    C21750619xd c21750619xd2 = this.a;
                    c21750619xd2.getClass();
                    if (MonitorService.LIZJ().getLogTypeSwitch("inited")) {
                        Iterator<String> itKeys = c21750619xd2.LIZJ.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            ((HashSet) c21750619xd2.LIZ).remove(next);
                            c21750619xd2.LIZIZ(next);
                        }
                        Iterator it = ((HashSet) c21750619xd2.LIZ).iterator();
                        while (it.hasNext()) {
                            c21750619xd2.LIZIZ((String) it.next());
                        }
                        JSONObject jSONObject = c21750619xd2.LIZJ;
                        if (jSONObject != null && jSONObject.length() != 0) {
                            try {
                                C0HT2.LJIIJ(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C21750619xd.LJFF), "reparo-root/localConfig"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(c21750619xd2.LIZJ));
                            } catch (IOException e) {
                                CatcherTrace.reportThrowable(e, "c.b.reparo.secondary.MonitorConfig", "updateLocalConfig", "java/io/IOException", ProfileManager.VERSION);
                            }
                        }
                    }
                }
            }, 10L, TimeUnit.SECONDS);
        }
        return LIZLLL;
    }

    public final void LIZIZ(String str) throws JSONException {
        if (MonitorService.LIZJ().getLogTypeSwitch(str)) {
            try {
                this.LIZJ.put(str, 1);
                return;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.reparo.secondary.MonitorConfig", "uk", "org/json/JSONException", ProfileManager.VERSION);
                return;
            }
        }
        if (this.LIZJ.opt(str) != null) {
            this.LIZJ.remove(str);
        }
    }
}
