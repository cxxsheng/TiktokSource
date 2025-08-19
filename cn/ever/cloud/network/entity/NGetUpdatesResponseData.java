package cn.ever.cloud.network.entity;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes6.dex */
public final class NGetUpdatesResponseData {

    @SerializedName("user_data")
    public final NGetUserResourcesResponseData userData;

    public final NGetUserResourcesResponseData getUserData() {
        return this.userData;
    }

    public NGetUpdatesResponseData(NGetUserResourcesResponseData nGetUserResourcesResponseData) {
        this.userData = nGetUserResourcesResponseData;
    }
}
