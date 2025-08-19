package X;

import com.ss.ttvideoengine.TTVideoEngine;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18XJ, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18XJ {
    public static void LIZ(C21340418Wp videoConfig, TTVideoEngine engine) {
        Intrinsics.checkNotNullParameter(videoConfig, "videoConfig");
        Intrinsics.checkNotNullParameter(engine, "engine");
        if (videoConfig.LIZ) {
            int i = videoConfig.LIZIZ;
            C18WR.LJII().getClass();
            engine.setSRInitConfig(i, C18WR.LJIIIZ(), "strKernelBinPath", "strOclModuleName");
            engine.openTextureSR(true, true);
            engine.asyncInitSR(videoConfig.LIZLLL);
            engine.ignoreSRResolutionLimit(true);
            engine.setSrMaxTexureSize(videoConfig.LJFF, videoConfig.LJ);
        }
        if (videoConfig.LIZJ) {
            String str = C18WZ.LIZ;
        }
    }
}
