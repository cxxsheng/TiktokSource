package X;

import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.ugc.aweme.creative.PermissionModel;
import com.ss.ugc.aweme.creative.QuickStoryModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TJg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C748930TJg {
    public static final List LIZ(C745360T5n consumerInfo, EditPermissionModel editPermissionModel) {
        Intrinsics.checkNotNullParameter(editPermissionModel, "<this>");
        Intrinsics.checkNotNullParameter(consumerInfo, "consumerInfo");
        return C748940TJh.LIZIZ.LJIIIZ(consumerInfo, editPermissionModel);
    }

    public static final List LIZIZ(C745360T5n consumerInfo, PermissionModel permissionModel) {
        Intrinsics.checkNotNullParameter(permissionModel, "<this>");
        Intrinsics.checkNotNullParameter(consumerInfo, "consumerInfo");
        return C748940TJh.LIZIZ.LJIJI(consumerInfo, permissionModel);
    }

    public static final List LIZJ(C745360T5n consumerInfo, QuickStoryModel quickStoryModel) {
        Intrinsics.checkNotNullParameter(quickStoryModel, "<this>");
        Intrinsics.checkNotNullParameter(consumerInfo, "consumerInfo");
        return C748940TJh.LIZIZ.LJJIIJ(consumerInfo, quickStoryModel);
    }

    public static final List LIZLLL(C745360T5n consumerInfo, PermissionModel permissionModel) {
        Intrinsics.checkNotNullParameter(permissionModel, "<this>");
        Intrinsics.checkNotNullParameter(consumerInfo, "consumerInfo");
        return C748940TJh.LIZIZ.LJIIIIZZ(consumerInfo, permissionModel);
    }

    public static final int LJ(C745360T5n consumerInfo, PermissionModel permissionModel) {
        Intrinsics.checkNotNullParameter(permissionModel, "<this>");
        Intrinsics.checkNotNullParameter(consumerInfo, "consumerInfo");
        return C748940TJh.LIZIZ.LJI(consumerInfo, permissionModel);
    }

    public static final Integer LJFF(C745360T5n consumerInfo, QuickStoryModel quickStoryModel) {
        Intrinsics.checkNotNullParameter(quickStoryModel, "<this>");
        Intrinsics.checkNotNullParameter(consumerInfo, "consumerInfo");
        Integer numLJIIZILJ = C748940TJh.LIZIZ.LJIIZILJ(consumerInfo, quickStoryModel);
        if (numLJIIZILJ == null) {
            return quickStoryModel.getStoryPermission();
        }
        return numLJIIZILJ;
    }

    public static final void LJIIJ(int i, C1FTD trackInfo, PermissionModel permissionModel) {
        Intrinsics.checkNotNullParameter(permissionModel, "<this>");
        Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
        C748940TJh.LIZIZ.LJJI(i, trackInfo, permissionModel);
    }

    public static final void LJIIJJI(int i, C1FTD trackInfo, QuickStoryModel quickStoryModel) {
        Intrinsics.checkNotNullParameter(quickStoryModel, "<this>");
        Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
        C748940TJh.LIZIZ.LJ(i, trackInfo, quickStoryModel);
    }

    public static final void LJI(C1FTD trackInfo, EditPermissionModel editPermissionModel, List excludeUserList) {
        Intrinsics.checkNotNullParameter(editPermissionModel, "<this>");
        Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
        Intrinsics.checkNotNullParameter(excludeUserList, "excludeUserList");
        C748940TJh.LIZIZ.LIZ(trackInfo, editPermissionModel, excludeUserList);
    }

    public static final void LJII(C1FTD trackInfo, PermissionModel permissionModel, List excludeUserList) {
        Intrinsics.checkNotNullParameter(permissionModel, "<this>");
        Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
        Intrinsics.checkNotNullParameter(excludeUserList, "excludeUserList");
        C748940TJh.LIZIZ.LJIJ(trackInfo, permissionModel, excludeUserList);
    }

    public static final void LJIIIIZZ(C1FTD trackInfo, QuickStoryModel quickStoryModel, List excludeUserList) {
        Intrinsics.checkNotNullParameter(quickStoryModel, "<this>");
        Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
        Intrinsics.checkNotNullParameter(excludeUserList, "excludeUserList");
        C748940TJh.LIZIZ.LJJIII(trackInfo, quickStoryModel, excludeUserList);
    }

    public static final void LJIIIZ(C1FTD trackInfo, EditPermissionModel editPermissionModel, List partSeeUserList) {
        Intrinsics.checkNotNullParameter(editPermissionModel, "<this>");
        Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
        Intrinsics.checkNotNullParameter(partSeeUserList, "partSeeUserList");
        C748940TJh.LIZIZ.LJJIIZ(trackInfo, editPermissionModel, partSeeUserList);
    }
}
