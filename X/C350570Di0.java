package X;

import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.android.shopping.api.preconnect.IPreConnectAbility;

/* renamed from: X.0Di0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C350570Di0 {
    public static final IPreConnectAbility LIZ() {
        IEShoppingHostService iEShoppingHostService = (IEShoppingHostService) ECSdk.INSTANCE.getService(IEShoppingHostService.class);
        if (iEShoppingHostService != null) {
            return iEShoppingHostService.getPreConnectAbility();
        }
        return null;
    }
}
