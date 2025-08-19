package X;

import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.ugc.aweme.creative.PermissionModel;
import com.ss.ugc.aweme.creative.QuickStoryModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0TJh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C748940TJh implements IPrivacyPermissionPublishBaseService {
    public static final C748940TJh LIZIZ = new C748940TJh();
    public final /* synthetic */ IPrivacyPermissionPublishBaseService LIZ;

    @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
    public final void LIZ(C1FTD trackInfo, EditPermissionModel model, List diffExcludeUserList) {
        Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
        Intrinsics.checkNotNullParameter(diffExcludeUserList, "diffExcludeUserList");
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ.LIZ(trackInfo, model, diffExcludeUserList);
    }

    @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
    public final void LJ(int i, C1FTD trackInfo, QuickStoryModel model) {
        Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ.LJ(i, trackInfo, model);
    }

    @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
    public final int LJI(C745360T5n consumerInfo, PermissionModel model) {
        Intrinsics.checkNotNullParameter(consumerInfo, "consumerInfo");
        Intrinsics.checkNotNullParameter(model, "model");
        return this.LIZ.LJI(consumerInfo, model);
    }

    @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
    public final List<User> LJIIIIZZ(C745360T5n consumerInfo, PermissionModel model) {
        Intrinsics.checkNotNullParameter(consumerInfo, "consumerInfo");
        Intrinsics.checkNotNullParameter(model, "model");
        return this.LIZ.LJIIIIZZ(consumerInfo, model);
    }

    @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
    public final List LJIIIZ(C745360T5n consumerInfo, EditPermissionModel model) {
        Intrinsics.checkNotNullParameter(consumerInfo, "consumerInfo");
        Intrinsics.checkNotNullParameter(model, "model");
        return this.LIZ.LJIIIZ(consumerInfo, model);
    }

    @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
    public final void LJIILJJIL(int i, C1FTD trackInfo, PermissionModel originModel, List diffExcludeUserList, List diffPartSeeUserList, List diffDontShareUidList) {
        Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
        Intrinsics.checkNotNullParameter(diffExcludeUserList, "diffExcludeUserList");
        Intrinsics.checkNotNullParameter(diffPartSeeUserList, "diffPartSeeUserList");
        Intrinsics.checkNotNullParameter(diffDontShareUidList, "diffDontShareUidList");
        Intrinsics.checkNotNullParameter(originModel, "originModel");
        this.LIZ.LJIILJJIL(i, trackInfo, originModel, diffExcludeUserList, diffPartSeeUserList, diffDontShareUidList);
    }

    @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
    public final Integer LJIIZILJ(C745360T5n consumerInfo, QuickStoryModel model) {
        Intrinsics.checkNotNullParameter(consumerInfo, "consumerInfo");
        Intrinsics.checkNotNullParameter(model, "model");
        return this.LIZ.LJIIZILJ(consumerInfo, model);
    }

    @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
    public final void LJIJ(C1FTD trackInfo, PermissionModel model, List diffExcludeUserList) {
        Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
        Intrinsics.checkNotNullParameter(diffExcludeUserList, "diffExcludeUserList");
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ.LJIJ(trackInfo, model, diffExcludeUserList);
    }

    @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
    public final List<User> LJIJI(C745360T5n consumerInfo, PermissionModel model) {
        Intrinsics.checkNotNullParameter(consumerInfo, "consumerInfo");
        Intrinsics.checkNotNullParameter(model, "model");
        return this.LIZ.LJIJI(consumerInfo, model);
    }

    @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
    public final void LJJI(int i, C1FTD trackInfo, PermissionModel model) {
        Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ.LJJI(i, trackInfo, model);
    }

    @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
    public final void LJJIII(C1FTD trackInfo, QuickStoryModel model, List diffExcludeUserList) {
        Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
        Intrinsics.checkNotNullParameter(diffExcludeUserList, "diffExcludeUserList");
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ.LJJIII(trackInfo, model, diffExcludeUserList);
    }

    @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
    public final List<String> LJJIIJ(C745360T5n consumerInfo, QuickStoryModel model) {
        Intrinsics.checkNotNullParameter(consumerInfo, "consumerInfo");
        Intrinsics.checkNotNullParameter(model, "model");
        return this.LIZ.LJJIIJ(consumerInfo, model);
    }

    @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
    public final void LJJIIJZLJL(C1FTD trackInfo, QuickStoryModel model) {
        Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ.LJJIIJZLJL(trackInfo, model);
    }

    @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
    public final void LJJIIZ(C1FTD trackInfo, EditPermissionModel model, List diffPartSeeUserList) {
        Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
        Intrinsics.checkNotNullParameter(diffPartSeeUserList, "diffPartSeeUserList");
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ.LJJIIZ(trackInfo, model, diffPartSeeUserList);
    }

    public C748940TJh() {
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        IPrivacyPermissionPublishBaseService iPrivacyPermissionPublishBaseService = (IPrivacyPermissionPublishBaseService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IPrivacyPermissionPublishBaseService.class));
        this.LIZ = iPrivacyPermissionPublishBaseService == null ? new IPrivacyPermissionPublishBaseService() { // from class: X.0TIf
            @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
            public final int LJI(C745360T5n consumerInfo, PermissionModel model) {
                Intrinsics.checkNotNullParameter(consumerInfo, "consumerInfo");
                Intrinsics.checkNotNullParameter(model, "model");
                return model.getPrivateType();
            }

            @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
            public final List<User> LJIIIIZZ(C745360T5n consumerInfo, PermissionModel model) {
                Intrinsics.checkNotNullParameter(consumerInfo, "consumerInfo");
                Intrinsics.checkNotNullParameter(model, "model");
                return model.getPartSeeUserList();
            }

            @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
            public final List LJIIIZ(C745360T5n consumerInfo, EditPermissionModel model) {
                Intrinsics.checkNotNullParameter(consumerInfo, "consumerInfo");
                Intrinsics.checkNotNullParameter(model, "model");
                return model.getDontShareUidList();
            }

            @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
            public final Integer LJIIZILJ(C745360T5n consumerInfo, QuickStoryModel model) {
                Intrinsics.checkNotNullParameter(consumerInfo, "consumerInfo");
                Intrinsics.checkNotNullParameter(model, "model");
                return model.getStoryPermission();
            }

            @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
            public final List<User> LJIJI(C745360T5n consumerInfo, PermissionModel model) {
                Intrinsics.checkNotNullParameter(consumerInfo, "consumerInfo");
                Intrinsics.checkNotNullParameter(model, "model");
                return model.getExcludeUserList();
            }

            @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
            public final List<String> LJJIIJ(C745360T5n consumerInfo, QuickStoryModel model) {
                Intrinsics.checkNotNullParameter(consumerInfo, "consumerInfo");
                Intrinsics.checkNotNullParameter(model, "model");
                return model.getDontShareUidList();
            }

            @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
            public final void LJJIIJZLJL(C1FTD trackInfo, QuickStoryModel model) {
                Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
                Intrinsics.checkNotNullParameter(model, "model");
                model.setStoryPermission(null);
            }

            @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
            public final void LJJI(int i, C1FTD trackInfo, PermissionModel model) {
                Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
                Intrinsics.checkNotNullParameter(model, "model");
                model.setPrivateType(i);
            }

            @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
            public final void LIZ(C1FTD trackInfo, EditPermissionModel model, List diffExcludeUserList) {
                Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
                Intrinsics.checkNotNullParameter(diffExcludeUserList, "diffExcludeUserList");
                Intrinsics.checkNotNullParameter(model, "model");
                model.setDontShareUidList(diffExcludeUserList);
            }

            @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
            public final void LJ(int i, C1FTD trackInfo, QuickStoryModel model) {
                Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
                Intrinsics.checkNotNullParameter(model, "model");
                model.setStoryPermission(Integer.valueOf(i));
            }

            @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
            public final void LJIJ(C1FTD trackInfo, PermissionModel model, List diffExcludeUserList) {
                Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
                Intrinsics.checkNotNullParameter(diffExcludeUserList, "diffExcludeUserList");
                Intrinsics.checkNotNullParameter(model, "model");
                model.setExcludeUserList(diffExcludeUserList);
            }

            @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
            public final void LJJIII(C1FTD trackInfo, QuickStoryModel model, List diffExcludeUserList) {
                Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
                Intrinsics.checkNotNullParameter(diffExcludeUserList, "diffExcludeUserList");
                Intrinsics.checkNotNullParameter(model, "model");
                model.setDontShareUidList(diffExcludeUserList);
            }

            @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
            public final void LJJIIZ(C1FTD trackInfo, EditPermissionModel model, List diffPartSeeUserList) {
                Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
                Intrinsics.checkNotNullParameter(diffPartSeeUserList, "diffPartSeeUserList");
                Intrinsics.checkNotNullParameter(model, "model");
                model.setPartSeeUserList(diffPartSeeUserList);
            }

            @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
            public final void LJIILJJIL(int i, C1FTD trackInfo, PermissionModel originModel, List diffExcludeUserList, List diffPartSeeUserList, List diffDontShareUidList) {
                Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
                Intrinsics.checkNotNullParameter(diffExcludeUserList, "diffExcludeUserList");
                Intrinsics.checkNotNullParameter(diffPartSeeUserList, "diffPartSeeUserList");
                Intrinsics.checkNotNullParameter(diffDontShareUidList, "diffDontShareUidList");
                Intrinsics.checkNotNullParameter(originModel, "originModel");
                originModel.setPrivateType(i);
                originModel.setExcludeUserList(diffExcludeUserList);
                originModel.setPartSeeUserList(diffPartSeeUserList);
                originModel.setDontShareUidList(diffDontShareUidList);
            }
        } : iPrivacyPermissionPublishBaseService;
    }
}
