package X;

import android.content.Intent;
import com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest;
import com.bytedance.bdp.serviceapi.hostimpl.router.listener.BdpGetAddressCallback;
import com.bytedance.bdp.serviceapi.hostimpl.router.model.BdpAddress;
import com.ss.android.ugc.aweme.miniapp_api.model.AddressInfo;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1HMK, reason: invalid class name */
/* loaded from: classes48.dex */
public class C1HMK implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Intent a;
    public final /* synthetic */ BdpGetAddressCallback b;
    public final /* synthetic */ C1HMJ c;

    @Override // java.lang.Runnable
    public final void run() {
        this.c.a.startForResult(this.a, new BdpActivityResultRequest.Callback() { // from class: X.1HMx
            @Override // com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest.Callback
            public final void onActivityResult(int i, int i2, Intent intent) {
                if (i2 == 10002 && intent != null) {
                    AddressInfo addressInfo = (AddressInfo) intent.getSerializableExtra("ChooseAddressExtra");
                    if (addressInfo != null) {
                        BdpAddress bdpAddress = new BdpAddress();
                        bdpAddress.setUserName(addressInfo.getName());
                        bdpAddress.setTelNumber(addressInfo.getTelephone());
                        bdpAddress.setProvinceName(addressInfo.getProvince());
                        bdpAddress.setCityName(addressInfo.getCity());
                        bdpAddress.setCountyName(addressInfo.getDistrict());
                        bdpAddress.setDistrict(addressInfo.getDistrict());
                        bdpAddress.setDetailInfo(addressInfo.getAddress());
                        bdpAddress.setPostalCode(String.valueOf(addressInfo.getProvinceCode()));
                        bdpAddress.setCityCode(String.valueOf(addressInfo.getCityCode()));
                        bdpAddress.setDistrictCode(String.valueOf(addressInfo.getDistrictCode()));
                        BdpGetAddressCallback bdpGetAddressCallback = this.LIZ.b;
                        if (bdpGetAddressCallback != null) {
                            bdpGetAddressCallback.onSuccess(bdpAddress);
                            return;
                        }
                        return;
                    }
                    BdpGetAddressCallback bdpGetAddressCallback2 = this.LIZ.b;
                    if (bdpGetAddressCallback2 == null) {
                        return;
                    }
                    bdpGetAddressCallback2.onFail("no valid address");
                    return;
                }
                BdpGetAddressCallback bdpGetAddressCallback3 = this.LIZ.b;
                if (bdpGetAddressCallback3 == null) {
                    return;
                }
                bdpGetAddressCallback3.onCancel();
            }
        });
    }

    public C1HMK(C1HMJ c1hmj, Intent intent, BdpGetAddressCallback bdpGetAddressCallback) {
        this.c = c1hmj;
        this.a = intent;
        this.b = bdpGetAddressCallback;
    }
}
