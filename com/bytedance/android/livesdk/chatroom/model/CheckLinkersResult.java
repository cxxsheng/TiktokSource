package com.bytedance.android.livesdk.chatroom.model;

import com.bytedance.android.livesdk.link.model.ICheckLinkersResult;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.api.linkmic_audience.CheckLinkersResponse.Data")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class CheckLinkersResult extends FlexModelBase<ICheckLinkersResult> implements ICheckLinkersResult {

    @SerializedName("linkmic_id_str")
    public List<String> linkMicIds;

    @SerializedName("sleep_second")
    public long sleepTime;

    @Override // com.bytedance.android.livesdk.link.model.ICheckLinkersResult
    public List<String> getLinkMicIds() {
        return this.linkMicIds;
    }

    @Override // com.bytedance.android.livesdk.link.model.ICheckLinkersResult
    public long getSleepTime() {
        return this.sleepTime;
    }

    public CheckLinkersResult() {
        super(ICheckLinkersResult.class);
    }
}
