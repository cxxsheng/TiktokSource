package X;

import com.bytedance.apm.core.ActivityLifeObserver;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.scene.Scene;
import com.ss.android.common.applog.AppLog;
import com.ss.android.ugc.aweme.service.PerfServiceImpl;

/* renamed from: X.0inC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final /* synthetic */ class C1260310inC implements InterfaceC1258260ijt {
    public final /* synthetic */ long LIZ;

    public /* synthetic */ C1260310inC(long j) {
        this.LIZ = j;
    }

    public final String LIZ(String str) {
        long j = this.LIZ;
        switch (str.hashCode()) {
            case -1400986021:
                if (!str.equals("buildTime")) {
                    return null;
                }
                return C468000IGt.LIZIZ(ApplicationHolder.getApplication()).LIZ("build_timestamp", "0");
            case -230080551:
                if (!str.equals("launch_time")) {
                    return null;
                }
                return String.valueOf(j);
            case 94879959:
                if (!str.equals("cpuHw")) {
                    return null;
                }
                return C1281850jLw.LJ();
            case 109254796:
                if (!str.equals(Scene.SCENE_SERVICE)) {
                    return null;
                }
                return ActivityLifeObserver.getInstance().getTopActivityClassName();
            case 985174375:
                if (!str.equals("cpuCore")) {
                    return null;
                }
                return String.valueOf(C1281850jLw.LIZLLL());
            case 1984987798:
                if (!str.equals("session")) {
                    return null;
                }
                return AppLog.getCurrentSessionId();
            case 2012968268:
                if (!str.equals("bootType")) {
                    return null;
                }
                return String.valueOf(PerfServiceImpl.LIZ().getBootInfo().getBootType());
            default:
                return null;
        }
    }
}
