package com.bytedance.android.live.liveinteract.plantform.model;

import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.api.linkmic_audience.UpdatePairUserResponse.ResponseData")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class UpdatePairUserData extends FlexModelBase<IUpdatePairUserData> implements IUpdatePairUserData {

    @IgnoreProtoFieldCheck
    @SerializedName("has_more")
    public boolean hasMore;

    @SerializedName("users")
    public List<PairUser> users;

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IUpdatePairUserData
    public List<PairUser> getUsers() {
        return this.users;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IUpdatePairUserData
    public boolean isHasMore() {
        return this.hasMore;
    }

    public UpdatePairUserData() {
        super(IUpdatePairUserData.class);
    }
}
