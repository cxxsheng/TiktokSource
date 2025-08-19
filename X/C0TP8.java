package X;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.ugc.aweme.creative.PermissionModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TP8, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TP8 implements InterfaceC749240TKl<PermissionModel> {
    public final VideoPublishEditModel LIZ;

    @Override // X.InterfaceC749240TKl
    public PermissionModel LIZJ() {
        EditPermissionModel editPermissionModel = this.LIZ.getEditPermissionModel();
        Intrinsics.checkNotNullExpressionValue(editPermissionModel, "getEditPermissionModel(...)");
        return editPermissionModel;
    }

    public C0TP8(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
    }
}
