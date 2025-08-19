package X;

import android.content.Context;
import com.bytedance.android.ec.hybrid.list.ECHybridListAdapter;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.bytedance.android.shopping.store.home.entity.ECShopHeadInfoBlock;
import com.bytedance.android.shopping.store.home.preload.resource.PageType;
import com.bytedance.android.shopping.store.hybrid.StoreTabConfig;
import com.bytedance.android.shopping.store.hybrid.entity.ECStorePreloadInfoResponse;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0NWo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public interface InterfaceC599510NWo {
    void LIZ(Context context);

    void LIZIZ(int i, int i2);

    void LIZJ();

    void LIZLLL();

    void LJ(StoreTabConfig storeTabConfig);

    void LJFF(C598120NRf c598120NRf, long j);

    void LJI(Throwable th, CommerceBaseResponse commerceBaseResponse);

    void LJII();

    void LJIIIIZZ();

    void LJIIIZ(Context context);

    void LJIIJ();

    void LJIIJJI(ECShopHeadInfoBlock eCShopHeadInfoBlock);

    void LJIIL(StoreTabConfig storeTabConfig, JSONObject jSONObject, String str);

    void LJIILIIL(Context context, ECStoreParam eCStoreParam);

    void LJIILJJIL(StoreTabConfig storeTabConfig);

    void LJIILL();

    void LJIILLIIL(StoreTabConfig storeTabConfig);

    void LJIIZILJ();

    void LJIJ(ECStorePreloadInfoResponse eCStorePreloadInfoResponse);

    void LJIJI(ECStoreParam eCStoreParam);

    void LJIJJ();

    void LJIJJLI(ECStoreViewModel eCStoreViewModel, ECStoreParam eCStoreParam, int i);

    void LJIL(C0NY9 c0ny9);

    void LJJ(int i, ECHybridListAdapter eCHybridListAdapter);

    void LJJI();

    void LJJIFFI(StoreTabConfig storeTabConfig);

    void LJJII();

    void LJJIII(ECStorePreloadInfoResponse eCStorePreloadInfoResponse);

    void LJJIIJ(StoreTabConfig storeTabConfig);

    void LJJIIJZLJL();

    void LJJIIZ(StoreTabConfig storeTabConfig);

    void LJJIIZI(int i, int i2);

    void LJJIJ();

    void LJJIJIIJI(ECStoreParam eCStoreParam, C0NXQ c0nxq, CommerceBaseResponse commerceBaseResponse);

    void LJJIJIIJIL();

    void LJJIJIL(Context context, ECStoreParam eCStoreParam, JSONObject jSONObject, PageType pageType);

    void LJJIJL(StoreTabConfig storeTabConfig, int i, int i2, Integer num, Integer num2, String str, String str2, String str3);

    void LJJIJLIJ(ECStoreViewModel eCStoreViewModel, StoreTabConfig storeTabConfig, ECStoreParam eCStoreParam, JSONObject jSONObject, JSONObject jSONObject2, boolean z);

    void LJJIL();

    void LJJIZ(StoreTabConfig storeTabConfig, Map<String, Object> map);

    void LJJJ();

    void LJJJI(StoreTabConfig storeTabConfig);

    void LJJJIL(ECStoreParam eCStoreParam, C598100NRd c598100NRd, CommerceBaseResponse commerceBaseResponse);

    void LJJJJ();

    void LJJJJI(ECStoreParam eCStoreParam);

    void LJJJJIZL(StoreTabConfig storeTabConfig);

    void onBizEvent(String str, Map<String, ? extends Object> map, JSONObject jSONObject);

    void onPause();
}
