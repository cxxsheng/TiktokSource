package com.bytedance.android.live.soloktv.viewmodel;

import X.C0PD6;
import X.C307640Bux;
import X.C653890Pe4;
import X.C653900Pe5;
import com.bytedance.android.live.ktv.common.model.bean.TuningEffectItem;
import com.bytedance.android.live.soloktv.timeline.SoloKtvTimelineManager;
import com.ss.bytedance.ies.audiorecord.api.IAudioEffectService;
import kotlin.jvm.internal.ALambdaS85S0110000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class SoloKtvEditViewModel$changeTuningEffect$1 implements C0PD6 {
    public final /* synthetic */ SoloKtvEditViewModel LIZ;
    public final /* synthetic */ TuningEffectItem LIZIZ;
    public final /* synthetic */ boolean LIZJ;

    @Override // X.C0PD6
    public final void LIZ(String filePath) {
        C653890Pe4 c653890Pe4LIZIZ;
        IAudioEffectService iAudioEffectService;
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        this.LIZ.d.LIZ(this.LIZIZ, this.LIZJ);
        TuningEffectItem tuningEffectItem = this.LIZ.i;
        if (tuningEffectItem != null) {
            tuningEffectItem.setSelected(false);
        }
        this.LIZIZ.setSelected(true);
        SoloKtvEditViewModel soloKtvEditViewModel = this.LIZ;
        soloKtvEditViewModel.i = this.LIZIZ;
        if (Intrinsics.areEqual(filePath, "")) {
            filePath = null;
        }
        soloKtvEditViewModel.k = filePath;
        SoloKtvEditViewModel soloKtvEditViewModel2 = this.LIZ;
        C307640Bux.LIZIZ(soloKtvEditViewModel2.a, new ALambdaS85S0110000_15(soloKtvEditViewModel2, this.LIZJ, 4));
        SoloKtvEditViewModel soloKtvEditViewModel3 = this.LIZ;
        SoloKtvTimelineManager soloKtvTimelineManager = soloKtvEditViewModel3.b;
        if (soloKtvTimelineManager != null) {
            String str = soloKtvEditViewModel3.k;
            if (!soloKtvTimelineManager.LJIL && (iAudioEffectService = soloKtvTimelineManager.LJIJI.LIZ.LIZ) != null) {
                iAudioEffectService.setTuningEffect(str);
            }
        }
        C653900Pe5 c653900Pe5 = this.LIZ.g;
        if (c653900Pe5 != null && (c653890Pe4LIZIZ = c653900Pe5.LIZIZ()) != null) {
            c653890Pe4LIZIZ.LJIL(this.LIZ.k);
        }
    }

    public SoloKtvEditViewModel$changeTuningEffect$1(SoloKtvEditViewModel soloKtvEditViewModel, TuningEffectItem tuningEffectItem, boolean z) {
        this.LIZ = soloKtvEditViewModel;
        this.LIZIZ = tuningEffectItem;
        this.LIZJ = z;
    }
}
