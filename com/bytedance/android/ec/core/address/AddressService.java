package com.bytedance.android.ec.core.address;

import X.C1175440gaJ;
import X.C2339441Gb5;
import com.bytedance.android.ec.core.utils.ThreadUtilKt;
import com.bytedance.android.ec.core.utils.UIUtils;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.shopping.api.address.AddressResult;
import com.bytedance.android.shopping.api.address.AddressUpdateDialogConfig;
import com.bytedance.android.shopping.api.address.IAddressService;
import com.bytedance.android.shopping.api.address.IResultCallback;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class AddressService implements IAddressService {
    public AddressService() {
        Lazy lazy = UIUtils.LIZ;
        UIUtils.LIZIZ().post(new Runnable() { // from class: com.bytedance.android.ec.core.address.AddressService.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ThreadUtilKt.LIZIZ(AFLambdaS349S0000000_51.get$arr$(3));
            }
        });
    }

    @Override // com.bytedance.android.shopping.api.address.IAddressService
    public final AddressUpdateDialogConfig getAddressUpdateDialogConfig() {
        AddressSDK addressSDK = AddressSDK.LIZ;
        C2339441Gb5 c2339441Gb5 = AddressSDK.LIZIZ;
        return new AddressUpdateDialogConfig(c2339441Gb5.LJ, c2339441Gb5.LJI.LJ().LIZLLL());
    }

    @Override // com.bytedance.android.shopping.api.address.IAddressService
    public final void showAddressUpdateDialog(String str) {
        AddressSDK addressSDK = AddressSDK.LIZ;
        AddressSDK.LJIJJLI(str);
    }

    @Override // com.bytedance.android.shopping.api.address.IAddressService
    public final String getBtmCodeInSaas(String bizCode) {
        Map<String, String> mapLJFF;
        Intrinsics.checkNotNullParameter(bizCode, "bizCode");
        AddressSDK addressSDK = AddressSDK.LIZ;
        if (ECAppInfoService.INSTANCE.isSaas() && (mapLJFF = AddressSDK.LIZIZ.LJI.LJFF()) != null) {
            return mapLJFF.get(bizCode);
        }
        return null;
    }

    @Override // com.bytedance.android.shopping.api.address.IAddressService
    public final AddressResult getAddress(Object obj, String str, int i) {
        return AddressSDK.LIZ.LJIIIIZZ(i, obj, str, "native");
    }

    @Override // com.bytedance.android.shopping.api.address.IAddressService
    public final void setAddress(JSONObject address, int i, boolean z, IResultCallback iResultCallback, C1175440gaJ c1175440gaJ) throws JSONException {
        Intrinsics.checkNotNullParameter(address, "address");
        AddressSDK.LIZ.LJIJI(address, i, z, iResultCallback, c1175440gaJ);
    }
}
