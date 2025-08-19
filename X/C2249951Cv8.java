package X;

import android.os.SystemClock;
import com.bytedance.android.xrtc.api.proxy.IXrtcProxyService;
import com.bytedance.android.xrtc.proxy.IMXRtcProxyImpl;
import com.bytedance.android.xrtc.proxy.XrtcProxyServiceImpl;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.im.service.IIMXRtcProxy;
import com.ss.android.ugc.aweme.listen.IListenAwemeService;
import com.ss.android.ugc.aweme.listen.ListenAwemeServiceImpl;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.mute.mutebusiness.experiment.MuteHotLaunchTimeIntervalExperiment;
import com.ss.android.ugc.aweme.mute.mutebusiness.manager.MuteFunctionSwitchManager;
import com.ss.android.ugc.aweme.mute.mutebusiness.manager.MuteModeSpecialSceneManager;
import com.ss.android.ugc.aweme.mute.mutebusiness.manager.MuteRemindManager;
import com.ss.android.ugc.aweme.mute.mutebusiness.settings.MuteOpenDouyinApplyOnAccessibilitySettings;

/* renamed from: X.1Cv8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2249951Cv8 implements InterfaceC2249861Cuz {
    public static final C2249951Cv8 a = new C2249951Cv8();
    public static long b = -1;
    public static boolean c;
    public static boolean d;

    @Override // X.InterfaceC2249861Cuz
    public final void onAppEnterBackground() {
        b = SystemClock.elapsedRealtime();
    }

    public static boolean LIZ() {
        if (MuteFunctionSwitchManager.LIZ() && C2249941Cv7.c && C0HU0.LIZ && !C2249941Cv7.d && !ComplianceServiceProvider.teenModeService().isTeenModeON() && !ComplianceServiceProvider.businessService().isGuestMode()) {
            if (MuteOpenDouyinApplyOnAccessibilitySettings.LIZ() || !C0HHR.LIZIZ(AppContextManager.INSTANCE.getApplicationContext())) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC2249861Cuz
    public final void onAppEnterForeground() {
        boolean z;
        boolean zLIZ;
        boolean zInLivingRoom;
        boolean zLIZLLL;
        boolean zIsInAvCall;
        if (!C2249941Cv7.b) {
            long jElapsedRealtime = 0;
            if (b >= 0) {
                jElapsedRealtime = SystemClock.elapsedRealtime() - b;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hot launch interval is ");
            sb.append(jElapsedRealtime);
            C02JK.LIZIZ(StringBuilderCache.release(sb), new String[]{"a_log"});
            b = -1L;
            if (jElapsedRealtime / 1000 > ((Number) MuteHotLaunchTimeIntervalExperiment.LIZ.getValue()).longValue()) {
                z = true;
            } else {
                z = false;
            }
            c = z;
            if (z && LIZ()) {
                C2250091CvM c2250091CvM = MuteModeSpecialSceneManager.LIZ;
                IListenAwemeService iListenAwemeServiceLJIILIIL = ListenAwemeServiceImpl.LJIILIIL();
                if (iListenAwemeServiceLJIILIIL != null) {
                    zLIZ = iListenAwemeServiceLJIILIIL.LIZ();
                } else {
                    zLIZ = false;
                }
                ILiveOuterService iLiveOuterService = (ILiveOuterService) MuteModeSpecialSceneManager.LIZIZ.getValue();
                if (iLiveOuterService != null) {
                    zInLivingRoom = iLiveOuterService.inLivingRoom();
                } else {
                    zInLivingRoom = false;
                }
                IIMXRtcProxy iIMXRtcProxyLJJJLZIJ = IMXRtcProxyImpl.LJJJLZIJ();
                if (iIMXRtcProxyLJJJLZIJ != null) {
                    zLIZLLL = iIMXRtcProxyLJJJLZIJ.LIZLLL();
                } else {
                    zLIZLLL = false;
                }
                IXrtcProxyService iXrtcProxyServiceLJJIJ = XrtcProxyServiceImpl.LJJIJ();
                if (iXrtcProxyServiceLJJIJ != null) {
                    zIsInAvCall = iXrtcProxyServiceLJJIJ.isInAvCall();
                } else {
                    zIsInAvCall = false;
                }
                if (!zLIZ && !zInLivingRoom && !zLIZLLL && !zIsInAvCall) {
                    d = true;
                    MuteRemindManager.a.getClass();
                    MuteRemindManager.b = true;
                    C2250011CvE.LIZ(true, null, 1, Boolean.FALSE);
                }
            }
            if (LIZ()) {
                MuteRemindManager.a.getClass();
                if (MuteRemindManager.LJII()) {
                    MuteRemindManager.b = true;
                }
            }
        }
    }
}
