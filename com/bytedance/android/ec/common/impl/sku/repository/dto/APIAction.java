package com.bytedance.android.ec.common.impl.sku.repository.dto;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class APIAction implements Serializable {

    @SerializedName("action_type")
    public final String actionType;

    @SerializedName("param")
    public final String param;

    public final String getActionType() {
        return this.actionType;
    }

    public final String getParam() {
        return this.param;
    }

    public APIAction() {
        this(null, null);
    }

    public APIAction(String str, String str2) {
        this.actionType = str;
        this.param = str2;
    }
}
