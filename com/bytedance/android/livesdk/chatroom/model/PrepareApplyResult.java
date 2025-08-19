package com.bytedance.android.livesdk.chatroom.model;

import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.api.linkmic_audience.PrepareApplyResponse.ResponseData")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class PrepareApplyResult extends FlexModelBase<IPrepareApplyResult> implements IPrepareApplyResult {

    @SerializedName("display_text")
    public Text displayText;

    @Override // com.bytedance.android.livesdk.chatroom.model.IPrepareApplyResult
    public Text getDisplayText() {
        return this.displayText;
    }

    public PrepareApplyResult() {
        super(IPrepareApplyResult.class);
    }
}
