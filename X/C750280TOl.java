package X;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditChallengeModel;
import com.ss.ugc.aweme.creative.ChallengeModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TOl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C750280TOl implements InterfaceC749240TKl<ChallengeModel> {
    public final VideoPublishEditModel LIZ;

    @Override // X.InterfaceC749240TKl
    public ChallengeModel LIZJ() {
        EditChallengeModel editChallengeModel = this.LIZ.getEditChallengeModel();
        editChallengeModel.setRecordChallenge(C1346870l2o.LIZ(this.LIZ.getRecordChallenge()));
        return editChallengeModel;
    }

    public C750280TOl(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
    }
}
