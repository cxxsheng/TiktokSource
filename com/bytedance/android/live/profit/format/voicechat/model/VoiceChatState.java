package com.bytedance.android.live.profit.format.voicechat.model;

import X.C834370WhU;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class VoiceChatState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VoiceChatState[] $VALUES;
    public static final VoiceChatState CONNECTING;
    public static final C834370WhU Companion;
    public static final VoiceChatState LISTENING;
    public static final VoiceChatState SPEAKING;
    public static final VoiceChatState THINKING;
    public static final VoiceChatState TIME_UP;
    public static final VoiceChatState UNKNOWN;
    public static final VoiceChatState WAITING;
    public final String state;

    public static EnumEntries<VoiceChatState> getEntries() {
        return $ENTRIES;
    }

    public final String getState() {
        return this.state;
    }

    public static VoiceChatState[] values() {
        return (VoiceChatState[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0WhU] */
    static {
        VoiceChatState voiceChatState = new VoiceChatState("CONNECTING", 0, "connecting");
        CONNECTING = voiceChatState;
        VoiceChatState voiceChatState2 = new VoiceChatState("WAITING", 1, "waiting");
        WAITING = voiceChatState2;
        VoiceChatState voiceChatState3 = new VoiceChatState("LISTENING", 2, "listening");
        LISTENING = voiceChatState3;
        VoiceChatState voiceChatState4 = new VoiceChatState("THINKING", 3, "thinking");
        THINKING = voiceChatState4;
        VoiceChatState voiceChatState5 = new VoiceChatState("SPEAKING", 4, "speaking");
        SPEAKING = voiceChatState5;
        VoiceChatState voiceChatState6 = new VoiceChatState("TIME_UP", 5, "time_up");
        TIME_UP = voiceChatState6;
        VoiceChatState voiceChatState7 = new VoiceChatState("UNKNOWN", 6, "unknown");
        UNKNOWN = voiceChatState7;
        VoiceChatState[] voiceChatStateArr = {voiceChatState, voiceChatState2, voiceChatState3, voiceChatState4, voiceChatState5, voiceChatState6, voiceChatState7};
        $VALUES = voiceChatStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(voiceChatStateArr);
        Companion = new Object() { // from class: X.0WhU
        };
    }

    public static VoiceChatState valueOf(String str) {
        return (VoiceChatState) Enum.valueOf(VoiceChatState.class, str);
    }

    public VoiceChatState(String str, int i, String str2) {
        this.state = str2;
    }
}
