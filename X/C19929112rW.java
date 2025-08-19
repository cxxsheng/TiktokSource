package X;

import Y.AContinuationS319S0200000_40;
import bolts.Task;
import com.ss.android.portrait.api.PortraitCenterService;
import com.ss.android.portrait.api.config.PortraitCenterConfig;
import kotlin.jvm.JvmStatic;

/* renamed from: X.12rW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19929112rW {
    @JvmStatic
    public static PortraitCenterService LIZ() {
        PortraitCenterConfig portraitCenterConfigLJI;
        PortraitCenterService portraitCenterService = C19929212rX.LIZ;
        if (!PortraitCenterService.LJIIIZ && C19932912s8.LIZ() != null) {
            PortraitCenterService.LJIIIZ = true;
            portraitCenterService.getClass();
            InterfaceC19929512ra interfaceC19929512raLIZ = C19932912s8.LIZ();
            if (interfaceC19929512raLIZ != null && (portraitCenterConfigLJI = interfaceC19929512raLIZ.LJI()) != null) {
                boolean enable = portraitCenterConfigLJI.getEnable();
                portraitCenterService.LIZ = enable;
                if (enable) {
                    C19908812oF.LIZIZ = System.currentTimeMillis();
                    long initDelayMS = portraitCenterConfigLJI.getInitDelayMS();
                    if (initDelayMS <= 0) {
                        portraitCenterService.LJIILJJIL(portraitCenterConfigLJI);
                    } else {
                        Task.delay(initDelayMS).continueWith(new AContinuationS319S0200000_40(portraitCenterService, portraitCenterConfigLJI, 1), Task.BACKGROUND_EXECUTOR);
                        return portraitCenterService;
                    }
                }
            }
        }
        return portraitCenterService;
    }
}
