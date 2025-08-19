package X;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.ugc.aweme.creative.AudioModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TPL, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TPL implements InterfaceC749250TKm<AudioModel> {
    public final VideoPublishEditModel LIZ;

    public C0TPL(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
    }

    @Override // X.InterfaceC749250TKm
    public void LJ(AudioModel audioModel) {
        AudioModel audioModel2 = audioModel;
        if (audioModel2 != null) {
            this.LIZ.audioTrack = audioModel2.getAudioTrack();
        }
    }
}
