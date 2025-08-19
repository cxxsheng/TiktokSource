package com.bytedance.android.livesdk.chatroom.model.interact;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.api.linkmic_audience.ShowGuidelineResponse.Data")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class ShowGuidelineResponse extends FlexModelBase<IShowGuidelineResponse> implements IShowGuidelineResponse {

    @SerializedName("show_guideline_count")
    public long showGuidelineCount;

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IShowGuidelineResponse
    public long getShowGuidelineCount() {
        return this.showGuidelineCount;
    }

    public ShowGuidelineResponse() {
        super(IShowGuidelineResponse.class);
    }
}
