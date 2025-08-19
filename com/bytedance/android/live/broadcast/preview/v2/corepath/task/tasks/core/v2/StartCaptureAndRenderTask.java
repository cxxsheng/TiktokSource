package com.bytedance.android.live.broadcast.preview.v2.corepath.task.tasks.core.v2;

import X.AbstractC1446930neC;
import X.AbstractC1446950neE;
import X.AbstractC783390UhS;
import X.C1446870ne6;
import X.C1446970neG;
import X.C1446980neH;
import X.InterfaceC1446960neF;
import com.bytedance.android.live.broadcast.preview.v2.mediacore.VideoAudioEffectCoreManager;
import kotlin.jvm.internal.ALambdaS555S0200000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class StartCaptureAndRenderTask extends AbstractC1446950neE {
    public final VideoAudioEffectCoreManager LIZJ;

    @Override // X.InterfaceC1447060neP
    public final AbstractC783390UhS getName() {
        return C1446870ne6.LIZ;
    }

    public StartCaptureAndRenderTask(VideoAudioEffectCoreManager coreManager) {
        Intrinsics.checkNotNullParameter(coreManager, "coreManager");
        this.LIZJ = coreManager;
    }

    @Override // X.AbstractC1446950neE
    public final AbstractC1446930neC LIZ(InterfaceC1446960neF taskContext) {
        Intrinsics.checkNotNullParameter(taskContext, "taskContext");
        if (this.LIZJ.LJIILIIL(new ALambdaS555S0200000_30(taskContext, this, 13))) {
            return C1446980neH.LIZ;
        }
        return C1446970neG.LIZ;
    }
}
