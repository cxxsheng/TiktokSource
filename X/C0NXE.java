package X;

import android.graphics.Rect;
import android.view.View;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.bytedance.android.shopping.store.home.entity.StoreSizeConfig;
import com.bytedance.android.shopping.store.home.frame.container.ShopContainerType;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NXE, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NXE {
    public C0NXB LIZ;
    public C0NXM LIZIZ;
    public C0NYW LIZJ;
    public ECStoreParam LJ;
    public C0NXQ LJI;
    public StoreSizeConfig LJII;
    public final HashMap<ShopContainerType, C0NXF<? extends View>> LIZLLL = new HashMap<>();
    public final Map<ShopContainerType, List<C0NXD>> LJFF = new LinkedHashMap();

    public final void LIZ(C0NXQ headerInfo, StoreSizeConfig storeSizeConfig) {
        C0NXG c0nxg;
        int iLIZ;
        for (Map.Entry<ShopContainerType, C0NXF<? extends View>> entry : this.LIZLLL.entrySet()) {
            C0NXM c0nxm = this.LIZIZ;
            if (c0nxm != null) {
                ECStoreParam storeParam = this.LJ;
                if (storeParam == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("storeParams");
                    storeParam = null;
                }
                ShopContainerType containerType = entry.getKey();
                Intrinsics.checkNotNullParameter(storeParam, "storeParam");
                Intrinsics.checkNotNullParameter(headerInfo, "headerInfo");
                Intrinsics.checkNotNullParameter(containerType, "containerType");
                Intrinsics.checkNotNullParameter(storeSizeConfig, "storeSizeConfig");
                if (containerType == ShopContainerType.SHOP_TOPBAR_CONTAINER) {
                    c0nxg = new C0NXG(-1, ((Number) storeSizeConfig.LJIJI.getValue()).intValue(), new Rect());
                } else if (containerType == ShopContainerType.LIVE_PREVIEW_CONTAINER) {
                    if (storeParam.isRedMan()) {
                        iLIZ = C0NXI.LIZ(R.dimen.__res_0x7f070553, c0nxm.LIZ);
                    } else {
                        iLIZ = C0NXI.LIZ(R.dimen.__res_0x7f070552, c0nxm.LIZ);
                    }
                    ILogger.DefaultImpls.w$default(ECLogService.INSTANCE.tag("shop_frame"), "transform update livePreview config", null, 2, null);
                    c0nxg = new C0NXG(-1, iLIZ);
                } else {
                    c0nxg = C0NXG.LJFF;
                    if (c0nxg != null) {
                    }
                }
                if (entry.getValue().LIZ(c0nxg, false)) {
                    List list = (List) ((LinkedHashMap) this.LJFF).get(entry.getKey());
                    if (list != null) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            ((C0NXD) it.next()).LIZ(entry.getKey(), c0nxg);
                        }
                    }
                }
            }
        }
    }
}
