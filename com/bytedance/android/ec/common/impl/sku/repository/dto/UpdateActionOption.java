package com.bytedance.android.ec.common.impl.sku.repository.dto;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes53.dex */
public final class UpdateActionOption implements Serializable {

    @SerializedName("actions")
    public final List<APIAction> actions;

    public final List<APIAction> getActions() {
        return this.actions;
    }

    public UpdateActionOption() {
        this(null);
    }

    public UpdateActionOption(List<APIAction> list) {
        this.actions = list;
    }
}
