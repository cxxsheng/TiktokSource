package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.commerce.sdk.mall.ab.ECMallDisableBackRefreshModel;

@ABKey("ec_mall_disable_back_refresh_config")
/* renamed from: X.0Nu8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C612890Nu8 {

    @Group(isDefault = true, value = "默认配置")
    public static final ECMallDisableBackRefreshModel LIZ = new ECMallDisableBackRefreshModel(false, true, 7, 10, 75, 30);
    public static ECMallDisableBackRefreshModel LIZIZ;

    public static ECMallDisableBackRefreshModel LIZ() {
        if (LIZIZ == null) {
            LIZIZ = (ECMallDisableBackRefreshModel) ABManager.getInstance().getValueSafely(true, "ec_mall_disable_back_refresh_config", 31744, ECMallDisableBackRefreshModel.class, LIZ);
        }
        ECMallDisableBackRefreshModel eCMallDisableBackRefreshModel = LIZIZ;
        if (eCMallDisableBackRefreshModel == null) {
            return LIZ;
        }
        return eCMallDisableBackRefreshModel;
    }
}
