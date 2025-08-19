package com.bytedance.android.livesdk.chatroom.model.interact;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.data.AdventurePlayModeInfo")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class AdventurePlayModeInfo extends FlexModelBase<IAdventurePlayModeInfo> implements IAdventurePlayModeInfo {

    @SerializedName("finish_animation")
    public ImageModel finishAnimation;

    @SerializedName("linked_user_list")
    public List<AdventureUserInfo> linkedUserList;

    @SerializedName("play_id")
    public long playId;

    @SerializedName("play_id_str")
    public String playIdStr;

    @SerializedName("play_mode_status")
    public int playModeStatus;

    @SerializedName("setting_content")
    public AdventureSettingContent settingContent;

    @SerializedName("start_animation")
    public ImageModel startAnimation;

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAdventurePlayModeInfo
    public IImageModel getFinishAnimation() {
        return this.finishAnimation;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAdventurePlayModeInfo
    public List<IAdventureUserInfo> getLinkedUserList() {
        return this.linkedUserList;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAdventurePlayModeInfo
    public long getPlayId() {
        return this.playId;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAdventurePlayModeInfo
    public String getPlayIdStr() {
        return this.playIdStr;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAdventurePlayModeInfo
    public int getPlayModeStatus() {
        return this.playModeStatus;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAdventurePlayModeInfo
    public AdventureSettingContent getSettingContent() {
        return this.settingContent;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAdventurePlayModeInfo
    public IImageModel getStartAnimation() {
        return this.startAnimation;
    }

    public AdventurePlayModeInfo() {
        super(IAdventurePlayModeInfo.class);
    }
}
