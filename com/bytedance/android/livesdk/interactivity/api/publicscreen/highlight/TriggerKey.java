package com.bytedance.android.livesdk.interactivity.api.publicscreen.highlight;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class TriggerKey {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TriggerKey[] $VALUES;
    public static final TriggerKey TopicWithoutClickThenDismiss;
    public final long id = 1;

    public static EnumEntries<TriggerKey> getEntries() {
        return $ENTRIES;
    }

    public final long getId() {
        return this.id;
    }

    public static TriggerKey[] values() {
        return (TriggerKey[]) $VALUES.clone();
    }

    static {
        TriggerKey triggerKey = new TriggerKey();
        TopicWithoutClickThenDismiss = triggerKey;
        TriggerKey[] triggerKeyArr = {triggerKey};
        $VALUES = triggerKeyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(triggerKeyArr);
    }

    public static TriggerKey valueOf(String str) {
        return (TriggerKey) Enum.valueOf(TriggerKey.class, str);
    }
}
