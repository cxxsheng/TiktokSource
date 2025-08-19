package X;

import com.ss.ugc.aweme.creative.PermissionModel;
import com.ss.ugc.aweme.creative.QuickStoryModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FTC, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FTC {
    public static final C1FT9 LIZIZ(QuickStoryModel quickStoryModel) {
        Intrinsics.checkNotNullParameter(quickStoryModel, "<this>");
        return new C1FT9(null, quickStoryModel.getStoryPermission(), null, null, quickStoryModel.getDontShareUidList(), null, 45);
    }

    public static final C1FT9 LIZ(PermissionModel permissionModel) {
        Intrinsics.checkNotNullParameter(permissionModel, "<this>");
        return new C1FT9(Integer.valueOf(permissionModel.getPrivateType()), null, permissionModel.getExcludeUserList(), permissionModel.getPartSeeUserList(), null, permissionModel.getDontShareUidList(), 18);
    }
}
