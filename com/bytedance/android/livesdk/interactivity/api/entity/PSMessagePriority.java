package com.bytedance.android.livesdk.interactivity.api.entity;

import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class PSMessagePriority {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PSMessagePriority[] $VALUES;
    public static final PSMessagePriority HIGH;
    public static final PSMessagePriority LOW;
    public static final PSMessagePriority NORMAL;
    public final String priority;

    public static EnumEntries<PSMessagePriority> getEntries() {
        return $ENTRIES;
    }

    public final String getPriority() {
        return this.priority;
    }

    public static PSMessagePriority[] values() {
        return (PSMessagePriority[]) $VALUES.clone();
    }

    static {
        PSMessagePriority pSMessagePriority = new PSMessagePriority("HIGH", 0, "high");
        HIGH = pSMessagePriority;
        PSMessagePriority pSMessagePriority2 = new PSMessagePriority("NORMAL", 1, LiveAudienceAvatarConfig.DEFAULT);
        NORMAL = pSMessagePriority2;
        PSMessagePriority pSMessagePriority3 = new PSMessagePriority("LOW", 2, "low");
        LOW = pSMessagePriority3;
        PSMessagePriority[] pSMessagePriorityArr = {pSMessagePriority, pSMessagePriority2, pSMessagePriority3};
        $VALUES = pSMessagePriorityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pSMessagePriorityArr);
    }

    public static PSMessagePriority valueOf(String str) {
        return (PSMessagePriority) Enum.valueOf(PSMessagePriority.class, str);
    }

    public PSMessagePriority(String str, int i, String str2) {
        this.priority = str2;
    }
}
