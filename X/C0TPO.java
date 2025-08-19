package X;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.ugc.aweme.creative.ReactionModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TPO, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TPO implements InterfaceC749250TKm<ReactionModel> {
    public final VideoPublishEditModel LIZ;

    public C0TPO(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
    }

    @Override // X.InterfaceC749250TKm
    public void LJ(ReactionModel reactionModel) {
        ReactionModel reactionModel2 = reactionModel;
        if (reactionModel2 != null) {
            this.LIZ.reactionParams = reactionModel2.getReactionparams();
        }
    }
}
