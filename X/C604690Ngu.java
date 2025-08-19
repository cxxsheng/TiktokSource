package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.sdk.helper.ECALogService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.android.ec.store.repository.vo.ShopSlcProductItemV2;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.bytedance.android.shopping.store.hybridproduct.ECShopHybridProductViewModel;
import com.bytedance.android.shopping.store.slicecard.SliceActionType;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Ngu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C604690Ngu implements InterfaceC604800Nh5 {
    public final Fragment LIZ;
    public final ECStoreViewModel LIZIZ;
    public final ECShopHybridProductViewModel LIZJ;
    public final ECStoreParam LIZLLL;

    /* JADX WARN: Removed duplicated region for block: B:110:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x018a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONObject LJ(java.util.Map<java.lang.String, java.lang.String> r11) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 583
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C604690Ngu.LJ(java.util.Map):org.json.JSONObject");
    }

    @Override // X.InterfaceC604800Nh5
    public final void LIZJ(StoreV2ProductItemVO item, View target, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(target, "target");
    }

    public C604690Ngu(Fragment fragment, ECStoreViewModel eCStoreViewModel, ECShopHybridProductViewModel eCShopHybridProductViewModel) {
        ECStoreParam eCStoreParam;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = fragment;
        this.LIZIZ = eCStoreViewModel;
        this.LIZJ = eCShopHybridProductViewModel;
        if (eCStoreViewModel != null) {
            eCStoreParam = eCStoreViewModel.f;
        } else {
            eCStoreParam = null;
        }
        this.LIZLLL = eCStoreParam;
    }

    @Override // X.InterfaceC604800Nh5
    public final void LIZIZ(SliceActionType sliceActionType, StoreV2ProductItemVO storeV2ProductItemVO, View view, Map<String, ? extends Object> map) {
        C605430Ni6.LIZ(sliceActionType, storeV2ProductItemVO, view);
    }

    @Override // X.InterfaceC604800Nh5
    public final void LIZLLL(SliceActionType sliceActionType, ShopSlcProductItemV2 shopSlcProductItemV2, View view, Map<String, ? extends Object> map) {
        C605430Ni6.LIZIZ(sliceActionType, shopSlcProductItemV2, view);
    }

    @Override // X.InterfaceC604800Nh5
    public final void LIZ(ShopSlcProductItemV2 item, View target, Map<String, ? extends Object> map, Map<String, ? extends Object> map2) throws JSONException {
        String strLJIJI;
        String strLJIJI2;
        Integer followStatus;
        Map<String, Object> mapLl1;
        String secShopId;
        Object obj;
        Object objCreateFailure;
        Map linkedHashMap;
        ECStoreParam eCStoreParam;
        Map<String, ? extends Object> mapPlus;
        Object obj2;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(target, "target");
        Long lValueOf = null;
        if (map != null) {
            strLJIJI = C0DZ4.LJIJI(map, "schema", null);
        } else {
            strLJIJI = null;
        }
        String strLJIIIZ = C337620D5h.LJIIIZ(strLJIJI);
        if (strLJIIIZ.length() == 0) {
            ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("OpenProductDetailActionHandler");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("schema 为空 ");
            if (map != null) {
                obj2 = map.get("schema");
            } else {
                obj2 = null;
            }
            sb.append(obj2);
            ILogger.DefaultImpls.e$default(eCLoggerTag, StringBuilderCache.release(sb), null, 2, null);
            return;
        }
        if (map != null) {
            strLJIJI2 = C0DZ4.LJIJI(map, "btm_id", null);
        } else {
            strLJIJI2 = null;
        }
        String strLJIIIZ2 = C337620D5h.LJIIIZ(strLJIJI2);
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(this.LIZ);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        BcmParams bcmParams = new BcmParams();
        bcmParams.put("bst_group_type", "product");
        bcmParams.merge((Map<String, ? extends Object>) item.f5324t.getValue());
        String strCreateJumpSourceBtmToken = btmSDK.createJumpSourceBtmToken(strLJIIIZ2, pageFinderVia, bcmParams);
        JSONObject jSONObjectLJ = LJ(item.e);
        String strLIZIZ = C605970Niy.LIZIZ(strLJIIIZ, strCreateJumpSourceBtmToken);
        if (strLIZIZ == null) {
            return;
        }
        C602620NdZ c602620NdZ = C602620NdZ.LIZJ;
        Context contextRequireContext = this.LIZ.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ECStoreParam eCStoreParam2 = this.LIZLLL;
        if (eCStoreParam2 != null) {
            followStatus = eCStoreParam2.getFollowStatus();
        } else {
            followStatus = null;
        }
        String strValueOf = String.valueOf(followStatus);
        ECStoreViewModel eCStoreViewModel = this.LIZIZ;
        if (eCStoreViewModel != null && (mapLl1 = eCStoreViewModel.ll1()) != null) {
            mapLl1.put("product_id", item.i);
        } else {
            mapLl1 = null;
        }
        c602620NdZ.LIZIZ(contextRequireContext, strLIZIZ, strValueOf, jSONObjectLJ, mapLl1, "", null, item.p);
        ECALogService eCALogService = ECALogService.INSTANCE;
        eCALogService.logINFO("SHOP", "[click product]productId:" + item.i);
        StringBuilder sb2 = new StringBuilder("[click product]secShopId:");
        ECStoreParam eCStoreParam3 = this.LIZLLL;
        if (eCStoreParam3 != null) {
            secShopId = eCStoreParam3.getSecShopId();
        } else {
            secShopId = null;
        }
        sb2.append(secShopId);
        eCALogService.logINFO("SHOP", sb2.toString());
        if (map2 == null) {
            obj = null;
        } else {
            try {
                obj = map2.get("event_params");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.hyb4.actionhandler.OpenProductDetailActionHandler", "onActionV2", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
        }
        if (obj instanceof Map) {
            objCreateFailure = (Map) obj;
        } else {
            objCreateFailure = null;
        }
        Result.m1866constructorimpl(objCreateFailure);
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Map<String, ? extends Object> mapEmptyMap = (Map) objCreateFailure;
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        Map<String, String> map3 = item.e;
        if (map3 == null || (linkedHashMap = MapsKt__MapsKt.toMutableMap(map3)) == null) {
            linkedHashMap = new LinkedHashMap();
        }
        Map mapLJFF = LJFF(item.g, Integer.valueOf(item.h), strLJIIIZ2, linkedHashMap);
        if (mapLJFF != null && (mapPlus = MapsKt__MapsKt.plus(mapLJFF, mapEmptyMap)) != null) {
            mapEmptyMap = mapPlus;
        }
        ECShopHybridProductViewModel eCShopHybridProductViewModel = this.LIZJ;
        if (eCShopHybridProductViewModel != null) {
            C604700Ngv.LIZIZ(target, strLJIIIZ2, item, mapEmptyMap, eCShopHybridProductViewModel);
        }
        ECShopHybridProductViewModel eCShopHybridProductViewModel2 = this.LIZJ;
        if (eCShopHybridProductViewModel2 != null && (eCStoreParam = eCShopHybridProductViewModel2.f) != null) {
            lValueOf = Long.valueOf(eCStoreParam.getLifecycleMonitorId());
        }
        C599500NWn c599500NWnLIZ = C0NVU.LIZ(lValueOf);
        if (c599500NWnLIZ != null) {
            c599500NWnLIZ.onBizEvent("click_product", mapEmptyMap, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map LJFF(int r35, java.lang.Integer r36, java.lang.String r37, java.util.Map r38) {
        /*
            Method dump skipped, instructions count: 981
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C604690Ngu.LJFF(int, java.lang.Integer, java.lang.String, java.util.Map):java.util.Map");
    }
}
