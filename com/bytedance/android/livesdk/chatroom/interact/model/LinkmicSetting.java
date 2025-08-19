package com.bytedance.android.livesdk.chatroom.interact.model;

import X.C2597109zq;
import com.bytedance.android.livesdk.chatroom.model.interact.AudioSubtitleContent;
import com.bytedance.android.livesdk.chatroom.model.interact.DuoBattleConfigContent;
import com.bytedance.android.livesdk.chatroom.model.interact.IApplicationReasonContent;
import com.bytedance.android.livesdk.chatroom.model.interact.ISettingContent;
import com.bytedance.android.livesdk.chatroom.model.interact.KTVComponentContent;
import com.bytedance.android.livesdk.chatroom.model.interact.LinkmicInitInfoContent;
import com.bytedance.android.livesdk.chatroom.model.interact.NormalPaidLinkmicAddPriceContent;
import com.bytedance.android.livesdk.chatroom.model.interact.NormalPaidLinkmicDescContent;
import com.bytedance.android.livesdk.chatroom.model.interact.NormalPaidLinkmicSettingContent;
import com.bytedance.android.livesdk.chatroom.model.interact.SelfDisciplineInfo;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class LinkmicSetting extends FlexModelBase<ILinkmicSetting> implements ILinkmicSetting {

    @IgnoreProtoFieldCheck
    @SerializedName(MiPushMessage.KEY_CONTENT)
    public SettingContent content;

    @SerializedName("key")
    public int key;

    @SerializedName("value")
    public int value;

    public static boolean isOpen(int i) {
        return i == 0 || i == 1;
    }

    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class ApplicationReasonContent extends FlexModelBase<IApplicationReasonContent> implements IApplicationReasonContent {

        @SerializedName("DefaultApplicationReasonExample")
        public String defaultReason;

        @SerializedName("ApplicationReasonExample")
        public String manualReason;

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IApplicationReasonContent
        public String getDefaultReason() {
            return this.defaultReason;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IApplicationReasonContent
        public String getManualReason() {
            return this.manualReason;
        }

        public ApplicationReasonContent() {
            super(IApplicationReasonContent.class);
        }
    }

    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class SettingContent extends FlexModelBase<ISettingContent> implements ISettingContent {

        @SerializedName("application_reason_content")
        public ApplicationReasonContent applicationReasonContent;

        @SerializedName("audio_subtitle_content")
        public AudioSubtitleContent audioSubtitleContent;

        @SerializedName("duo_battle_config_content")
        public DuoBattleConfigContent duoBattleConfigContent;

        @SerializedName("guest_battle_config_content")
        public GuestBattleConfigContent guestBattleConfigContent;

        @IgnoreProtoFieldCheck
        @SerializedName("guest_link_content")
        public C2597109zq guestLinkContent;

        @SerializedName("ktv_component_content")
        public KTVComponentContent ktvComponentContent;

        @SerializedName("linkmic_init_info_content")
        public LinkmicInitInfoContent linkmicInitInfoContent;

        @SerializedName("normal_paid_linkmic_add_price_content")
        public NormalPaidLinkmicAddPriceContent normalPaidLinkmicAddPriceContent;

        @SerializedName("normal_paid_linkmic_desc_content")
        public NormalPaidLinkmicDescContent normalPaidLinkmicDescContent;

        @SerializedName("normal_paid_linkmic_setting_content")
        public NormalPaidLinkmicSettingContent normalPaidLinkmicSettingContent;

        @SerializedName("room_battle_setting_content")
        public RoomBattleSettingContent roomBattleSettingContent;

        @SerializedName("self_discipline_info")
        public SelfDisciplineInfo selfDisciplineInfo;

        @SerializedName("team_fight_config_content")
        public TeamFightConfigContent teamFightConfigContent;

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.ISettingContent
        public ApplicationReasonContent getApplicationReasonContent() {
            return this.applicationReasonContent;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.ISettingContent
        public AudioSubtitleContent getAudioSubtitleContent() {
            return this.audioSubtitleContent;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.ISettingContent
        public DuoBattleConfigContent getDuoBattleConfigContent() {
            return this.duoBattleConfigContent;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.ISettingContent
        public GuestBattleConfigContent getGuestBattleConfigContent() {
            return this.guestBattleConfigContent;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.ISettingContent
        public C2597109zq getGuestLinkContent() {
            return this.guestLinkContent;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.ISettingContent
        public KTVComponentContent getKtvComponentContent() {
            return this.ktvComponentContent;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.ISettingContent
        public LinkmicInitInfoContent getLinkmicInitInfoContent() {
            return this.linkmicInitInfoContent;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.ISettingContent
        public NormalPaidLinkmicAddPriceContent getNormalPaidLinkmicAddPriceContent() {
            return this.normalPaidLinkmicAddPriceContent;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.ISettingContent
        public NormalPaidLinkmicDescContent getNormalPaidLinkmicDescContent() {
            return this.normalPaidLinkmicDescContent;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.ISettingContent
        public NormalPaidLinkmicSettingContent getNormalPaidLinkmicSettingContent() {
            return this.normalPaidLinkmicSettingContent;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.ISettingContent
        public RoomBattleSettingContent getRoomBattleSettingContent() {
            return this.roomBattleSettingContent;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.ISettingContent
        public SelfDisciplineInfo getSelfDisciplineInfo() {
            return this.selfDisciplineInfo;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.ISettingContent
        public TeamFightConfigContent getTeamFightConfigContent() {
            return this.teamFightConfigContent;
        }

        public SettingContent() {
            super(ISettingContent.class);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.model.ILinkmicSetting
    public SettingContent getContent() {
        return this.content;
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.model.ILinkmicSetting
    public int getKey() {
        return this.key;
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.model.ILinkmicSetting
    public int getValue() {
        return this.value;
    }

    public LinkmicSetting() {
        super(ILinkmicSetting.class);
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.model.ILinkmicSetting
    public boolean isOpen() {
        int i = this.value;
        if (i == 0 || i == 1) {
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{key=");
        sb.append(this.key);
        sb.append(", value=");
        sb.append(this.value);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
