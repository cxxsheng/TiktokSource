package com.bytedance.android.live.base.model.user;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.data.User.FansGroupInfo")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class FansGroupInfo extends FlexModelBase<IFansGroupInfo> implements IFansGroupInfo {

    @SerializedName("list_fans_group_url")
    public String fansGroupUrl;

    @Override // com.bytedance.android.live.base.model.user.IFansGroupInfo
    public String getFansGroupUrl() {
        return this.fansGroupUrl;
    }

    public FansGroupInfo() {
        super(IFansGroupInfo.class);
    }

    @Override // com.bytedance.android.live.base.model.user.IFansGroupInfo
    public void setFansGroupUrl(String str) {
        this.fansGroupUrl = str;
    }
}
