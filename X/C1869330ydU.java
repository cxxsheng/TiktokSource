package X;

import com.bytedance.locallife.tempo2.basic.PreloadMode;
import com.bytedance.locallife.tempo2.debug.api.ITempoTagShowService;
import com.bytedance.locallife.tempo2.engine.TempoEngine;
import com.bytedance.locallife.tempo2.log.LogMonitor;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ydU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1869330ydU {
    public static C1869320ydT LIZ(TempoEngine engine, String str, String str2, Boolean bool, Float f, boolean z, PreloadMode preloadMode, String str3, C961590b1O c961590b1O) {
        C1869250ydM c1869250ydM;
        boolean zBooleanValue;
        float fLIZ;
        ITempoTagShowService iTempoTagShowService;
        Intrinsics.checkNotNullParameter(engine, "engine");
        Intrinsics.checkNotNullParameter(preloadMode, "preloadMode");
        if (C1869770yeC.LIZIZ) {
            c1869250ydM = new C1869250ydM();
            if (z && (iTempoTagShowService = (ITempoTagShowService) ServiceManager.get().getServiceForReal(ITempoTagShowService.class)) != null) {
                iTempoTagShowService.LIZ();
            }
        } else {
            c1869250ydM = null;
        }
        C1869240ydL c1869240ydL = new C1869240ydL(c1869250ydM);
        LogMonitor logMonitor = new LogMonitor(C1869770yeC.LIZIZ, engine.LJIILIIL);
        logMonitor.addILog(c1869240ydL);
        logMonitor.addILogs(engine.LJIIJJI);
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = true;
        }
        if (f != null) {
            fLIZ = f.floatValue();
        } else {
            C1870220yev.LIZLLL().LJ();
            fLIZ = C1878520ysJ.LIZ.LIZ();
        }
        return new C1869320ydT(engine, str, str2, zBooleanValue, fLIZ, new C1868900ycn(), c1869250ydM, c1869240ydL, logMonitor, C1869320ydT.LJIJ.addAndGet(1), preloadMode, str3, c961590b1O);
    }
}
