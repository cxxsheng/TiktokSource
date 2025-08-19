package com.bytedance.android.live.liveinteract.plantform.model;

import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.api.linkmic_audience.ListPairUsersResponse.ResponseData")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class ListPairUsersData extends FlexModelBase<IListPairUsersData> implements IListPairUsersData {

    @IgnoreProtoFieldCheck
    @SerializedName("has_more")
    public boolean hasMore;

    @SerializedName("users")
    public List<PairUser> users;

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IListPairUsersData
    public List<IPairUser> getUsers() {
        return this.users;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IListPairUsersData
    public boolean isHasMore() {
        return this.hasMore;
    }

    public ListPairUsersData() {
        super(IListPairUsersData.class);
    }
}
