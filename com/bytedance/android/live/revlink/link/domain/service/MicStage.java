package com.bytedance.android.live.revlink.link.domain.service;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class MicStage {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MicStage[] $VALUES;
    public static final MicStage Idle;
    public static final MicStage NewCreated;
    public static final MicStage Reuse;

    public static EnumEntries<MicStage> getEntries() {
        return $ENTRIES;
    }

    public static MicStage[] values() {
        return (MicStage[]) $VALUES.clone();
    }

    static {
        MicStage micStage = new MicStage("Idle", 0);
        Idle = micStage;
        MicStage micStage2 = new MicStage("Reuse", 1);
        Reuse = micStage2;
        MicStage micStage3 = new MicStage("NewCreated", 2);
        NewCreated = micStage3;
        MicStage[] micStageArr = {micStage, micStage2, micStage3};
        $VALUES = micStageArr;
        $ENTRIES = EnumEntriesKt.enumEntries(micStageArr);
    }

    public static MicStage valueOf(String str) {
        return (MicStage) Enum.valueOf(MicStage.class, str);
    }

    public MicStage(String str, int i) {
    }
}
