package X;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditDuetModel;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.creative.DuetModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TP6, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TP6 implements InterfaceC749250TKm<DuetModel> {
    public final VideoPublishEditModel LIZ;

    public C0TP6(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
    }

    @Override // X.InterfaceC749250TKm
    public void LJ(DuetModel duetModel) {
        if (duetModel == null) {
            this.LIZ.setEditDuetModel(null);
        } else {
            this.LIZ.setEditDuetModel((EditDuetModel) GsonUtil.fromJson(GsonUtil.toJson(duetModel), EditDuetModel.class));
        }
    }
}
