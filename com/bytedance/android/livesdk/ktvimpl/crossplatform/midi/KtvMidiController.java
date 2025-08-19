package com.bytedance.android.livesdk.ktvimpl.crossplatform.midi;

import X.C0PBK;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.ktvimpl.base.component.midi.KaraokeMidiScoreInfo;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class KtvMidiController implements C0PBK {
    public KaraokeMidiScoreInfo LIZ;

    @Override // X.C0PBK
    public final void LIZJ() {
    }

    @Override // X.C0PBK
    public final float LIZ() {
        KaraokeMidiScoreInfo karaokeMidiScoreInfo = this.LIZ;
        if (karaokeMidiScoreInfo != null) {
            return karaokeMidiScoreInfo.getSongScore();
        }
        return 0.0f;
    }

    @Override // X.C0PBK
    public final void LIZIZ(KaraokeMidiScoreInfo scoreInfo) {
        Intrinsics.checkNotNullParameter(scoreInfo, "scoreInfo");
        this.LIZ = scoreInfo;
        UtilityKotlinExtentionsKt.LIZJ(this, new ALambdaS899S0100000_15(scoreInfo, 501));
    }
}
