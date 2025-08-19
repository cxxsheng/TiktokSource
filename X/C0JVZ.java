package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ForeBackStrategyInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.LoginStatusInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.PermissionInfoEntity;
import com.mp4parser.iso14496.part15.SyncSampleEntry;

/* renamed from: X.0JVZ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JVZ {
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
    public static final ApiInfoEntity LJIIJ;
    public static final ApiInfoEntity LJIIJJI;
    public static final ApiInfoEntity LJIIL;

    static {
        PermissionInfoEntity permissionInfoEntity = PermissionInfoEntity.DEFAULT;
        ForeBackStrategyInfoEntity foreBackStrategyInfoEntity = ForeBackStrategyInfoEntity.DEFAULT;
        LoginStatusInfoEntity loginStatusInfoEntity = LoginStatusInfoEntity.DEFAULT;
        LIZ = new ApiInfoEntity("navigateToMiniProgram", "pool", -1, permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity);
        LIZIZ = new ApiInfoEntity("showToast", "pool", -1, permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity);
        LIZJ = new ApiInfoEntity("hideToast", "pool", -1, permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity);
        LIZLLL = new ApiInfoEntity("enableAlertBeforeUnload", "pool", -1, permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity);
        LJ = new ApiInfoEntity("disableAlertBeforeUnload", "pool", -1, permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity);
        LJFF = new ApiInfoEntity("enableCustomDialogBeforeUnload", "pool", -1, permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity);
        LJI = new ApiInfoEntity("updateCustomDialogDataBeforeUnload", "pool", -1, permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity);
        LJII = new ApiInfoEntity("openLocation", "pool", -1, new PermissionInfoEntity(new int[]{12}, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new int[]{5}), foreBackStrategyInfoEntity, loginStatusInfoEntity);
        LJIIIIZZ = new ApiInfoEntity("chooseAddress", "pool", -1, new PermissionInfoEntity(new int[]{15}, null, new int[]{4}), foreBackStrategyInfoEntity, loginStatusInfoEntity);
        LJIIIZ = new ApiInfoEntity("getHostInfoSync", SyncSampleEntry.TYPE, -1, permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity);
        LJIIJ = new ApiInfoEntity("getLaunchOptionsSync", SyncSampleEntry.TYPE, -1, permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity);
        LJIIJJI = new ApiInfoEntity("openSchema", "pool", -1, permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity);
        LJIIL = new ApiInfoEntity("openInnerSchema", "pool", -1, permissionInfoEntity, foreBackStrategyInfoEntity, loginStatusInfoEntity);
    }
}
