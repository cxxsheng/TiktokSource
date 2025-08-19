package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ForeBackStrategyInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.LoginStatusInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.PermissionInfoEntity;

/* renamed from: X.1BzM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2227091BzM {
    public static final ApiInfoEntity LIZ;
    public static final ApiInfoEntity LIZIZ;
    public static final ApiInfoEntity LIZJ;
    public static final ApiInfoEntity LIZLLL;
    public static final ApiInfoEntity LJ;
    public static final ApiInfoEntity LJFF;
    public static final ApiInfoEntity LJI;
    public static final ApiInfoEntity LJII;
    public static final ApiInfoEntity LJIIIIZZ;
    public static final ApiInfoEntity LJIIIZ;

    static {
        PermissionInfoEntity permissionInfoEntity = PermissionInfoEntity.DEFAULT;
        ForeBackStrategyInfoEntity foreBackStrategyInfoEntity = ForeBackStrategyInfoEntity.DEFAULT;
        LoginStatusInfoEntity loginStatusInfoEntity = LoginStatusInfoEntity.DEFAULT;
        LIZ = new ApiInfoEntity("subscribeAppAd", "pool", -1, permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity);
        LIZIZ = new ApiInfoEntity("dxppAd", "pool", -1, new PermissionInfoEntity(null, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, null), foreBackStrategyInfoEntity, loginStatusInfoEntity);
        LIZJ = new ApiInfoEntity("cancelDxppAd", "pool", -1, permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity);
        LIZLLL = new ApiInfoEntity("unsubscribeAppAd", "pool", -1, permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity);
        LJ = new ApiInfoEntity("openAdLandPageLinks", "pool", -1, permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity);
        LJFF = new ApiInfoEntity("sendLogV3", "pool", -1, permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity);
        LJI = new ApiInfoEntity("sendLogV1", "pool", -1, permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity);
        LJII = new ApiInfoEntity("sendAdLog", "pool", -1, permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity);
        LJIIIIZZ = new ApiInfoEntity("adTrackUrls", "pool", -1, permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity);
        LJIIIZ = new ApiInfoEntity("getAdSiteBaseInfo", "pool", -1, permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity);
    }
}
