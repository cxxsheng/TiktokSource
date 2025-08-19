package com.bytedance.android.livesdk.interactivity.comment.newinput.framework;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class InputFunctionEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InputFunctionEnum[] $VALUES;
    public static final InputFunctionEnum ChatInputCarrier_AI;
    public static final InputFunctionEnum ChatInputCarrier_Audio;
    public static final InputFunctionEnum ChatInputCarrier_CustomerService;
    public static final InputFunctionEnum ChatInputCarrier_Emoji;
    public static final InputFunctionEnum ChatInputCarrier_FastChat;
    public static final InputFunctionEnum ChatInputCarrier_Fold;
    public static final InputFunctionEnum ChatInputCarrier_Highlight;
    public static final InputFunctionEnum ChatInputCarrier_Mention;
    public static final InputFunctionEnum ChatInputCarrier_Share;
    public static final InputFunctionEnum ChatInputCarrier_UnKnown;
    public static final InputFunctionEnum ChatInputCarrier_Video;
    public String a11y;
    public String logValue;
    public final int mark;
    public long priority;
    public InputFunctionType type;

    public static EnumEntries<InputFunctionEnum> getEntries() {
        return $ENTRIES;
    }

    public final String getA11y() {
        return this.a11y;
    }

    public final String getLogValue() {
        return this.logValue;
    }

    public final int getMark() {
        return this.mark;
    }

    public final long getPriority() {
        return this.priority;
    }

    public final InputFunctionType getType() {
        return this.type;
    }

    public static InputFunctionEnum[] values() {
        return (InputFunctionEnum[]) $VALUES.clone();
    }

    static {
        InputFunctionType inputFunctionType = InputFunctionType.Common;
        InputFunctionEnum inputFunctionEnum = new InputFunctionEnum("ChatInputCarrier_UnKnown", 0, 0, 0L, inputFunctionType, "unknown", "未知");
        ChatInputCarrier_UnKnown = inputFunctionEnum;
        InputFunctionEnum inputFunctionEnum2 = new InputFunctionEnum("ChatInputCarrier_Fold", 1, 10000, 100000L, InputFunctionType.Function, "fold", "展开");
        ChatInputCarrier_Fold = inputFunctionEnum2;
        InputFunctionEnum inputFunctionEnum3 = new InputFunctionEnum("ChatInputCarrier_Emoji", 2, 1, 600L, inputFunctionType, "emoji", "表情");
        ChatInputCarrier_Emoji = inputFunctionEnum3;
        InputFunctionEnum inputFunctionEnum4 = new InputFunctionEnum("ChatInputCarrier_Audio", 3, 2, 500L, inputFunctionType, "audio", "语音功能");
        ChatInputCarrier_Audio = inputFunctionEnum4;
        InputFunctionEnum inputFunctionEnum5 = new InputFunctionEnum("ChatInputCarrier_Share", 4, 3, 400L, inputFunctionType, "collection", "互动分享");
        ChatInputCarrier_Share = inputFunctionEnum5;
        InputFunctionEnum inputFunctionEnum6 = new InputFunctionEnum("ChatInputCarrier_Video", 5, 4, 300L, inputFunctionType, "video_share", "视频");
        ChatInputCarrier_Video = inputFunctionEnum6;
        InputFunctionType inputFunctionType2 = InputFunctionType.Special;
        InputFunctionEnum inputFunctionEnum7 = new InputFunctionEnum("ChatInputCarrier_FastChat", 6, 5, 200L, inputFunctionType2, "common_comment", "快捷评论");
        ChatInputCarrier_FastChat = inputFunctionEnum7;
        InputFunctionEnum inputFunctionEnum8 = new InputFunctionEnum("ChatInputCarrier_CustomerService", 7, 6, 100L, inputFunctionType2, "custom_service", "客服");
        ChatInputCarrier_CustomerService = inputFunctionEnum8;
        InputFunctionEnum inputFunctionEnum9 = new InputFunctionEnum("ChatInputCarrier_AI", 8, 7, 250L, inputFunctionType2, "ai_qa", "AI互动入口");
        ChatInputCarrier_AI = inputFunctionEnum9;
        InputFunctionEnum inputFunctionEnum10 = new InputFunctionEnum("ChatInputCarrier_Mention", 9, 8, 700L, inputFunctionType, "mention", "At他人");
        ChatInputCarrier_Mention = inputFunctionEnum10;
        InputFunctionEnum inputFunctionEnum11 = new InputFunctionEnum("ChatInputCarrier_Highlight", 10, 9, 300L, inputFunctionType2, "comment_highlight", "标记高光");
        ChatInputCarrier_Highlight = inputFunctionEnum11;
        InputFunctionEnum[] inputFunctionEnumArr = {inputFunctionEnum, inputFunctionEnum2, inputFunctionEnum3, inputFunctionEnum4, inputFunctionEnum5, inputFunctionEnum6, inputFunctionEnum7, inputFunctionEnum8, inputFunctionEnum9, inputFunctionEnum10, inputFunctionEnum11};
        $VALUES = inputFunctionEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(inputFunctionEnumArr);
    }

    public final void setPriority(long j) {
        this.priority = j;
    }

    public final void setA11y(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.a11y = str;
    }

    public final void setLogValue(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.logValue = str;
    }

    public final void setType(InputFunctionType inputFunctionType) {
        Intrinsics.checkNotNullParameter(inputFunctionType, "<set-?>");
        this.type = inputFunctionType;
    }

    public static InputFunctionEnum valueOf(String str) {
        return (InputFunctionEnum) Enum.valueOf(InputFunctionEnum.class, str);
    }

    public InputFunctionEnum(String str, int i, int i2, long j, InputFunctionType inputFunctionType, String str2, String str3) {
        this.mark = i2;
        this.priority = j;
        this.type = inputFunctionType;
        this.logValue = str2;
        this.a11y = str3;
    }
}
