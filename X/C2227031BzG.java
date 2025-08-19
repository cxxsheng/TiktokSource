package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ForeBackStrategyInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.LoginStatusInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.PermissionInfoEntity;
import com.mp4parser.iso14496.part15.SyncSampleEntry;

/* renamed from: X.1BzG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2227031BzG {
    public static final ApiInfoEntity LIZ;
    public static final ApiInfoEntity LIZIZ;
    public static final ApiInfoEntity LIZJ;

    static {
        PermissionInfoEntity permissionInfoEntity = PermissionInfoEntity.DEFAULT;
        ForeBackStrategyInfoEntity foreBackStrategyInfoEntity = ForeBackStrategyInfoEntity.DEFAULT;
        LoginStatusInfoEntity loginStatusInfoEntity = LoginStatusInfoEntity.DEFAULT;
        LIZ = new ApiInfoEntity("onUserCaptureScreen", SyncSampleEntry.TYPE, -1, permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity);
        LIZIZ = new ApiInfoEntity("offUserCaptureScreen", SyncSampleEntry.TYPE, -1, permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity);
        LIZJ = new ApiInfoEntity("loadOfflineScript", "pool", -1, permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity);
    }
}
