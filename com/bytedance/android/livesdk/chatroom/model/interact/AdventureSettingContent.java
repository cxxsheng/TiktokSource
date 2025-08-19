package com.bytedance.android.livesdk.chatroom.model.interact;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.data.AdventureSettingContent")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class AdventureSettingContent extends FlexModelBase<IAdventureSettingContent> implements IAdventureSettingContent {

    @SerializedName("call_stage")
    public AdventureStageInfo callStageInfo;

    @SerializedName("header_background")
    public ImageModel headerBackground;

    @SerializedName("stage_info_list")
    public List<AdventureStageInfo> normalStageInfoList;

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAdventureSettingContent
    public IAdventureStageInfo getCallStageInfo() {
        return this.callStageInfo;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAdventureSettingContent
    public IImageModel getHeaderBackground() {
        return this.headerBackground;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAdventureSettingContent
    public List<IAdventureStageInfo> getNormalStageInfoList() {
        return this.normalStageInfoList;
    }

    public AdventureSettingContent() {
        super(IAdventureSettingContent.class);
    }
}
