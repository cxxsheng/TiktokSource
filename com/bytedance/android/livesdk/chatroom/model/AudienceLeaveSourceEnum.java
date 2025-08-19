package com.bytedance.android.livesdk.chatroom.model;

import X.C0BK7;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class AudienceLeaveSourceEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AudienceLeaveSourceEnum[] $VALUES;
    public static final AudienceLeaveSourceEnum AudienceLeave_Kick_Out;
    public static final AudienceLeaveSourceEnum AudienceLeave_Leave;
    public static final AudienceLeaveSourceEnum AudienceLeave_Sys_Kick_Out;
    public static final AudienceLeaveSourceEnum AudienceLeave_Unknown;
    public static final C0BK7 Companion;
    public final int value;

    public static EnumEntries<AudienceLeaveSourceEnum> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AudienceLeaveSourceEnum[] values() {
        return (AudienceLeaveSourceEnum[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0BK7] */
    static {
        AudienceLeaveSourceEnum audienceLeaveSourceEnum = new AudienceLeaveSourceEnum("AudienceLeave_Unknown", 0, 0);
        AudienceLeave_Unknown = audienceLeaveSourceEnum;
        AudienceLeaveSourceEnum audienceLeaveSourceEnum2 = new AudienceLeaveSourceEnum("AudienceLeave_Leave", 1, 1);
        AudienceLeave_Leave = audienceLeaveSourceEnum2;
        AudienceLeaveSourceEnum audienceLeaveSourceEnum3 = new AudienceLeaveSourceEnum("AudienceLeave_Kick_Out", 2, 2);
        AudienceLeave_Kick_Out = audienceLeaveSourceEnum3;
        AudienceLeaveSourceEnum audienceLeaveSourceEnum4 = new AudienceLeaveSourceEnum("AudienceLeave_Sys_Kick_Out", 3, 3);
        AudienceLeave_Sys_Kick_Out = audienceLeaveSourceEnum4;
        AudienceLeaveSourceEnum[] audienceLeaveSourceEnumArr = {audienceLeaveSourceEnum, audienceLeaveSourceEnum2, audienceLeaveSourceEnum3, audienceLeaveSourceEnum4};
        $VALUES = audienceLeaveSourceEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(audienceLeaveSourceEnumArr);
        Companion = new Object() { // from class: X.0BK7
        };
    }

    public static AudienceLeaveSourceEnum valueOf(String str) {
        return (AudienceLeaveSourceEnum) Enum.valueOf(AudienceLeaveSourceEnum.class, str);
    }

    public AudienceLeaveSourceEnum(String str, int i, int i2) {
        this.value = i2;
    }
}
