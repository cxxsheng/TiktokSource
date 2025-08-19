package com.bytedance.android.live.liveinteract.plantform.model;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.data.LinkmicQuickInteract")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class LinkMicQuickInteract extends FlexModelBase<ILinkMicQuickInteract> implements ILinkMicQuickInteract {

    @SerializedName("thanks_carousel_duration")
    public long interactCarouselDuration;

    @SerializedName("thanks_content")
    public String interactContent;

    @SerializedName("interact_type")
    public int interactType;

    @SerializedName("schema")
    public String schema;

    @SerializedName("send_gift_user")
    public User sendGiftUser;

    @SerializedName("text")
    public Text text;

    @SerializedName("receive_gift_user_id")
    public long toUsedID;

    @SerializedName("receive_gift_user_open_id")
    public String toUsedOpenID;

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkMicQuickInteract
    public long getInteractCarouselDuration() {
        return this.interactCarouselDuration;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkMicQuickInteract
    public CharSequence getInteractContent() {
        return this.interactContent;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkMicQuickInteract
    public int getInteractType() {
        return this.interactType;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkMicQuickInteract
    public String getSchema() {
        return this.schema;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkMicQuickInteract
    public IBaseUser getSendGiftUser() {
        return this.sendGiftUser;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkMicQuickInteract
    public Text getText() {
        return this.text;
    }

    public LinkMicQuickInteract() {
        super(ILinkMicQuickInteract.class);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkMicQuickInteract
    public String getToUsedID() {
        return UserIdCompat.CC.userId(Long.valueOf(this.toUsedID), this.toUsedOpenID);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LinkMicQuickInteract{sendGiftUser=");
        sb.append(this.sendGiftUser);
        sb.append(", interactCarouselDuration=");
        sb.append(this.interactCarouselDuration);
        sb.append(", interactContent='");
        sb.append(this.interactContent);
        sb.append('\'');
        sb.append(", toUsedID=");
        sb.append(this.toUsedID);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
