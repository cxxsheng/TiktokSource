package X;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditShareModel;
import com.ss.ugc.aweme.creative.ShareModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TKS, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TKS implements InterfaceC749250TKm<ShareModel> {
    public final VideoPublishEditModel LIZ;

    public C0TKS(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
    }

    @Override // X.InterfaceC749250TKm
    public void LJ(ShareModel shareModel) {
        if (shareModel != null) {
            this.LIZ.setShareModel((EditShareModel) C2325508x8.LIZ(C2325508x8.LIZJ(shareModel), EditShareModel.class));
        }
    }
}
