package X;

import com.bytedance.android.ec.core.address.AddressSDK;
import com.bytedance.android.ec.core.utils.ECLocationHelper;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;

/* renamed from: X.0D2S, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D2S {
    public static boolean LIZ() {
        if (C337140D3l.LIZLLL()) {
            Boolean bool = AddressSDK.LJII;
            if (bool != null) {
                return bool.booleanValue();
            }
            return ECLocationHelper.INSTANCE.isLocationEnabled(ECAppInfoService.INSTANCE.getApplicationContext());
        }
        return ECLocationHelper.INSTANCE.isLocationEnabled(ECAppInfoService.INSTANCE.getApplicationContext());
    }
}
