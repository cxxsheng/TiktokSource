package X;

import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.bytedance.android.shopping.store.home.entity.ECStoreTabRenderConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NWy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C599610NWy {
    public static ECStoreTabRenderConfig LIZ(ECStoreParam storeParam) {
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
        ECStoreTabRenderConfig eCStoreTabRenderConfig = new ECStoreTabRenderConfig();
        eCStoreTabRenderConfig.setSize(10);
        eCStoreTabRenderConfig.setTmpId(storeParam.getProductBasicRequestParam().getTmpId());
        eCStoreTabRenderConfig.setToken(storeParam.getProductBasicRequestParam().getToken());
        return eCStoreTabRenderConfig;
    }
}
