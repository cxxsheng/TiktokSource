package com.bytedance.android.livesdk.chatroom.interact.model;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.data.RivalExtraInfo.LinkerInfo")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class LinkerInfo extends FlexModelBase<ILinkerInfo> implements ILinkerInfo {

    @SerializedName("linked_users")
    public List<LinkedUserInfo> linkedUserInfos;

    @Override // com.bytedance.android.livesdk.chatroom.interact.model.ILinkerInfo
    public List<ILinkedUserInfo> getLinkedUserInfos() {
        return this.linkedUserInfos;
    }

    public LinkerInfo() {
        super(ILinkerInfo.class);
    }
}
