package X;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.creative.ContextModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TP1, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TP1 implements InterfaceC749250TKm<ContextModel> {
    public final VideoPublishEditModel LIZ;

    public C0TP1(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
    }

    @Override // X.InterfaceC749250TKm
    public void LJ(ContextModel contextModel) {
        if (contextModel != null) {
            this.LIZ.setEditContextModel((EditContextModel) GsonUtil.fromJson(GsonUtil.toJson(contextModel), EditContextModel.class));
        }
    }
}
