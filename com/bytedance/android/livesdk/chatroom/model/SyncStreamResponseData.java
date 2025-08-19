package com.bytedance.android.livesdk.chatroom.model;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.api.im.SendSyncStreamInfoResponse.ResponseData")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class SyncStreamResponseData extends FlexModelBase<ISyncStreamResponseData> implements ISyncStreamResponseData {

    @SerializedName("status_code")
    public long status_code;

    @Override // com.bytedance.android.livesdk.chatroom.model.ISyncStreamResponseData
    public long getStatus_code() {
        return this.status_code;
    }

    public SyncStreamResponseData() {
        super(ISyncStreamResponseData.class);
    }
}
