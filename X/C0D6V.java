package X;

import android.app.Activity;
import android.os.Bundle;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.bullet.rifle.ECRifleOpenUtil;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.vmsdk.VmSdkSetting;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D6V, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D6V {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Activity activity, String orderUrl, String packLogId) {
        Intrinsics.checkNotNullParameter(orderUrl, "orderUrl");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(packLogId, "packLogId");
        if (ECRifleOpenUtil.checkIsRifleUrl(orderUrl)) {
            ECRifleOpenUtil.openWithActivity(activity, orderUrl, null);
            return;
        }
        if (ECLiveHybridUtil.INSTANCE.isLiveHybridSchema(orderUrl)) {
            if (ECSettingKeys.getECOM_ENABLE_VMSDK_PARAMS_VERIFY()) {
                Bundle bundle = new Bundle();
                bundle.putString("vmsdk_scene", "order");
                bundle.putString("vmsdk_scriptPath", VmSdkSetting.getECOM_VMSDK_RESOURCES_CONFIG().getEcomVmsdkVerifyGoodsDetailCheck());
                ECLiveHybridUtil.LIZLLL(activity, orderUrl, bundle, false, false);
                return;
            }
            ECLiveHybridUtil.LIZLLL(activity, orderUrl, null, false, false);
            return;
        }
        ECRouterService.INSTANCE.openAllSchema(orderUrl, activity);
    }
}
