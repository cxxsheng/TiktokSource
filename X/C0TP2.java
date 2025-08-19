package X;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.ugc.aweme.creative.AudioModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TP2, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TP2 implements InterfaceC749240TKl<AudioModel> {
    public final VideoPublishEditModel LIZ;

    @Override // X.InterfaceC749240TKl
    public AudioModel LIZJ() {
        AudioModel audioModel = new AudioModel(null, null);
        audioModel.setAudioTrack(this.LIZ.audioTrack);
        return audioModel;
    }

    public C0TP2(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
    }
}
