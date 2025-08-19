package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ForeBackStrategyInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.LoginStatusInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.PermissionInfoEntity;
import com.mp4parser.iso14496.part15.SyncSampleEntry;

/* renamed from: X.0wk6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1796550wk6 {
    public static final ApiInfoEntity LIZ;
    public static final ApiInfoEntity LIZIZ;
    public static final ApiInfoEntity LIZJ;
    public static final ApiInfoEntity LIZLLL;
    public static final ApiInfoEntity LJ;
    public static final ApiInfoEntity LJFF;
    public static final ApiInfoEntity LJI;

    static {
        PermissionInfoEntity permissionInfoEntity = PermissionInfoEntity.DEFAULT;
        ForeBackStrategyInfoEntity foreBackStrategyInfoEntity = ForeBackStrategyInfoEntity.DEFAULT;
        LoginStatusInfoEntity loginStatusInfoEntity = LoginStatusInfoEntity.DEFAULT;
        LIZ = new ApiInfoEntity("payGameDiamonds", "pool", -1, permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity);
        LIZIZ = new ApiInfoEntity("createInteractiveButton", SyncSampleEntry.TYPE, -1, permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity);
        LIZJ = new ApiInfoEntity("operateInteractiveButton", "pool", -1, permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity);
        LIZLLL = new ApiInfoEntity("createLiveInteractiveButton", "pool", -1, permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity);
        LJ = new ApiInfoEntity("operateLiveInteractiveButton", "pool", -1, permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity);
        LJFF = new ApiInfoEntity("createLoadSubPackageTask", "pool", -1, permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity);
        LJI = new ApiInfoEntity("createCanvasSync", SyncSampleEntry.TYPE, -1, permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity);
    }
}
