package com.bytedance.android.ec.core.address.api;

import X.C2339531GbE;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes48.dex */
public final class ReportAddressResponse extends CommerceBaseResponse {

    @SerializedName("address")
    public AddressItemVO address;

    @SerializedName("log_id")
    public final String logId;

    @SerializedName("server_time")
    public long serverTime = C2339531GbE.LJIIIZ();

    public final AddressItemVO getAddress() {
        return this.address;
    }

    public final String getLogId() {
        return this.logId;
    }

    public final long getServerTime() {
        return this.serverTime;
    }

    public final boolean isValid() {
        AddressItemVO addressItemVO;
        if (getStatusCode() == 0 && (addressItemVO = this.address) != null && addressItemVO.getAddressVO() != null) {
            return true;
        }
        return false;
    }

    public final void setAddress(AddressItemVO addressItemVO) {
        this.address = addressItemVO;
    }

    public final void setServerTime(long j) {
        this.serverTime = j;
    }
}
