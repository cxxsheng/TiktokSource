package X;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.creative.AdvanceEditorModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TP3, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TP3 implements InterfaceC749250TKm<AdvanceEditorModel> {
    public final VideoPublishEditModel LIZ;

    public C0TP3(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
    }

    @Override // X.InterfaceC749250TKm
    public void LJ(AdvanceEditorModel advanceEditorModel) {
        if (advanceEditorModel == null) {
            this.LIZ.setAdvanceEditorModel(null);
        } else {
            this.LIZ.setAdvanceEditorModel((AdvanceEditorModel) GsonUtil.fromJson(GsonUtil.toJson(advanceEditorModel), AdvanceEditorModel.class));
        }
    }
}
