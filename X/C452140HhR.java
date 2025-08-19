package X;

import android.app.Application;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.push.third.PushChannelHelper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.AppLog;
import com.ss.android.deviceregister.base.Oaid;
import java.util.HashMap;

/* renamed from: X.0HhR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C452140HhR {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static boolean LIZJ;
    public static boolean LIZLLL;

    public static void LIZ() {
        if (LIZIZ) {
            HashMap map = new HashMap();
            if (LIZJ) {
                AppLog.getSSIDs(map);
            }
            if (LIZLLL && map.isEmpty()) {
                com.bytedance.applog.AppLog.getSsidGroup(map);
            }
            if (!LIZJ && !LIZLLL) {
                throw new RuntimeException("no device_register or bdtracker find for push auto start, please set PushStarter.mEnableAutoStart=false and call BDPush.getPushService().start()");
            }
            try {
                Application application = C0HZ3.LJIJJLI.LIZJ().LIZ;
                if (PushChannelHelper.LJIIJJI(application).LJIIIIZZ(23)) {
                    String oaidId = "";
                    if (LIZJ) {
                        oaidId = Oaid.instance(application).getOaidId();
                    } else if (LIZLLL) {
                        oaidId = com.bytedance.bdinstall.oaid.Oaid.instance(application).getOaidId();
                    }
                    if (!TextUtils.isEmpty(oaidId)) {
                        map.put("oaid", oaidId);
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pus.sta17.PushStarter", "stpus", "java/lang/Throwable", ProfileManager.VERSION);
            }
            C447300HZd.LIZ.LJIIIZ(map);
        }
    }
}
