package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ForeBackStrategyInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.LoginStatusInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.PermissionInfoEntity;

/* renamed from: X.1Bz1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2226881Bz1 {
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
        LIZ = new ApiInfoEntity("openBulletContainer", "pool", -1, permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity);
        LIZIZ = new ApiInfoEntity("closeBulletContainer", "pool", -1, permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity);
        LIZJ = new ApiInfoEntity("publishBulletEvent", "pool", -1, permissionInfoEntity, new ForeBackStrategyInfoEntity(false, true), loginStatusInfoEntity);
        LIZLLL = new ApiInfoEntity("getContainersInfo", "pool", -1, permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity);
        LJ = new ApiInfoEntity("enableBulletTransmitEvent", "pool", -1, permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity);
        LJFF = new ApiInfoEntity("disableBulletTransmitEvent", "pool", -1, permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity);
        LJI = new ApiInfoEntity("preloadBulletResources", "pool", -1, permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity);
    }
}
