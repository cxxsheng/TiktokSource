package com.bytedance.android.ec.common.impl.sku.repository.dto;

import com.bytedance.android.ec.model.sku.ButtonTipComponent;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class UpdateSkuVO implements Serializable {

    @SerializedName("button_tip")
    public final ButtonTipComponent buttonTip;

    @SerializedName("promise_type")
    public final String promiseType;

    public final ButtonTipComponent getButtonTip() {
        return this.buttonTip;
    }

    public final String getPromiseType() {
        return this.promiseType;
    }

    public UpdateSkuVO() {
        this(null, null);
    }

    public UpdateSkuVO(ButtonTipComponent buttonTipComponent, String str) {
        this.buttonTip = buttonTipComponent;
        this.promiseType = str;
    }
}
