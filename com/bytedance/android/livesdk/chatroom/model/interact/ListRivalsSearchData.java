package com.bytedance.android.livesdk.chatroom.model.interact;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.api.battle.RivalsSearchResponse.ResponseData")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class ListRivalsSearchData extends FlexModelBase<IListRivalsSearchData> implements IListRivalsSearchData {

    @SerializedName("anchor_info_list")
    public List<RivalsSearchAnchorInfo> anchorInfo;

    @SerializedName("has_more")
    public boolean hasMore;

    @SerializedName("search_id")
    public String searchId;

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IListRivalsSearchData
    public List<IRivalsSearchAnchorInfo> getAnchorInfo() {
        return this.anchorInfo;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IListRivalsSearchData
    public String getSearchId() {
        return this.searchId;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IListRivalsSearchData
    public boolean isHasMore() {
        return this.hasMore;
    }

    public ListRivalsSearchData() {
        super(IListRivalsSearchData.class);
    }

    public void setAnchorInfo(List<RivalsSearchAnchorInfo> list) {
        this.anchorInfo = list;
    }

    public void setHasMore(boolean z) {
        this.hasMore = z;
    }

    public void setSearchId(String str) {
        this.searchId = str;
    }
}
