package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.utils.JsonUtil;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.shopping.store.home.api.ECStoreApi;
import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.bytedance.android.shopping.store.home.entity.ECStoreHomeConfig;
import com.bytedance.android.shopping.store.settings.ECShopABSettings;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import io.reactivex.Observable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0NWs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C599550NWs {
    public static final /* synthetic */ int LIZ = 0;

    public static Observable LIZ(ECStoreViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        JsonUtil jsonUtil = JsonUtil.INSTANCE;
        C599580NWv c599580NWv = ECStoreHomeConfig.Companion;
        ECStoreParam eCStoreParam = viewModel.f;
        c599580NWv.getClass();
        Map<String, String> mapConvert2MapOrNull = jsonUtil.convert2MapOrNull(C599580NWv.LIZ(eCStoreParam));
        if (mapConvert2MapOrNull == null) {
            mapConvert2MapOrNull = new LinkedHashMap<>();
        }
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(new Pair("sec_shop_id", viewModel.f.getSecShopId()));
        mapMutableMapOf.put("live_downgrade", String.valueOf(ECShopABSettings.LJII()));
        Map mapPlus = MapsKt__MapsKt.plus(mapConvert2MapOrNull, mapMutableMapOf);
        ECStoreApi.LIZ.getClass();
        ECStoreApi eCStoreApi = C598430NSk.LIZIZ;
        if (eCStoreApi != null) {
            return eCStoreApi.getBlockInfo("shop_share", ECHybridGsonUtilKt.toJSONString(mapPlus), (String) viewModel.f.getPassThroughParam("pass_through_api"), ECHybridGsonUtilKt.toJSONString(C0NVA.LIZ(ECShopABSettings.LIZ, viewModel.f)), null, viewModel.f.getClientParams());
        }
        return null;
    }

    public static Observable LIZIZ(View view, ECStoreViewModel viewModel) {
        JSONObject json;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(view, "view");
        ECStoreApi.LIZ.getClass();
        ECStoreApi eCStoreApi = C598430NSk.LIZIZ;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        if (eCStoreApi == null) {
            return null;
        }
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("sec_shop_id", viewModel.f.getSecShopId());
        BcmRawChain bcmChainByFinder = BtmSDK.INSTANCE.getBcmChainByFinder(PageFinder.via(view), 20, false);
        if (bcmChainByFinder != null && (json = bcmChainByFinder.toJSON()) != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(json);
        }
        pairArr[1] = TuplesKt.to("bcm_chain", C337620D5h.LJIIIZ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString));
        return eCStoreApi.getImCardInfo("commodity_msg_shop_store", ECHybridGsonUtilKt.toJSONString(MapsKt__MapsKt.mutableMapOf(pairArr)));
    }
}
