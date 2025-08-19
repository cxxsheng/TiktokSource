package com.bytedance.android.live.profit.format.voicechat.trace;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes39.dex */
public final class VoiceChatTraceStep {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VoiceChatTraceStep[] $VALUES;
    public static final VoiceChatTraceStep BOOT_CONFIG;
    public static final VoiceChatTraceStep CHAT_CLOSE;
    public static final VoiceChatTraceStep CHAT_CLOSE_REQ;
    public static final VoiceChatTraceStep CHAT_START_REQ;
    public static final VoiceChatTraceStep CLICK_START;
    public static final VoiceChatTraceStep FIRST_FRAME;
    public static final VoiceChatTraceStep GIFT_ANIM_END;
    public static final VoiceChatTraceStep GIFT_ANIM_START;
    public static final VoiceChatTraceStep JOIN_ROOM;
    public static final VoiceChatTraceStep SEND_GIFT;
    public final String step;

    public static EnumEntries<VoiceChatTraceStep> getEntries() {
        return $ENTRIES;
    }

    public final String getStep() {
        return this.step;
    }

    public static VoiceChatTraceStep[] values() {
        return (VoiceChatTraceStep[]) $VALUES.clone();
    }

    static {
        VoiceChatTraceStep voiceChatTraceStep = new VoiceChatTraceStep("BOOT_CONFIG", 0, "boot_config");
        BOOT_CONFIG = voiceChatTraceStep;
        VoiceChatTraceStep voiceChatTraceStep2 = new VoiceChatTraceStep("CHAT_START_REQ", 1, "chat_start_req");
        CHAT_START_REQ = voiceChatTraceStep2;
        VoiceChatTraceStep voiceChatTraceStep3 = new VoiceChatTraceStep("CHAT_CLOSE_REQ", 2, "chat_close_req");
        CHAT_CLOSE_REQ = voiceChatTraceStep3;
        VoiceChatTraceStep voiceChatTraceStep4 = new VoiceChatTraceStep("SEND_GIFT", 3, "send_gift");
        SEND_GIFT = voiceChatTraceStep4;
        VoiceChatTraceStep voiceChatTraceStep5 = new VoiceChatTraceStep("CLICK_START", 4, "click");
        CLICK_START = voiceChatTraceStep5;
        VoiceChatTraceStep voiceChatTraceStep6 = new VoiceChatTraceStep("CHAT_CLOSE", 5, "chat_close");
        CHAT_CLOSE = voiceChatTraceStep6;
        VoiceChatTraceStep voiceChatTraceStep7 = new VoiceChatTraceStep("GIFT_ANIM_START", 6, "animation_start");
        GIFT_ANIM_START = voiceChatTraceStep7;
        VoiceChatTraceStep voiceChatTraceStep8 = new VoiceChatTraceStep("GIFT_ANIM_END", 7, "animation_end");
        GIFT_ANIM_END = voiceChatTraceStep8;
        VoiceChatTraceStep voiceChatTraceStep9 = new VoiceChatTraceStep("JOIN_ROOM", 8, "join_room");
        JOIN_ROOM = voiceChatTraceStep9;
        VoiceChatTraceStep voiceChatTraceStep10 = new VoiceChatTraceStep("FIRST_FRAME", 9, "first_frame");
        FIRST_FRAME = voiceChatTraceStep10;
        VoiceChatTraceStep[] voiceChatTraceStepArr = {voiceChatTraceStep, voiceChatTraceStep2, voiceChatTraceStep3, voiceChatTraceStep4, voiceChatTraceStep5, voiceChatTraceStep6, voiceChatTraceStep7, voiceChatTraceStep8, voiceChatTraceStep9, voiceChatTraceStep10};
        $VALUES = voiceChatTraceStepArr;
        $ENTRIES = EnumEntriesKt.enumEntries(voiceChatTraceStepArr);
    }

    public static VoiceChatTraceStep valueOf(String str) {
        return (VoiceChatTraceStep) Enum.valueOf(VoiceChatTraceStep.class, str);
    }

    public VoiceChatTraceStep(String str, int i, String str2) {
        this.step = str2;
    }
}
