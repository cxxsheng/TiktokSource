package X;

import com.ss.android.ugc.aweme.draft.model.AwemeDraftExtension;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.ugc.aweme.creative.CutSameModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TOs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C750350TOs implements InterfaceC749250TKm<CutSameModel> {
    public final VideoPublishEditModel LIZ;

    public C750350TOs(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
    }

    @Override // X.InterfaceC749250TKm
    public void LJ(CutSameModel cutSameModel) {
        CutSameModel cutSameModel2 = cutSameModel;
        if (cutSameModel2 != null) {
            this.LIZ.setCutSameResolutionFlag(cutSameModel2.getCutsameResolutionFlag());
            this.LIZ.setCutSameEditData(AwemeDraftExtension.LJJIII(cutSameModel2));
        }
    }
}
