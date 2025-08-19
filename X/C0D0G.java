package X;

import com.bytedance.android.ec.common.api.IECCommonService;
import com.bytedance.android.ec.core.monitor.ECProcessMonitor;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.model.entranceinfo.EntranceInfoScene;
import com.bytedance.android.ec.model.order.IOrderSchema;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.anchorv4.bottom.BuyMeta;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D0G, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D0G {
    public final boolean LIZ;
    public String LIZIZ;

    public C0D0G() {
        this(false, 3);
    }

    public C0D0G(boolean z, int i) {
        this.LIZ = (i & 1) != 0 ? false : z;
        this.LIZIZ = null;
    }

    public static IOrderSchema LIZ(BuyMeta buyMeta, C0D0C buyNativeParam) {
        Intrinsics.checkNotNullParameter(buyMeta, "buyMeta");
        Intrinsics.checkNotNullParameter(buyNativeParam, "buyNativeParam");
        IECCommonService iECCommonService = (IECCommonService) ECSdk.INSTANCE.getService(IECCommonService.class);
        if (iECCommonService == null) {
            return null;
        }
        String strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(buyMeta.chooseTheRightOrderUrl(buyNativeParam.LJFF, buyNativeParam.LJI));
        if (strTakeIfNotEmpty == null) {
            ECProcessMonitor.LIZ.getClass();
            C0D0J.LJIIIZ(ECProcessMonitor.LIZLLL("ec_product_detail"), -2, null, 30);
            strTakeIfNotEmpty = "";
        }
        return iECCommonService.convertToOrderSchema(strTakeIfNotEmpty, new EntranceInfoScene("productDetail", "orderUrl"));
    }
}
