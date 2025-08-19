package com.bytedance.android.live.liveinteract.voicechat.stage;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class AudioChatStageEventType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AudioChatStageEventType[] $VALUES;
    public static final AudioChatStageEventType STAGE_UPDATE_POSITION;
    public static final AudioChatStageEventType UNKNOWN;

    public static EnumEntries<AudioChatStageEventType> getEntries() {
        return $ENTRIES;
    }

    public static AudioChatStageEventType[] values() {
        return (AudioChatStageEventType[]) $VALUES.clone();
    }

    static {
        AudioChatStageEventType audioChatStageEventType = new AudioChatStageEventType("UNKNOWN", 0);
        UNKNOWN = audioChatStageEventType;
        AudioChatStageEventType audioChatStageEventType2 = new AudioChatStageEventType("STAGE_UPDATE_POSITION", 1);
        STAGE_UPDATE_POSITION = audioChatStageEventType2;
        AudioChatStageEventType[] audioChatStageEventTypeArr = {audioChatStageEventType, audioChatStageEventType2};
        $VALUES = audioChatStageEventTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(audioChatStageEventTypeArr);
    }

    public static AudioChatStageEventType valueOf(String str) {
        return (AudioChatStageEventType) Enum.valueOf(AudioChatStageEventType.class, str);
    }

    public AudioChatStageEventType(String str, int i) {
    }
}
