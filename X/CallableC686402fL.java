package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.video.simpreloader.PreloaderExperiment;
import java.util.ArrayList;
import java.util.concurrent.Callable;

/* renamed from: X.02fL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class CallableC686402fL implements Callable {
    @Override // java.util.concurrent.Callable
    public final Object call() {
        System.currentTimeMillis();
        try {
            int i = 0;
            ABManager.getInstance().getBooleanValue(true, "widget_close", 31744, false);
            C686902fQ.LIZ = Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_ies_route", 31744, true));
            PreloaderExperiment.videoNetworkSpeedAlgorithmExperimentValue = ABManager.getInstance().getIntValue(true, "video_network_speed_algorithm", 31744, 0);
            C687002fR.LIZIZ = ABManager.getInstance().getIntValue(true, "share_guide", 31744, 0);
            C686702fO.LIZ = false;
            C686502fM.LIZIZ = true;
            ArrayList<InterfaceC686602fN> arrayList = C686502fM.LIZ;
            int size = arrayList.size();
            if (size > 0) {
                synchronized (arrayList) {
                    do {
                        InterfaceC686602fN interfaceC686602fN = C686502fM.LIZ.get(i);
                        if (interfaceC686602fN != null) {
                            interfaceC686602fN.onConfigUpdate();
                        }
                        i++;
                    } while (i < size);
                }
                return null;
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.abc1", "uabcava", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
