package com.bytedance.android.livesdk.chatroom.model.interact;

import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.api.linkmic_audience.GetGuestBattleConfResponse.ResponseData")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class GuestBattleConfig extends FlexModelBase<IGuestBattleConfig> implements IGuestBattleConfig {

    @SerializedName("dress_id")
    public String dressId;

    @SerializedName("duration_list")
    public List<Long> durationList;

    @SerializedName("recommend_score_type")
    public int recommendScoreType;

    @SerializedName("score_list")
    public List<GuestBattleScoreInfo> scoreInfoList;

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleConfig
    public String getDressId() {
        return this.dressId;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleConfig
    public List<Long> getDurationList() {
        return this.durationList;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleConfig
    public int getRecommendScoreType() {
        return this.recommendScoreType;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleConfig
    public List<IGuestBattleScoreInfo> getScoreInfoList() {
        return this.scoreInfoList;
    }

    public GuestBattleConfig() {
        super(IGuestBattleConfig.class);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuestBattleConfig{durationList=");
        sb.append(this.durationList);
        sb.append(", dressId='");
        sb.append(this.dressId);
        sb.append('\'');
        sb.append(", scoreInfoList=");
        sb.append(this.scoreInfoList);
        sb.append(", recommendScoreType=");
        sb.append(this.recommendScoreType);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleConfig
    public void setScoreInfoList(List<? extends IGuestBattleScoreInfo> list) {
        this.scoreInfoList = ModelXCastToKt.castToRealModelList(this.scoreInfoList);
    }
}
