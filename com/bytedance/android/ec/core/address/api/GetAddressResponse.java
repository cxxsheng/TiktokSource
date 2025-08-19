package com.bytedance.android.ec.core.address.api;

import X.C2339531GbE;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes48.dex */
public final class GetAddressResponse extends CommerceBaseResponse {

    @SerializedName("address_list")
    public List<AddressItemVO> addressList;

    @SerializedName("log_id")
    public final String logId;

    @SerializedName("server_time")
    public long serverTime = C2339531GbE.LJIIIZ();

    public final List<AddressItemVO> getAddressList() {
        return this.addressList;
    }

    public final String getLogId() {
        return this.logId;
    }

    public final long getServerTime() {
        return this.serverTime;
    }

    public final boolean isValid() {
        List<AddressItemVO> list;
        if (getStatusCode() != 0 || (list = this.addressList) == null || !(!list.isEmpty())) {
            return false;
        }
        return true;
    }

    public final void setAddressList(List<AddressItemVO> list) {
        this.addressList = list;
    }

    public final void setServerTime(long j) {
        this.serverTime = j;
    }
}
