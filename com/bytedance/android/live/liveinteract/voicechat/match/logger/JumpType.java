package com.bytedance.android.live.liveinteract.voicechat.match.logger;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class JumpType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ JumpType[] $VALUES;
    public static final JumpType CLICK;
    public static final JumpType WAITING_TIMEOUT;
    public final String value;

    public static EnumEntries<JumpType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static JumpType[] values() {
        return (JumpType[]) $VALUES.clone();
    }

    static {
        JumpType jumpType = new JumpType("CLICK", 0, "click");
        CLICK = jumpType;
        JumpType jumpType2 = new JumpType("WAITING_TIMEOUT", 1, "waiting_timeout");
        WAITING_TIMEOUT = jumpType2;
        JumpType[] jumpTypeArr = {jumpType, jumpType2};
        $VALUES = jumpTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(jumpTypeArr);
    }

    public static JumpType valueOf(String str) {
        return (JumpType) Enum.valueOf(JumpType.class, str);
    }

    public JumpType(String str, int i, String str2) {
        this.value = str2;
    }
}
