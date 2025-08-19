package X;

import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.android.shopping.api.host.weaknet.IECWeakNetService;

/* renamed from: X.0CxP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C334640CxP {
    public static final IECWeakNetService LIZ() {
        IEShoppingHostService iEShoppingHostService = (IEShoppingHostService) ECSdk.INSTANCE.getService(IEShoppingHostService.class);
        if (iEShoppingHostService != null) {
            return iEShoppingHostService.getECWeakNetService();
        }
        return null;
    }
}
