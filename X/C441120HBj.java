package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.ActivityLifecycleObserver;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.pushmanager.setting.PushMultiProcessSharedProvider;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0HBj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C441120HBj {
    public static C441120HBj LIZIZ;
    public static final Map<String, Boolean> LIZJ = new HashMap();
    public final C441110HBi LIZ = PushMultiProcessSharedProvider.getMultiprocessShared(C0HAY.LIZ);

    public final String LIZ() {
        HashMap map = new HashMap();
        LIZJ(map);
        return (String) map.get("device_id");
    }

    public static synchronized C441120HBj LIZIZ() {
        if (LIZIZ == null) {
            synchronized (C441120HBj.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C441120HBj();
                }
            }
        }
        return LIZIZ;
    }

    public final boolean LIZLLL() {
        C441110HBi c441110HBi = this.LIZ;
        c441110HBi.getClass();
        if (!PushMultiProcessSharedProvider.sCurIsProviderProcess && PushMultiProcessSharedProvider.allowStartOthersProcess(c441110HBi.LIZ)) {
            return c441110HBi.LIZIZ("current_app_foreground", false);
        }
        return !ActivityLifecycleObserver.getIns().isBackGround();
    }

    public final void LIZJ(Map<String, String> map) {
        if (C0HZA.LIZ) {
            C0HZA.LIZIZ("PushService", "getSSIDs start");
        }
        try {
            String strLJ = this.LIZ.LJ("ssids", "");
            C0HZA.LIZIZ("PushService", O.C("getSSIDs result is ", strLJ));
            if (StringUtils.isEmpty(strLJ)) {
                try {
                    C0HZA.LIZIZ("PushService", "backup getSSIDs by TeaAgent");
                    TeaAgent.getSSIDs(map);
                    return;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.pus9.set.PushCommonSetting", "getSSIDs", "java/lang/Throwable", ProfileManager.VERSION);
                    return;
                }
            }
            StringUtils.stringToMap(strLJ, map);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.pus9.set.PushCommonSetting", "getSSIDs", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
