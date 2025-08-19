package com.bytedance.android.livesdk.chatroom.model.interact;

import com.bytedance.android.livesdk.chatroom.interact.model.ILinkmicSetting;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkmicSetting;
import com.bytedance.android.livesdkapi.util.KotlinTypeUtilsKt;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@ProtoMessage("webcast.api.linkmic_audience.GetSettingsResponse.ResponseData")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class AudienceSetting extends FlexModelBase<IAudienceSetting> implements IAudienceSetting {

    @SerializedName("big_party_accept_need_verified")
    public boolean accept_need_verified;

    @SerializedName("audio_chat_accept_need_verified")
    public boolean audioChatAcceptNeedVerified;

    @SerializedName("audio_chat_only_accept_follower_apply")
    public boolean audioChatOnlyAcceptFollowerApply;

    @SerializedName("intimate_chat_accept_need_verified")
    public boolean intimateChatAcceptNeedVerified;

    @SerializedName("intimate_chat_only_join_through_invitation")
    public boolean intimateChatOnlyJoinThroughInvitation;

    @SerializedName("intimate_chat_only_accept_follower_apply")
    public boolean intimateOnlyAcceptFollowerApply;

    @SerializedName("is_turn_on")
    public int isTurnOn;

    @SerializedName("settings")
    public List<LinkmicSetting> settings;

    @SerializedName("big_party_only_accept_follower_apply")
    public boolean videoTalkOnlyAcceptFollower;

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAudienceSetting
    public int getIsTurnOn() {
        return this.isTurnOn;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAudienceSetting
    public boolean isAcceptNeedVerified() {
        return this.accept_need_verified;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAudienceSetting
    public boolean isAudioChatAcceptNeedVerified() {
        return this.audioChatAcceptNeedVerified;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAudienceSetting
    public boolean isAudioChatOnlyAcceptFollowerApply() {
        return this.audioChatOnlyAcceptFollowerApply;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAudienceSetting
    public boolean isIntimateChatAcceptNeedVerified() {
        return this.intimateChatAcceptNeedVerified;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAudienceSetting
    public boolean isIntimateChatOnlyJoinThroughInvitation() {
        return this.intimateChatOnlyJoinThroughInvitation;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAudienceSetting
    public boolean isIntimateOnlyAcceptFollowerApply() {
        return this.intimateOnlyAcceptFollowerApply;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAudienceSetting
    public boolean isVideoTalkOnlyAcceptFollower() {
        return this.videoTalkOnlyAcceptFollower;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAudienceSetting
    public List<ILinkmicSetting> getSettings() {
        return KotlinTypeUtilsKt.LIZ(this.settings);
    }

    public AudienceSetting() {
        super(IAudienceSetting.class);
        this.settings = new ArrayList();
    }

    private String settingsToStr() {
        List<LinkmicSetting> list = this.settings;
        if (list != null && !list.isEmpty()) {
            StringBuilder sb = new StringBuilder("{");
            Iterator<LinkmicSetting> it = this.settings.iterator();
            while (it.hasNext()) {
                sb.append(it.next().toString());
                sb.append(";");
            }
            sb.append("}");
            return sb.toString();
        }
        return "";
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudienceSetting{isTurnOn=");
        sb.append(this.isTurnOn);
        sb.append(", videoTalkAcceptNeedVerify=");
        sb.append(this.accept_need_verified);
        sb.append(", videoTalkOnlyAcceptFollower=");
        sb.append(this.videoTalkOnlyAcceptFollower);
        sb.append(", intimateOnlyAcceptFollower=");
        sb.append(this.intimateOnlyAcceptFollowerApply);
        sb.append(", intimateOnlyJoinByInvitation=");
        sb.append(this.intimateChatOnlyJoinThroughInvitation);
        sb.append(", intimateAcceptNeedVerify=");
        sb.append(this.intimateChatAcceptNeedVerified);
        sb.append(", audioChatAcceptNeedVerify=");
        sb.append(this.audioChatAcceptNeedVerified);
        sb.append(", audioChatOnlyAcceptFollower=");
        sb.append(this.audioChatOnlyAcceptFollowerApply);
        sb.append(", settings=");
        sb.append(settingsToStr());
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAudienceSetting
    public void setAcceptNeedVerified(boolean z) {
        this.accept_need_verified = z;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAudienceSetting
    public void setAudioChatAcceptNeedVerified(boolean z) {
        this.audioChatAcceptNeedVerified = z;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAudienceSetting
    public void setAudioChatOnlyAcceptFollowerApply(boolean z) {
        this.audioChatOnlyAcceptFollowerApply = z;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAudienceSetting
    public void setIntimateChatAcceptNeedVerified(boolean z) {
        this.intimateChatAcceptNeedVerified = z;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAudienceSetting
    public void setIntimateChatOnlyJoinThroughInvitation(boolean z) {
        this.intimateChatOnlyJoinThroughInvitation = z;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAudienceSetting
    public void setIntimateOnlyAcceptFollowerApply(boolean z) {
        this.intimateOnlyAcceptFollowerApply = z;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAudienceSetting
    public void setIsTurnOn(int i) {
        this.isTurnOn = i;
    }

    public void setSettings(List<LinkmicSetting> list) {
        this.settings = list;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAudienceSetting
    public void setVideoTalkOnlyAcceptFollower(boolean z) {
        this.videoTalkOnlyAcceptFollower = z;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAudienceSetting
    public void setSettingsExt(List<ILinkmicSetting> list) {
        this.settings = KotlinTypeUtilsKt.LIZ(list);
    }
}
