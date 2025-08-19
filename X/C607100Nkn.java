package X;

import com.bytedance.android.ec.window.base.dynamicview.common.WindowDynamicViewCache;
import com.bytedance.android.window.shop.repository.api.ECWindowApi;
import com.bytedance.android.window.shop.repository.api.ShopHeaderRequestParam;
import com.bytedance.android.window.shop.repository.dto.WindowHeaderResponseDTO;
import com.bytedance.android.window.shop.repository.dto.WindowHybridTabDataListResponseDTO;
import com.bytedance.android.window.shop.repository.dto.WindowTabDataListResponseDTODeprecated;
import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nkn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C607100Nkn {
    public static final /* synthetic */ int LIZ = 0;

    public static Observable LIZ(ShopHeaderRequestParam reqParam) {
        Observable<WindowHeaderResponseDTO> shopHeader;
        Intrinsics.checkNotNullParameter(reqParam, "reqParam");
        ECWindowApi.LIZ.getClass();
        ECWindowApi eCWindowApi = C607140Nkr.LIZIZ;
        if (eCWindowApi == null || (shopHeader = eCWindowApi.getShopHeader(Integer.valueOf(reqParam.isPrefetch()), reqParam.getSecAuthorId(), reqParam.getSourceType(), reqParam.getPassThroughApi(), reqParam.getUpgradeVersion(), reqParam.getSceneType(), reqParam.getEcExtra())) == null) {
            Observable observableError = Observable.error(new Throwable("ECNetworkService not init"));
            Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
            return observableError;
        }
        return shopHeader;
    }

    public static Observable LIZIZ(InterfaceC607050Nki reqParam) {
        Long sortType;
        Integer sort;
        String targetFilterType;
        String clickedProducts;
        String targetCategory;
        String string;
        String targetSubCategory;
        String childCategory;
        InterfaceC607160Nkt interfaceC607160Nkt;
        InterfaceC607160Nkt interfaceC607160Nkt2;
        InterfaceC607160Nkt interfaceC607160Nkt3;
        InterfaceC607160Nkt interfaceC607160Nkt4;
        InterfaceC607160Nkt interfaceC607160Nkt5;
        InterfaceC607160Nkt interfaceC607160Nkt6;
        InterfaceC607160Nkt interfaceC607160Nkt7;
        Intrinsics.checkNotNullParameter(reqParam, "reqParam");
        ECWindowApi.LIZ.getClass();
        ECWindowApi eCWindowApi = C607140Nkr.LIZJ;
        if (eCWindowApi != null) {
            Integer numValueOf = Integer.valueOf(reqParam.isPrefetch());
            String secAuthorId = reqParam.getSecAuthorId();
            int tabType = reqParam.getTabType();
            int pageNum = reqParam.getPageNum();
            Integer numValueOf2 = Integer.valueOf(reqParam.getPageSize());
            String passThroughApi = reqParam.getPassThroughApi();
            boolean z = reqParam instanceof InterfaceC607160Nkt;
            if (z && (interfaceC607160Nkt7 = (InterfaceC607160Nkt) reqParam) != null) {
                sortType = interfaceC607160Nkt7.getSortType();
            } else {
                sortType = null;
            }
            if (z && (interfaceC607160Nkt6 = (InterfaceC607160Nkt) reqParam) != null) {
                sort = interfaceC607160Nkt6.getSort();
            } else {
                sort = null;
            }
            if (z && (interfaceC607160Nkt5 = (InterfaceC607160Nkt) reqParam) != null) {
                targetFilterType = interfaceC607160Nkt5.getTargetFilterType();
            } else {
                targetFilterType = null;
            }
            String commonPassThroughParam = reqParam.getCommonPassThroughParam();
            Boolean boolValueOf = Boolean.valueOf(reqParam.isFirstEnter());
            if (z && (interfaceC607160Nkt4 = (InterfaceC607160Nkt) reqParam) != null) {
                clickedProducts = interfaceC607160Nkt4.getClickedProducts();
            } else {
                clickedProducts = null;
            }
            if (z && (interfaceC607160Nkt3 = (InterfaceC607160Nkt) reqParam) != null) {
                targetCategory = interfaceC607160Nkt3.getTargetCategory();
            } else {
                targetCategory = null;
            }
            Integer upgradeVersion = reqParam.getUpgradeVersion();
            String forceInsertInfo = reqParam.getForceInsertInfo();
            String ecExtra = reqParam.getEcExtra();
            synchronized (WindowDynamicViewCache.a) {
                string = WindowDynamicViewCache.f.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            }
            if (z && (interfaceC607160Nkt2 = (InterfaceC607160Nkt) reqParam) != null) {
                targetSubCategory = interfaceC607160Nkt2.getTargetSubCategory();
            } else {
                targetSubCategory = null;
            }
            if (z && (interfaceC607160Nkt = (InterfaceC607160Nkt) reqParam) != null) {
                childCategory = interfaceC607160Nkt.getChildCategory();
            } else {
                childCategory = null;
            }
            Observable<WindowHybridTabDataListResponseDTO> windowTabBffDataList = eCWindowApi.getWindowTabBffDataList(numValueOf, secAuthorId, tabType, pageNum, numValueOf2, passThroughApi, sortType, sort, targetFilterType, commonPassThroughParam, boolValueOf, clickedProducts, targetCategory, upgradeVersion, forceInsertInfo, ecExtra, string, targetSubCategory, childCategory);
            if (windowTabBffDataList != null) {
                return windowTabBffDataList;
            }
        }
        Observable observableError = Observable.error(new Throwable("ECNetworkService not init"));
        Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
        return observableError;
    }

    public static Observable LIZJ(InterfaceC607050Nki reqParam) {
        Long sortType;
        Integer sort;
        String clickedProducts;
        String targetCategory;
        String targetSubCategory;
        InterfaceC607160Nkt interfaceC607160Nkt;
        InterfaceC607160Nkt interfaceC607160Nkt2;
        InterfaceC607160Nkt interfaceC607160Nkt3;
        InterfaceC607160Nkt interfaceC607160Nkt4;
        InterfaceC607160Nkt interfaceC607160Nkt5;
        InterfaceC607160Nkt interfaceC607160Nkt6;
        Long sortType2;
        Integer sort2;
        String targetFilterType;
        String clickedProducts2;
        String targetCategory2;
        String targetSubCategory2;
        InterfaceC607160Nkt interfaceC607160Nkt7;
        InterfaceC607160Nkt interfaceC607160Nkt8;
        InterfaceC607160Nkt interfaceC607160Nkt9;
        InterfaceC607160Nkt interfaceC607160Nkt10;
        InterfaceC607160Nkt interfaceC607160Nkt11;
        InterfaceC607160Nkt interfaceC607160Nkt12;
        InterfaceC607160Nkt interfaceC607160Nkt13;
        Intrinsics.checkNotNullParameter(reqParam, "reqParam");
        String childCategory = null;
        if (C597630NPi.LJ() == 0) {
            ECWindowApi.LIZ.getClass();
            ECWindowApi eCWindowApi = C607140Nkr.LIZIZ;
            if (eCWindowApi != null) {
                Integer numValueOf = Integer.valueOf(reqParam.isPrefetch());
                String secAuthorId = reqParam.getSecAuthorId();
                int tabType = reqParam.getTabType();
                int pageNum = reqParam.getPageNum();
                Integer numValueOf2 = Integer.valueOf(reqParam.getPageSize());
                String passThroughApi = reqParam.getPassThroughApi();
                boolean z = reqParam instanceof InterfaceC607160Nkt;
                if (z && (interfaceC607160Nkt13 = (InterfaceC607160Nkt) reqParam) != null) {
                    sortType2 = interfaceC607160Nkt13.getSortType();
                } else {
                    sortType2 = null;
                }
                if (z && (interfaceC607160Nkt12 = (InterfaceC607160Nkt) reqParam) != null) {
                    sort2 = interfaceC607160Nkt12.getSort();
                } else {
                    sort2 = null;
                }
                if (z && (interfaceC607160Nkt11 = (InterfaceC607160Nkt) reqParam) != null) {
                    targetFilterType = interfaceC607160Nkt11.getTargetFilterType();
                } else {
                    targetFilterType = null;
                }
                String commonPassThroughParam = reqParam.getCommonPassThroughParam();
                Boolean boolValueOf = Boolean.valueOf(reqParam.isFirstEnter());
                if (z && (interfaceC607160Nkt10 = (InterfaceC607160Nkt) reqParam) != null) {
                    clickedProducts2 = interfaceC607160Nkt10.getClickedProducts();
                } else {
                    clickedProducts2 = null;
                }
                if (z && (interfaceC607160Nkt9 = (InterfaceC607160Nkt) reqParam) != null) {
                    targetCategory2 = interfaceC607160Nkt9.getTargetCategory();
                } else {
                    targetCategory2 = null;
                }
                Integer upgradeVersion = reqParam.getUpgradeVersion();
                String forceInsertInfo = reqParam.getForceInsertInfo();
                if (z && (interfaceC607160Nkt8 = (InterfaceC607160Nkt) reqParam) != null) {
                    targetSubCategory2 = interfaceC607160Nkt8.getTargetSubCategory();
                } else {
                    targetSubCategory2 = null;
                }
                if (z && (interfaceC607160Nkt7 = (InterfaceC607160Nkt) reqParam) != null) {
                    childCategory = interfaceC607160Nkt7.getChildCategory();
                }
                Observable<WindowTabDataListResponseDTODeprecated> shopTabDataList = eCWindowApi.getShopTabDataList(numValueOf, secAuthorId, tabType, pageNum, numValueOf2, passThroughApi, sortType2, sort2, targetFilterType, commonPassThroughParam, boolValueOf, clickedProducts2, targetCategory2, upgradeVersion, forceInsertInfo, targetSubCategory2, childCategory);
                if (shopTabDataList != null) {
                    return shopTabDataList;
                }
            }
            Observable observableError = Observable.error(new Throwable("ECNetworkService not init"));
            Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
            return observableError;
        }
        ECWindowApi.LIZ.getClass();
        ECWindowApi eCWindowApi2 = C607140Nkr.LIZIZ;
        if (eCWindowApi2 != null) {
            Integer numValueOf3 = Integer.valueOf(reqParam.isPrefetch());
            String secAuthorId2 = reqParam.getSecAuthorId();
            int tabType2 = reqParam.getTabType();
            int pageNum2 = reqParam.getPageNum();
            Integer numValueOf4 = Integer.valueOf(reqParam.getPageSize());
            String passThroughApi2 = reqParam.getPassThroughApi();
            boolean z2 = reqParam instanceof InterfaceC607160Nkt;
            if (z2 && (interfaceC607160Nkt6 = (InterfaceC607160Nkt) reqParam) != null) {
                sortType = interfaceC607160Nkt6.getSortType();
            } else {
                sortType = null;
            }
            if (z2 && (interfaceC607160Nkt5 = (InterfaceC607160Nkt) reqParam) != null) {
                sort = interfaceC607160Nkt5.getSort();
            } else {
                sort = null;
            }
            String commonPassThroughParam2 = reqParam.getCommonPassThroughParam();
            Boolean boolValueOf2 = Boolean.valueOf(reqParam.isFirstEnter());
            if (z2 && (interfaceC607160Nkt4 = (InterfaceC607160Nkt) reqParam) != null) {
                clickedProducts = interfaceC607160Nkt4.getClickedProducts();
            } else {
                clickedProducts = null;
            }
            if (z2 && (interfaceC607160Nkt3 = (InterfaceC607160Nkt) reqParam) != null) {
                targetCategory = interfaceC607160Nkt3.getTargetCategory();
            } else {
                targetCategory = null;
            }
            Integer upgradeVersion2 = reqParam.getUpgradeVersion();
            String forceInsertInfo2 = reqParam.getForceInsertInfo();
            if (z2 && (interfaceC607160Nkt2 = (InterfaceC607160Nkt) reqParam) != null) {
                targetSubCategory = interfaceC607160Nkt2.getTargetSubCategory();
            } else {
                targetSubCategory = null;
            }
            if (z2 && (interfaceC607160Nkt = (InterfaceC607160Nkt) reqParam) != null) {
                childCategory = interfaceC607160Nkt.getChildCategory();
            }
            Observable<WindowTabDataListResponseDTODeprecated> shopTabDataListVerify = eCWindowApi2.getShopTabDataListVerify(numValueOf3, secAuthorId2, tabType2, pageNum2, numValueOf4, passThroughApi2, sortType, sort, commonPassThroughParam2, boolValueOf2, clickedProducts, targetCategory, upgradeVersion2, forceInsertInfo2, targetSubCategory, childCategory);
            if (shopTabDataListVerify != null) {
                return shopTabDataListVerify;
            }
        }
        Observable observableError2 = Observable.error(new Throwable("ECNetworkService not init"));
        Intrinsics.checkNotNullExpressionValue(observableError2, "error(...)");
        return observableError2;
    }
}
