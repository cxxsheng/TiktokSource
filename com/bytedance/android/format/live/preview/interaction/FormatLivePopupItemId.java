package com.bytedance.android.format.live.preview.interaction;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes23.dex */
public final class FormatLivePopupItemId {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FormatLivePopupItemId[] $VALUES;
    public static final FormatLivePopupItemId DELETE;
    public final int id = 1;

    public static EnumEntries<FormatLivePopupItemId> getEntries() {
        return $ENTRIES;
    }

    public final int getId() {
        return this.id;
    }

    public static FormatLivePopupItemId[] values() {
        return (FormatLivePopupItemId[]) $VALUES.clone();
    }

    static {
        FormatLivePopupItemId formatLivePopupItemId = new FormatLivePopupItemId();
        DELETE = formatLivePopupItemId;
        FormatLivePopupItemId[] formatLivePopupItemIdArr = {formatLivePopupItemId};
        $VALUES = formatLivePopupItemIdArr;
        $ENTRIES = EnumEntriesKt.enumEntries(formatLivePopupItemIdArr);
    }

    public static FormatLivePopupItemId valueOf(String str) {
        return (FormatLivePopupItemId) Enum.valueOf(FormatLivePopupItemId.class, str);
    }
}
