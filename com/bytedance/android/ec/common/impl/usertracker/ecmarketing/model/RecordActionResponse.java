package com.bytedance.android.ec.common.impl.usertracker.ecmarketing.model;

import X.C19549111Tq;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes53.dex */
public final class RecordActionResponse extends CommerceBaseResponse {

    @SerializedName("data")
    public List<C19549111Tq> switchList;

    public final List<C19549111Tq> getSwitchList() {
        return this.switchList;
    }

    public final void setSwitchList(List<C19549111Tq> list) {
        this.switchList = list;
    }
}
