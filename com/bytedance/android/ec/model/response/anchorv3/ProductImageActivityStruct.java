package com.bytedance.android.ec.model.response.anchorv3;

import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class ProductImageActivityStruct implements Serializable {

    @SerializedName("detail_frame")
    public ECUrlModel detailFrame;

    public final ECUrlModel getDetailFrame() {
        return this.detailFrame;
    }

    public final void setDetailFrame(ECUrlModel eCUrlModel) {
        this.detailFrame = eCUrlModel;
    }
}
