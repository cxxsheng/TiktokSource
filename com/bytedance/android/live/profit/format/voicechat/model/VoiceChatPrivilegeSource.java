package com.bytedance.android.live.profit.format.voicechat.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class VoiceChatPrivilegeSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VoiceChatPrivilegeSource[] $VALUES;
    public static final VoiceChatPrivilegeSource GIFT;
    public static final VoiceChatPrivilegeSource VIP;
    public final long type;

    public static EnumEntries<VoiceChatPrivilegeSource> getEntries() {
        return $ENTRIES;
    }

    public final long getType() {
        return this.type;
    }

    public static VoiceChatPrivilegeSource[] values() {
        return (VoiceChatPrivilegeSource[]) $VALUES.clone();
    }

    static {
        VoiceChatPrivilegeSource voiceChatPrivilegeSource = new VoiceChatPrivilegeSource("GIFT", 0, 1L);
        GIFT = voiceChatPrivilegeSource;
        VoiceChatPrivilegeSource voiceChatPrivilegeSource2 = new VoiceChatPrivilegeSource("VIP", 1, 2L);
        VIP = voiceChatPrivilegeSource2;
        VoiceChatPrivilegeSource[] voiceChatPrivilegeSourceArr = {voiceChatPrivilegeSource, voiceChatPrivilegeSource2};
        $VALUES = voiceChatPrivilegeSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(voiceChatPrivilegeSourceArr);
    }

    public static VoiceChatPrivilegeSource valueOf(String str) {
        return (VoiceChatPrivilegeSource) Enum.valueOf(VoiceChatPrivilegeSource.class, str);
    }

    public VoiceChatPrivilegeSource(String str, int i, long j) {
        this.type = j;
    }
}
