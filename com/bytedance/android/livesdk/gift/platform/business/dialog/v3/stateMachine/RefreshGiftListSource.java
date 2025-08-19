package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class RefreshGiftListSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RefreshGiftListSource[] $VALUES;
    public final String source;
    public static final RefreshGiftListSource NONE = new RefreshGiftListSource("NONE", 0, "none");
    public static final RefreshGiftListSource OPEN_DIALOG = new RefreshGiftListSource("OPEN_DIALOG", 1, "open_panel");
    public static final RefreshGiftListSource CHANGE_RECEIVER = new RefreshGiftListSource("CHANGE_RECEIVER", 2, "change_recipient");

    public static final /* synthetic */ RefreshGiftListSource[] $values() {
        return new RefreshGiftListSource[]{NONE, OPEN_DIALOG, CHANGE_RECEIVER};
    }

    public static EnumEntries<RefreshGiftListSource> getEntries() {
        return $ENTRIES;
    }

    public final String getSource() {
        return this.source;
    }

    public static RefreshGiftListSource[] values() {
        return (RefreshGiftListSource[]) $VALUES.clone();
    }

    static {
        RefreshGiftListSource[] refreshGiftListSourceArr$values = $values();
        $VALUES = refreshGiftListSourceArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(refreshGiftListSourceArr$values);
    }

    public static RefreshGiftListSource valueOf(String str) {
        return (RefreshGiftListSource) Enum.valueOf(RefreshGiftListSource.class, str);
    }

    public RefreshGiftListSource(String str, int i, String str2) {
        this.source = str2;
    }
}
