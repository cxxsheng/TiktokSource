package com.bytedance.android.livesdk.interactivity.comment.newinput.framework;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class InputSectionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InputSectionType[] $VALUES;
    public static final InputSectionType AUDIO;
    public static final InputSectionType AUDIO2TEXT;
    public static final InputSectionType AUDIO_COMPOSE;
    public static final InputSectionType CHARGE;
    public static final InputSectionType CONTENT;
    public static final InputSectionType CONTROL_LANDSCAPE;
    public static final InputSectionType CONTROL_PORTRAIT;
    public static final InputSectionType DANMAKU;
    public static final InputSectionType EMOJI;
    public static final InputSectionType EMPTY;
    public static final InputSectionType FREQUENT_CHAT;
    public static final InputSectionType INTERACTIVITY_SHARE;
    public static final InputSectionType KEYBOARD;
    public static final InputSectionType MARK_HIGHLIGHT;
    public static final InputSectionType MENTION;
    public static final InputSectionType NONE;
    public static final InputSectionType OGC_FIXED_INPUT;
    public static final InputSectionType QUICK_COMMENT;
    public static final InputSectionType SECRET_CHAT;
    public static final InputSectionType SEND_PORTRAIT;
    public static final InputSectionType SHADOW;
    public static final InputSectionType VIDEO;
    public static final InputSectionType WORD_ASSOCIATE;
    public final String typeName;

    public static EnumEntries<InputSectionType> getEntries() {
        return $ENTRIES;
    }

    public final String getTypeName() {
        return this.typeName;
    }

    public static InputSectionType[] values() {
        return (InputSectionType[]) $VALUES.clone();
    }

    static {
        InputSectionType inputSectionType = new InputSectionType("NONE", 0, "none");
        NONE = inputSectionType;
        InputSectionType inputSectionType2 = new InputSectionType("EMPTY", 1, "empty");
        EMPTY = inputSectionType2;
        InputSectionType inputSectionType3 = new InputSectionType("SHADOW", 2, "shadow");
        SHADOW = inputSectionType3;
        InputSectionType inputSectionType4 = new InputSectionType("WORD_ASSOCIATE", 3, "word_associate");
        WORD_ASSOCIATE = inputSectionType4;
        InputSectionType inputSectionType5 = new InputSectionType("MENTION", 4, "mention");
        MENTION = inputSectionType5;
        InputSectionType inputSectionType6 = new InputSectionType("CHARGE", 5, "charge");
        CHARGE = inputSectionType6;
        InputSectionType inputSectionType7 = new InputSectionType("CONTENT", 6, MiPushMessage.KEY_CONTENT);
        CONTENT = inputSectionType7;
        InputSectionType inputSectionType8 = new InputSectionType("CONTROL_LANDSCAPE", 7, "control_landscape");
        CONTROL_LANDSCAPE = inputSectionType8;
        InputSectionType inputSectionType9 = new InputSectionType("CONTROL_PORTRAIT", 8, "control_portrait");
        CONTROL_PORTRAIT = inputSectionType9;
        InputSectionType inputSectionType10 = new InputSectionType("KEYBOARD", 9, "keyboard");
        KEYBOARD = inputSectionType10;
        InputSectionType inputSectionType11 = new InputSectionType("EMOJI", 10, "emoji");
        EMOJI = inputSectionType11;
        InputSectionType inputSectionType12 = new InputSectionType("QUICK_COMMENT", 11, "quick_comment");
        QUICK_COMMENT = inputSectionType12;
        InputSectionType inputSectionType13 = new InputSectionType("DANMAKU", 12, "screen_chat");
        DANMAKU = inputSectionType13;
        InputSectionType inputSectionType14 = new InputSectionType("AUDIO", 13, "audio");
        AUDIO = inputSectionType14;
        InputSectionType inputSectionType15 = new InputSectionType("AUDIO2TEXT", 14, "audio_to_text");
        AUDIO2TEXT = inputSectionType15;
        InputSectionType inputSectionType16 = new InputSectionType("AUDIO_COMPOSE", 15, "audio_compose");
        AUDIO_COMPOSE = inputSectionType16;
        InputSectionType inputSectionType17 = new InputSectionType("SEND_PORTRAIT", 16, "send_portrait");
        SEND_PORTRAIT = inputSectionType17;
        InputSectionType inputSectionType18 = new InputSectionType("VIDEO", 17, UGCMonitor.TYPE_VIDEO);
        VIDEO = inputSectionType18;
        InputSectionType inputSectionType19 = new InputSectionType("INTERACTIVITY_SHARE", 18, "interactivity_share");
        INTERACTIVITY_SHARE = inputSectionType19;
        InputSectionType inputSectionType20 = new InputSectionType("OGC_FIXED_INPUT", 19, "ogc_fixed_comment");
        OGC_FIXED_INPUT = inputSectionType20;
        InputSectionType inputSectionType21 = new InputSectionType("FREQUENT_CHAT", 20, "frequent_comment");
        FREQUENT_CHAT = inputSectionType21;
        InputSectionType inputSectionType22 = new InputSectionType("SECRET_CHAT", 21, "secret_chat");
        SECRET_CHAT = inputSectionType22;
        InputSectionType inputSectionType23 = new InputSectionType("MARK_HIGHLIGHT", 22, "mark_highlight");
        MARK_HIGHLIGHT = inputSectionType23;
        InputSectionType[] inputSectionTypeArr = {inputSectionType, inputSectionType2, inputSectionType3, inputSectionType4, inputSectionType5, inputSectionType6, inputSectionType7, inputSectionType8, inputSectionType9, inputSectionType10, inputSectionType11, inputSectionType12, inputSectionType13, inputSectionType14, inputSectionType15, inputSectionType16, inputSectionType17, inputSectionType18, inputSectionType19, inputSectionType20, inputSectionType21, inputSectionType22, inputSectionType23};
        $VALUES = inputSectionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(inputSectionTypeArr);
    }

    public static InputSectionType valueOf(String str) {
        return (InputSectionType) Enum.valueOf(InputSectionType.class, str);
    }

    public InputSectionType(String str, int i, String str2) {
        this.typeName = str2;
    }
}
