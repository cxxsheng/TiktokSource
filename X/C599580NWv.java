package X;

import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.bytedance.android.shopping.store.home.entity.ECStoreHomeConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NWv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C599580NWv {
    public static ECStoreHomeConfig LIZ(ECStoreParam storeParam) {
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
        ECStoreHomeConfig eCStoreHomeConfig = new ECStoreHomeConfig();
        eCStoreHomeConfig.setTmpId(storeParam.getProductBasicRequestParam().getTmpId());
        eCStoreHomeConfig.setToken(storeParam.getProductBasicRequestParam().getToken());
        eCStoreHomeConfig.setCustomIdType(storeParam.getProductBasicRequestParam().getCustomIdType());
        eCStoreHomeConfig.setCustomIds(storeParam.getProductBasicRequestParam().getCustomIds());
        return eCStoreHomeConfig;
    }
}
