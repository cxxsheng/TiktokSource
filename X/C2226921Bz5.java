package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ForeBackStrategyInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.LoginStatusInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.PermissionInfoEntity;

/* renamed from: X.1Bz5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2226921Bz5 {
    public static final ApiInfoEntity LIZ;
    public static final ApiInfoEntity LIZIZ;
    public static final ApiInfoEntity LIZJ;
    public static final ApiInfoEntity LIZLLL;
    public static final ApiInfoEntity LJ;

    static {
        PermissionInfoEntity permissionInfoEntity = PermissionInfoEntity.DEFAULT;
        ForeBackStrategyInfoEntity foreBackStrategyInfoEntity = ForeBackStrategyInfoEntity.DEFAULT;
        LoginStatusInfoEntity loginStatusInfoEntity = LoginStatusInfoEntity.DEFAULT;
        LIZ = new ApiInfoEntity("openGameBulletContainer", "pool", -1, permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity);
        LIZIZ = new ApiInfoEntity("closeGameBulletContainer", "pool", -1, permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity);
        LIZJ = new ApiInfoEntity("publishGameBulletEvent", "pool", -1, permissionInfoEntity, new ForeBackStrategyInfoEntity(false, true), loginStatusInfoEntity);
        LIZLLL = new ApiInfoEntity("getGameContainersInfo", "pool", -1, permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity);
        LJ = new ApiInfoEntity("updateGameContainerFrame", "pool", -1, permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity);
    }
}
