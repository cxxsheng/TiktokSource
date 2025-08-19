package com.bytedance.android.livesdk.chatroom.model.interact;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.data.AdventurePairInfo")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class AdventurePairInfo extends FlexModelBase<IAdventurePairInfo> implements IAdventurePairInfo {

    @SerializedName("call_status")
    public int callStatus;

    @SerializedName("caller_user_id")
    public long callerUserId;

    @SerializedName("caller_user_open_id")
    public String callerUserOpenId;

    @SerializedName("from_user")
    public AdventureUserInfo fromUser;

    @SerializedName("next_stage_score")
    public long nextStageScore;

    @SerializedName("pair_id")
    public long pairId;

    @SerializedName("pair_id_str")
    public String pairIdStr;

    @SerializedName("pair_status")
    public int pairStatus;

    @SerializedName("score")
    public long score;

    @SerializedName("stage_id")
    public long stageId;

    @SerializedName("stage_info")
    public AdventureStageInfo stageInfo;

    @SerializedName("to_user")
    public AdventureUserInfo toUser;

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAdventurePairInfo
    public int getCallStatus() {
        return this.callStatus;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAdventurePairInfo
    public IAdventureUserInfo getFromUser() {
        return this.fromUser;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAdventurePairInfo
    public long getNextStageScore() {
        return this.nextStageScore;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAdventurePairInfo
    public long getPairId() {
        return this.pairId;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAdventurePairInfo
    public String getPairIdStr() {
        return this.pairIdStr;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAdventurePairInfo
    public int getPairStatus() {
        return this.pairStatus;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAdventurePairInfo
    public long getScore() {
        return this.score;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAdventurePairInfo
    public long getStageId() {
        return this.stageId;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAdventurePairInfo
    public IAdventureStageInfo getStageInfo() {
        return this.stageInfo;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAdventurePairInfo
    public IAdventureUserInfo getToUser() {
        return this.toUser;
    }

    public AdventurePairInfo() {
        super(IAdventurePairInfo.class);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAdventurePairInfo
    public String getCallerUserIdString() {
        return String.valueOf(this.callerUserId);
    }
}
