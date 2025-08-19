package X;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.ugc.aweme.creative.AudioAlgorithmModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TPf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C750480TPf implements InterfaceC749240TKl<AudioAlgorithmModel> {
    public final VideoPublishEditModel LIZ;

    @Override // X.InterfaceC749240TKl
    public AudioAlgorithmModel LIZJ() {
        return this.LIZ.getAudioAlgoModel();
    }

    public C750480TPf(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
    }
}
