package X;

import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.bytedance.android.shopping.store.home.entity.ECStoreActivityConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NWx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C599600NWx {
    public static ECStoreActivityConfig LIZ(ECStoreParam storeParam) {
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
        ECStoreActivityConfig eCStoreActivityConfig = new ECStoreActivityConfig();
        eCStoreActivityConfig.setTmpId(storeParam.getProductBasicRequestParam().getTmpId());
        eCStoreActivityConfig.setToken(storeParam.getProductBasicRequestParam().getToken());
        return eCStoreActivityConfig;
    }
}
