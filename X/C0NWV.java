package X;

import android.content.Context;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.bytedance.android.shopping.store.home.preload.resource.PageType;
import com.bytedance.android.shopping.store.hybrid.StoreTabConfig;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0NWV, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NWV {
    public static void LIZIZ(StoreTabConfig tabConfig, Map metaInfo) {
        Intrinsics.checkNotNullParameter(tabConfig, "tabConfig");
        Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
    }

    public static void LIZLLL(ECStoreParam storeParam, C0NXQ infoData, CommerceBaseResponse response) {
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
        Intrinsics.checkNotNullParameter(infoData, "infoData");
        Intrinsics.checkNotNullParameter(response, "response");
    }

    public static void LJFF(ECStoreViewModel viewModel, ECStoreParam storeParam) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
    }

    public static void LJI(ECStoreParam storeParam, PageType pageType) {
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
    }

    public static void LJII(ECStoreViewModel viewModel, ECStoreParam storeParam) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
    }

    public static void LJIIIZ(Context context, ECStoreParam storeParam) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
    }

    public static void LJIIJ(ECStoreParam storeParam, C598100NRd tabData, CommerceBaseResponse response) {
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
        Intrinsics.checkNotNullParameter(tabData, "tabData");
        Intrinsics.checkNotNullParameter(response, "response");
    }

    public static void onBizEvent(InterfaceC599510NWo interfaceC599510NWo, String eventName, Map<String, ? extends Object> map, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }
}
