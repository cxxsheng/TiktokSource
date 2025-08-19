package com.bytedance.android.live.liveinteract.plantform.model;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.api.linkmic_audience.InviteSearchResponse.ResponseData")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class InviteSearchData extends FlexModelBase<IInviteSearchData> implements IInviteSearchData {

    @SerializedName("user")
    public List<LinkPlayerInfo> mPlayerInfo;

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IInviteSearchData
    public List<ILinkPlayerInfoBridge> getMPlayerInfo() {
        return this.mPlayerInfo;
    }

    public InviteSearchData() {
        super(IInviteSearchData.class);
    }
}
