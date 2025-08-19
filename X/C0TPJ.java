package X;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.ugc.aweme.creative.AudioAlgorithmModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TPJ, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TPJ implements InterfaceC749250TKm<AudioAlgorithmModel> {
    public final VideoPublishEditModel LIZ;

    public C0TPJ(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
    }

    @Override // X.InterfaceC749250TKm
    public void LJ(AudioAlgorithmModel audioAlgorithmModel) {
        AudioAlgorithmModel audioAlgorithmModel2 = audioAlgorithmModel;
        VideoPublishEditModel videoPublishEditModel = this.LIZ;
        if (audioAlgorithmModel2 == null) {
            audioAlgorithmModel2 = new AudioAlgorithmModel(null, null, 0);
        }
        videoPublishEditModel.setAudioAlgoModel(audioAlgorithmModel2);
    }
}
