package X;

import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.bytedance.android.shopping.store.home.entity.ECStoreTabSourceConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NWt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C599560NWt {
    public static ECStoreTabSourceConfig LIZ(ECStoreParam storeParam) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
        ECStoreTabSourceConfig eCStoreTabSourceConfig = new ECStoreTabSourceConfig();
        eCStoreTabSourceConfig.setSourceProductId(storeParam.getStoreNaviParam().getSourceProductId());
        eCStoreTabSourceConfig.setCustomIdType(storeParam.getProductBasicRequestParam().getCustomIdType());
        eCStoreTabSourceConfig.setCustomIds(storeParam.getProductBasicRequestParam().getCustomIds());
        eCStoreTabSourceConfig.setActiveTabType(storeParam.getTabId());
        eCStoreTabSourceConfig.setActiveSortType(storeParam.getSortType());
        eCStoreTabSourceConfig.setEntranceLocation(storeParam.getEntranceLocation());
        eCStoreTabSourceConfig.setStoreSourcePage(storeParam.getStoreSourcePage());
        eCStoreTabSourceConfig.setStoreGroupType(storeParam.getStoreGroupType());
        Integer pickType = storeParam.getPickType();
        if (pickType != null) {
            iIntValue = pickType.intValue();
        } else {
            iIntValue = 0;
        }
        eCStoreTabSourceConfig.setActivatePickType(iIntValue);
        return eCStoreTabSourceConfig;
    }
}
