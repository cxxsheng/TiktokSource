package X;

import com.ss.android.ugc.aweme.photo.publish.AwemePermissionModifierTag;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.creative.PermissionModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TFn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C747960TFn implements InterfaceC749250TKm<PermissionModel> {
    public final VideoPublishEditModel LIZ;

    public C747960TFn(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
    }

    @Override // X.InterfaceC749250TKm
    public void LJ(PermissionModel permissionModel) {
        if (permissionModel != null) {
            this.LIZ.setEditPermissionModel((EditPermissionModel) GsonUtil.fromJson(GsonUtil.toJson(permissionModel), EditPermissionModel.class), AwemePermissionModifierTag.OLD_DRAFT_INIT);
        }
    }
}
