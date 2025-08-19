package com.bytedance.android.livesdk.chatroom.model.interact;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

@ProtoMessage("webcast.data.AdventureCardInfo")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class AdventureCardInfo extends FlexModelBase<IAdventureCardInfo> implements IAdventureCardInfo {

    @SerializedName("background")
    public ImageModel background;

    @SerializedName("card_id")
    public long cardId;

    @SerializedName("card_unique_id")
    public long cardUniqueId;

    @SerializedName("card_unique_id_str")
    public String cardUniqueIdStr;

    @SerializedName("from_stage_id")
    public long fromStageId;

    @SerializedName("paired_user_nickname_color")
    public String nickNameColor;

    @SerializedName("pair_id")
    public long pairId;

    @SerializedName("timestamp")
    public AdventureFont timestamp;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public AdventureFont title;

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAdventureCardInfo
    public IImageModel getBackground() {
        return this.background;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAdventureCardInfo
    public long getCardId() {
        return this.cardId;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAdventureCardInfo
    public long getCardUniqueId() {
        return this.cardUniqueId;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAdventureCardInfo
    public String getCardUniqueIdStr() {
        return this.cardUniqueIdStr;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAdventureCardInfo
    public long getFromStageId() {
        return this.fromStageId;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAdventureCardInfo
    public String getNickNameColor() {
        return this.nickNameColor;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAdventureCardInfo
    public long getPairId() {
        return this.pairId;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAdventureCardInfo
    public IAdventureFont getTimestamp() {
        return this.timestamp;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAdventureCardInfo
    public IAdventureFont getTitle() {
        return this.title;
    }

    public AdventureCardInfo() {
        super(IAdventureCardInfo.class);
        this.nickNameColor = "";
    }
}
