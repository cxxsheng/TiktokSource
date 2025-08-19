package com.bytedance.android.live.liveinteract.plantform.dynamicframe.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class AudioChatStageUpdateType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AudioChatStageUpdateType[] $VALUES;
    public static final AudioChatStageUpdateType AUDIO_STAGE_UPDATE_SEAT_LOCATION;
    public static final AudioChatStageUpdateType STAGE_IS_INSERT;
    public static final AudioChatStageUpdateType UNKNOWN;

    public static EnumEntries<AudioChatStageUpdateType> getEntries() {
        return $ENTRIES;
    }

    public static AudioChatStageUpdateType[] values() {
        return (AudioChatStageUpdateType[]) $VALUES.clone();
    }

    static {
        AudioChatStageUpdateType audioChatStageUpdateType = new AudioChatStageUpdateType("UNKNOWN", 0);
        UNKNOWN = audioChatStageUpdateType;
        AudioChatStageUpdateType audioChatStageUpdateType2 = new AudioChatStageUpdateType("AUDIO_STAGE_UPDATE_SEAT_LOCATION", 1);
        AUDIO_STAGE_UPDATE_SEAT_LOCATION = audioChatStageUpdateType2;
        AudioChatStageUpdateType audioChatStageUpdateType3 = new AudioChatStageUpdateType("STAGE_IS_INSERT", 2);
        STAGE_IS_INSERT = audioChatStageUpdateType3;
        AudioChatStageUpdateType[] audioChatStageUpdateTypeArr = {audioChatStageUpdateType, audioChatStageUpdateType2, audioChatStageUpdateType3};
        $VALUES = audioChatStageUpdateTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(audioChatStageUpdateTypeArr);
    }

    public static AudioChatStageUpdateType valueOf(String str) {
        return (AudioChatStageUpdateType) Enum.valueOf(AudioChatStageUpdateType.class, str);
    }

    public AudioChatStageUpdateType(String str, int i) {
    }
}
