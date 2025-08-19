package com.bytedance.android.livesdk.chatroom.model.interact;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.data.AdventureStageInfo")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes49.dex */
public class AdventureStageInfo extends FlexModelBase<IAdventureStageInfo> implements IAdventureStageInfo {

    @SerializedName("paired_user_avatar_bg")
    public ImageModel avatarBgImage;

    @SerializedName("button_status")
    public int buttonStatus;

    @SerializedName("process_bar_bubble_header_image")
    public ImageModel processBarBubbleHeaderImage;

    @SerializedName("process_bar_bubble_image")
    public ImageModel processBarBubbleImage;

    @SerializedName("process_bar_dot_image")
    public ImageModel processBarDotImage;

    @SerializedName("process_bar_header_image")
    public ImageModel processBarHeaderImage;

    @SerializedName("process_bar_image")
    public ImageModel processBarImage;

    @SerializedName("process_bar_track_image")
    public ImageModel processBarTrackImage;

    @SerializedName("stage_background")
    public ImageModel stageBackgroundImage;

    @SerializedName("stage_call_duration")
    public long stageCallDuration;

    @SerializedName("stage_call_duration_list")
    public List<Long> stageCallDurationList;

    @SerializedName("stage_id")
    public long stageId;

    @SerializedName("stage_lower_limit_score")
    public long stageLowerLimitScore;

    @SerializedName("stage_lower_limit_score_list")
    public List<Long> stageLowerLimitScoreList;

    @SerializedName("stage_name")
    public String stageName;

    @SerializedName("stage_type")
    public int stageType;

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAdventureStageInfo
    public IImageModel getAvatarBgImage() {
        return this.avatarBgImage;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAdventureStageInfo
    public int getButtonStatus() {
        return this.buttonStatus;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAdventureStageInfo
    public IImageModel getProcessBarBubbleHeaderImage() {
        return this.processBarBubbleHeaderImage;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAdventureStageInfo
    public IImageModel getProcessBarBubbleImage() {
        return this.processBarBubbleImage;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAdventureStageInfo
    public IImageModel getProcessBarDotImage() {
        return this.processBarDotImage;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAdventureStageInfo
    public IImageModel getProcessBarHeaderImage() {
        return this.processBarHeaderImage;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAdventureStageInfo
    public IImageModel getProcessBarImage() {
        return this.processBarImage;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAdventureStageInfo
    public IImageModel getProcessBarTrackImage() {
        return this.processBarTrackImage;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAdventureStageInfo
    public IImageModel getStageBackgroundImage() {
        return this.stageBackgroundImage;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAdventureStageInfo
    public long getStageCallDuration() {
        return this.stageCallDuration;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAdventureStageInfo
    public List<Long> getStageCallDurationList() {
        return this.stageCallDurationList;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAdventureStageInfo
    public long getStageId() {
        return this.stageId;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAdventureStageInfo
    public long getStageLowerLimitScore() {
        return this.stageLowerLimitScore;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAdventureStageInfo
    public List<Long> getStageLowerLimitScoreList() {
        return this.stageLowerLimitScoreList;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAdventureStageInfo
    public String getStageName() {
        return this.stageName;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAdventureStageInfo
    public int getStageType() {
        return this.stageType;
    }

    public AdventureStageInfo() {
        super(IAdventureStageInfo.class);
    }
}
