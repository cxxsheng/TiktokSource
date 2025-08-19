package com.bytedance.android.live.broadcast.api.stable;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class AnchorStrategy {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AnchorStrategy[] $VALUES;
    public static final AnchorStrategy StableMode;
    public final String key = "android_anchor_stable_mode";

    public static EnumEntries<AnchorStrategy> getEntries() {
        return $ENTRIES;
    }

    public final String getKey() {
        return this.key;
    }

    public static AnchorStrategy[] values() {
        return (AnchorStrategy[]) $VALUES.clone();
    }

    static {
        AnchorStrategy anchorStrategy = new AnchorStrategy();
        StableMode = anchorStrategy;
        AnchorStrategy[] anchorStrategyArr = {anchorStrategy};
        $VALUES = anchorStrategyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(anchorStrategyArr);
    }

    public static AnchorStrategy valueOf(String str) {
        return (AnchorStrategy) Enum.valueOf(AnchorStrategy.class, str);
    }
}
