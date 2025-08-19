package X;

import com.ss.android.ugc.aweme.photo.publish.AwemePermissionDependScene;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.ugc.aweme.creative.PermissionModel;
import com.ss.ugc.aweme.creative.QuickStoryModel;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TDB, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TDB {
    public static boolean LIZLLL(BaseShortVideoContext baseShortVideoContext) {
        Intrinsics.checkNotNullParameter(baseShortVideoContext, "<this>");
        EditPermissionModel editPermissionModel = baseShortVideoContext.getEditPermissionModel();
        Intrinsics.checkNotNullExpressionValue(editPermissionModel, "getEditPermissionModel(...)");
        if (5 == LIZJ(editPermissionModel, AwemePermissionDependScene.PERMISSION_TYPE_JUDGE, LJIILIIL(baseShortVideoContext))) {
            return true;
        }
        return false;
    }

    public static boolean LJ(BaseShortVideoContext baseShortVideoContext) {
        Intrinsics.checkNotNullParameter(baseShortVideoContext, "<this>");
        EditPermissionModel editPermissionModel = baseShortVideoContext.getEditPermissionModel();
        Intrinsics.checkNotNullExpressionValue(editPermissionModel, "getEditPermissionModel(...)");
        if (2 == LIZJ(editPermissionModel, AwemePermissionDependScene.PERMISSION_TYPE_JUDGE, LJIILIIL(baseShortVideoContext))) {
            return true;
        }
        return false;
    }

    public static final C745370T5o LJIILIIL(BaseShortVideoContext baseShortVideoContext) {
        Intrinsics.checkNotNullParameter(baseShortVideoContext, "<this>");
        String creationId = baseShortVideoContext.getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = "";
        }
        return new C745370T5o(creationId);
    }

    public static boolean LJIIIIZZ(BaseShortVideoContext baseShortVideoContext) {
        Intrinsics.checkNotNullParameter(baseShortVideoContext, "<this>");
        EditPermissionModel editPermissionModel = baseShortVideoContext.getEditPermissionModel();
        Intrinsics.checkNotNullExpressionValue(editPermissionModel, "getEditPermissionModel(...)");
        return PrivacyPermissionService.LIZIZ.LJJJJZ(Integer.valueOf(LIZJ(editPermissionModel, AwemePermissionDependScene.PERMISSION_TYPE_JUDGE, LJIILIIL(baseShortVideoContext))));
    }

    public static final void LJIIJJI(C1FTD trackInfo, EditPermissionModel editPermissionModel) {
        Intrinsics.checkNotNullParameter(editPermissionModel, "<this>");
        Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
        C748930TJg.LJIIJ(2, trackInfo, editPermissionModel);
    }

    public static final void LJIIL(C1FTD trackInfo, EditPermissionModel editPermissionModel) {
        Intrinsics.checkNotNullParameter(editPermissionModel, "<this>");
        Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
        C748930TJg.LJIIJ(0, trackInfo, editPermissionModel);
    }

    public static final boolean LJFF(BaseShortVideoContext baseShortVideoContext, C745370T5o c745370T5o) {
        Intrinsics.checkNotNullParameter(baseShortVideoContext, "<this>");
        EditPermissionModel editPermissionModel = baseShortVideoContext.getEditPermissionModel();
        Intrinsics.checkNotNullExpressionValue(editPermissionModel, "getEditPermissionModel(...)");
        if (c745370T5o == null) {
            c745370T5o = LJIILIIL(baseShortVideoContext);
        }
        return LJI(editPermissionModel, c745370T5o);
    }

    public static final boolean LJI(PermissionModel permissionModel, C745370T5o consumerInfo) {
        Intrinsics.checkNotNullParameter(permissionModel, "<this>");
        Intrinsics.checkNotNullParameter(consumerInfo, "consumerInfo");
        return PrivacyPermissionService.LIZIZ.LJJIII(Integer.valueOf(LIZJ(permissionModel, AwemePermissionDependScene.PERMISSION_TYPE_JUDGE, consumerInfo)));
    }

    public static final boolean LJII(QuickStoryModel quickStoryModel, C745370T5o consumerInfo) {
        Intrinsics.checkNotNullParameter(quickStoryModel, "<this>");
        Intrinsics.checkNotNullParameter(consumerInfo, "consumerInfo");
        return PrivacyPermissionService.LIZIZ.LJJIII(C748930TJg.LJFF(new C745360T5n(AwemePermissionDependScene.PERMISSION_TYPE_JUDGE, consumerInfo.LIZ), quickStoryModel));
    }

    public static boolean LJIIJ(BaseShortVideoContext baseShortVideoContext, Integer[] permissions) {
        Intrinsics.checkNotNullParameter(baseShortVideoContext, "<this>");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        EditPermissionModel editPermissionModel = baseShortVideoContext.getEditPermissionModel();
        Intrinsics.checkNotNullExpressionValue(editPermissionModel, "getEditPermissionModel(...)");
        return LJIIIZ(editPermissionModel, permissions, LJIILIIL(baseShortVideoContext));
    }

    public static final int LIZJ(PermissionModel permissionModel, AwemePermissionDependScene awemePermissionDependScene, C745370T5o c745370T5o) {
        return C748950TJi.LIZIZ.LJI(new C745360T5n(awemePermissionDependScene, c745370T5o.LIZ), permissionModel);
    }

    public static final boolean LJIIIZ(EditPermissionModel editPermissionModel, Integer[] permissions, C745370T5o consumerInfo) {
        Intrinsics.checkNotNullParameter(editPermissionModel, "<this>");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(consumerInfo, "consumerInfo");
        return ArraysKt___ArraysKt.contains(permissions, Integer.valueOf(LIZJ(editPermissionModel, AwemePermissionDependScene.PERMISSION_TYPE_JUDGE, consumerInfo)));
    }

    public static final boolean LIZ(BaseShortVideoContext baseShortVideoContext, C745370T5o c745370T5o, BaseShortVideoContext context) {
        Intrinsics.checkNotNullParameter(baseShortVideoContext, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        EditPermissionModel editPermissionModel = baseShortVideoContext.getEditPermissionModel();
        Intrinsics.checkNotNullExpressionValue(editPermissionModel, "getEditPermissionModel(...)");
        if (c745370T5o == null) {
            c745370T5o = LJIILIIL(baseShortVideoContext);
        }
        EditPermissionModel editPermissionModel2 = context.getEditPermissionModel();
        Intrinsics.checkNotNullExpressionValue(editPermissionModel2, "getEditPermissionModel(...)");
        C745360T5n c745360T5n = new C745360T5n(AwemePermissionDependScene.PERMISSION_CHANGED_CHECK, c745370T5o.LIZ);
        return C748950TJi.LIZIZ.LJJIFFI(c745360T5n, LIZJ(editPermissionModel, c745360T5n.LIZIZ, c745370T5o), editPermissionModel2.getPrivateType());
    }

    public static final boolean LIZIZ(EditPermissionModel editPermissionModel, C745370T5o consumerInfo, EditPermissionModel model) {
        Intrinsics.checkNotNullParameter(editPermissionModel, "<this>");
        Intrinsics.checkNotNullParameter(consumerInfo, "consumerInfo");
        Intrinsics.checkNotNullParameter(model, "model");
        C745360T5n c745360T5n = new C745360T5n(AwemePermissionDependScene.PERMISSION_CHANGED_CHECK, consumerInfo.LIZ);
        C748950TJi c748950TJi = C748950TJi.LIZIZ;
        return c748950TJi.LJIILL(c745360T5n, c748950TJi.LJIJI(c745360T5n, editPermissionModel), model.getExcludeUserList());
    }
}
