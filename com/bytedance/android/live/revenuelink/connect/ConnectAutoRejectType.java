package com.bytedance.android.live.revenuelink.connect;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes39.dex */
public final class ConnectAutoRejectType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ConnectAutoRejectType[] $VALUES;
    public static final ConnectAutoRejectType CHANNEL_ID_SAME;
    public static final ConnectAutoRejectType ERROR_IN_MESSAGE;
    public static final ConnectAutoRejectType ERROR_IN_SYSTEM;
    public static final ConnectAutoRejectType IS_LINK_WITH_AUDIENCE;
    public static final ConnectAutoRejectType IS_PLAYING_GAME;
    public static final ConnectAutoRejectType LINKING_NOT_MULTI_INVITE;
    public static final ConnectAutoRejectType MODE_IN_ROOM_AUDIO_INTERACT;
    public static final ConnectAutoRejectType MODE_VIDEO_TALK;
    public static final ConnectAutoRejectType MOSAIC_STATUS;
    public static final ConnectAutoRejectType MULTI_INVITE_LINK_ANCHOR_CNT;
    public static final ConnectAutoRejectType MULTI_INVITE_NOT_LINKING;
    public static final ConnectAutoRejectType MULTI_INVITE_PK_WITH_AUDIENCE;
    public static final ConnectAutoRejectType PK_NOTIFYING;
    public static final ConnectAutoRejectType PRECISION_MATCHING;
    public static final ConnectAutoRejectType REJECT_IN_APPLYING;
    public static final ConnectAutoRejectType REJECT_IN_BE_INVITING;
    public static final ConnectAutoRejectType REJECT_IN_INVITING;
    public static final ConnectAutoRejectType REJECT_IN_MATCHING_INVITE;
    public final String type;

    public static EnumEntries<ConnectAutoRejectType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static ConnectAutoRejectType[] values() {
        return (ConnectAutoRejectType[]) $VALUES.clone();
    }

    static {
        ConnectAutoRejectType connectAutoRejectType = new ConnectAutoRejectType("ERROR_IN_MESSAGE", 0, "error_in_message");
        ERROR_IN_MESSAGE = connectAutoRejectType;
        ConnectAutoRejectType connectAutoRejectType2 = new ConnectAutoRejectType("ERROR_IN_SYSTEM", 1, "error_in_system");
        ERROR_IN_SYSTEM = connectAutoRejectType2;
        ConnectAutoRejectType connectAutoRejectType3 = new ConnectAutoRejectType("MOSAIC_STATUS", 2, "mosaic_status");
        MOSAIC_STATUS = connectAutoRejectType3;
        ConnectAutoRejectType connectAutoRejectType4 = new ConnectAutoRejectType("IS_PLAYING_GAME", 3, "isPlayingGame");
        IS_PLAYING_GAME = connectAutoRejectType4;
        ConnectAutoRejectType connectAutoRejectType5 = new ConnectAutoRejectType("MODE_VIDEO_TALK", 4, "mode_video_talk");
        MODE_VIDEO_TALK = connectAutoRejectType5;
        ConnectAutoRejectType connectAutoRejectType6 = new ConnectAutoRejectType("MODE_IN_ROOM_AUDIO_INTERACT", 5, "mode_in_room_audio_interact");
        MODE_IN_ROOM_AUDIO_INTERACT = connectAutoRejectType6;
        ConnectAutoRejectType connectAutoRejectType7 = new ConnectAutoRejectType("IS_LINK_WITH_AUDIENCE", 6, "is_link_with_audience");
        IS_LINK_WITH_AUDIENCE = connectAutoRejectType7;
        ConnectAutoRejectType connectAutoRejectType8 = new ConnectAutoRejectType("PRECISION_MATCHING", 7, "precision_match");
        PRECISION_MATCHING = connectAutoRejectType8;
        ConnectAutoRejectType connectAutoRejectType9 = new ConnectAutoRejectType("PK_NOTIFYING", 8, "pk_notifying");
        PK_NOTIFYING = connectAutoRejectType9;
        ConnectAutoRejectType connectAutoRejectType10 = new ConnectAutoRejectType("REJECT_IN_INVITING", 9, "reject_in_inviting");
        REJECT_IN_INVITING = connectAutoRejectType10;
        ConnectAutoRejectType connectAutoRejectType11 = new ConnectAutoRejectType("REJECT_IN_BE_INVITING", 10, "reject_in_be_inviting");
        REJECT_IN_BE_INVITING = connectAutoRejectType11;
        ConnectAutoRejectType connectAutoRejectType12 = new ConnectAutoRejectType("REJECT_IN_APPLYING", 11, "reject_in_applying");
        REJECT_IN_APPLYING = connectAutoRejectType12;
        ConnectAutoRejectType connectAutoRejectType13 = new ConnectAutoRejectType("LINKING_NOT_MULTI_INVITE", 12, "linking_not_multi_invite");
        LINKING_NOT_MULTI_INVITE = connectAutoRejectType13;
        ConnectAutoRejectType connectAutoRejectType14 = new ConnectAutoRejectType("CHANNEL_ID_SAME", 13, "channel_id_same");
        CHANNEL_ID_SAME = connectAutoRejectType14;
        ConnectAutoRejectType connectAutoRejectType15 = new ConnectAutoRejectType("MULTI_INVITE_NOT_LINKING", 14, "multi_invite_not_linking");
        MULTI_INVITE_NOT_LINKING = connectAutoRejectType15;
        ConnectAutoRejectType connectAutoRejectType16 = new ConnectAutoRejectType("MULTI_INVITE_PK_WITH_AUDIENCE", 15, "multi_invite_pk_with_audience");
        MULTI_INVITE_PK_WITH_AUDIENCE = connectAutoRejectType16;
        ConnectAutoRejectType connectAutoRejectType17 = new ConnectAutoRejectType("MULTI_INVITE_LINK_ANCHOR_CNT", 16, "multi_invite_link_anchor_cnt");
        MULTI_INVITE_LINK_ANCHOR_CNT = connectAutoRejectType17;
        ConnectAutoRejectType connectAutoRejectType18 = new ConnectAutoRejectType("REJECT_IN_MATCHING_INVITE", 17, "reject_in_match_invite");
        REJECT_IN_MATCHING_INVITE = connectAutoRejectType18;
        ConnectAutoRejectType[] connectAutoRejectTypeArr = {connectAutoRejectType, connectAutoRejectType2, connectAutoRejectType3, connectAutoRejectType4, connectAutoRejectType5, connectAutoRejectType6, connectAutoRejectType7, connectAutoRejectType8, connectAutoRejectType9, connectAutoRejectType10, connectAutoRejectType11, connectAutoRejectType12, connectAutoRejectType13, connectAutoRejectType14, connectAutoRejectType15, connectAutoRejectType16, connectAutoRejectType17, connectAutoRejectType18};
        $VALUES = connectAutoRejectTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(connectAutoRejectTypeArr);
    }

    public static ConnectAutoRejectType valueOf(String str) {
        return (ConnectAutoRejectType) Enum.valueOf(ConnectAutoRejectType.class, str);
    }

    public ConnectAutoRejectType(String str, int i, String str2) {
        this.type = str2;
    }
}
