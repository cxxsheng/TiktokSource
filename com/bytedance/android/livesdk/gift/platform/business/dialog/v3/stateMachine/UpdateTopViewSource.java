package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class UpdateTopViewSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UpdateTopViewSource[] $VALUES;
    public static final UpdateTopViewSource SELECT_GIFT = new UpdateTopViewSource("SELECT_GIFT", 0);
    public static final UpdateTopViewSource EXTRA_UPDATE = new UpdateTopViewSource("EXTRA_UPDATE", 1);
    public static final UpdateTopViewSource TOPIC_UPDATE = new UpdateTopViewSource("TOPIC_UPDATE", 2);
    public static final UpdateTopViewSource SCROLL = new UpdateTopViewSource("SCROLL", 3);
    public static final UpdateTopViewSource OTHERS = new UpdateTopViewSource("OTHERS", 4);

    public static final /* synthetic */ UpdateTopViewSource[] $values() {
        return new UpdateTopViewSource[]{SELECT_GIFT, EXTRA_UPDATE, TOPIC_UPDATE, SCROLL, OTHERS};
    }

    public static EnumEntries<UpdateTopViewSource> getEntries() {
        return $ENTRIES;
    }

    public static UpdateTopViewSource[] values() {
        return (UpdateTopViewSource[]) $VALUES.clone();
    }

    static {
        UpdateTopViewSource[] updateTopViewSourceArr$values = $values();
        $VALUES = updateTopViewSourceArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(updateTopViewSourceArr$values);
    }

    public static UpdateTopViewSource valueOf(String str) {
        return (UpdateTopViewSource) Enum.valueOf(UpdateTopViewSource.class, str);
    }

    public UpdateTopViewSource(String str, int i) {
    }
}
