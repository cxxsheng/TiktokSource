package X;

import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.bytedance.android.shopping.store.hybridproduct.ECShopHybridProductViewModel;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0Nh4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C604790Nh4 {
    public static final C605610NiO LIZ(ECShopHybridProductViewModel viewModel, StoreV2ProductItemVO itemVO, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(itemVO, "itemVO");
        if (!z) {
            ECLogService.INSTANCE.tag("prefetchShopHybridInsertion").i("prefetchShopHybridInsertion disable");
            return null;
        }
        C605610NiO c605610NiO = new C605610NiO(viewModel);
        String currentProductId = itemVO.a;
        Intrinsics.checkNotNullParameter(currentProductId, "currentProductId");
        c605610NiO.LIZ.dl1(currentProductId);
        return c605610NiO;
    }
}
