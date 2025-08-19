package cn.ever.cloud.network.entity;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes6.dex */
public final class NGetAssetEncResponseData {

    @SerializedName("asset_enc")
    public final NAssetEnc assetEnc;

    public final NAssetEnc getAssetEnc() {
        return this.assetEnc;
    }

    public NGetAssetEncResponseData(NAssetEnc nAssetEnc) {
        this.assetEnc = nAssetEnc;
    }
}
