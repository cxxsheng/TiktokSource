package X;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.ugc.aweme.creative.ReactionModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TPB, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TPB implements InterfaceC749240TKl<ReactionModel> {
    public final VideoPublishEditModel LIZ;

    @Override // X.InterfaceC749240TKl
    public ReactionModel LIZJ() {
        ReactionModel reactionModel = new ReactionModel(null);
        reactionModel.setReactionparams(this.LIZ.reactionParams);
        return reactionModel;
    }

    public C0TPB(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
    }
}
