package com.bytedance.android.live.revlink.link.domain.anchorimpl;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class LiveDialogButtonKey {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveDialogButtonKey[] $VALUES;
    public static final LiveDialogButtonKey HORIZONTAL_1;
    public static final LiveDialogButtonKey HORIZONTAL_2;
    public static final LiveDialogButtonKey VERTICAL_1;
    public static final LiveDialogButtonKey VERTICAL_2;
    public static final LiveDialogButtonKey VERTICAL_3;

    public static EnumEntries<LiveDialogButtonKey> getEntries() {
        return $ENTRIES;
    }

    public static LiveDialogButtonKey[] values() {
        return (LiveDialogButtonKey[]) $VALUES.clone();
    }

    static {
        LiveDialogButtonKey liveDialogButtonKey = new LiveDialogButtonKey("HORIZONTAL_1", 0);
        HORIZONTAL_1 = liveDialogButtonKey;
        LiveDialogButtonKey liveDialogButtonKey2 = new LiveDialogButtonKey("HORIZONTAL_2", 1);
        HORIZONTAL_2 = liveDialogButtonKey2;
        LiveDialogButtonKey liveDialogButtonKey3 = new LiveDialogButtonKey("VERTICAL_1", 2);
        VERTICAL_1 = liveDialogButtonKey3;
        LiveDialogButtonKey liveDialogButtonKey4 = new LiveDialogButtonKey("VERTICAL_2", 3);
        VERTICAL_2 = liveDialogButtonKey4;
        LiveDialogButtonKey liveDialogButtonKey5 = new LiveDialogButtonKey("VERTICAL_3", 4);
        VERTICAL_3 = liveDialogButtonKey5;
        LiveDialogButtonKey[] liveDialogButtonKeyArr = {liveDialogButtonKey, liveDialogButtonKey2, liveDialogButtonKey3, liveDialogButtonKey4, liveDialogButtonKey5};
        $VALUES = liveDialogButtonKeyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveDialogButtonKeyArr);
    }

    public static LiveDialogButtonKey valueOf(String str) {
        return (LiveDialogButtonKey) Enum.valueOf(LiveDialogButtonKey.class, str);
    }

    public LiveDialogButtonKey(String str, int i) {
    }
}
