package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.receiver;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ChangeReceiverSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ChangeReceiverSource[] $VALUES;
    public static final ChangeReceiverSource Other;
    public static final ChangeReceiverSource ReceiverPanel;

    public static EnumEntries<ChangeReceiverSource> getEntries() {
        return $ENTRIES;
    }

    public static ChangeReceiverSource[] values() {
        return (ChangeReceiverSource[]) $VALUES.clone();
    }

    static {
        ChangeReceiverSource changeReceiverSource = new ChangeReceiverSource("ReceiverPanel", 0);
        ReceiverPanel = changeReceiverSource;
        ChangeReceiverSource changeReceiverSource2 = new ChangeReceiverSource("Other", 1);
        Other = changeReceiverSource2;
        ChangeReceiverSource[] changeReceiverSourceArr = {changeReceiverSource, changeReceiverSource2};
        $VALUES = changeReceiverSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(changeReceiverSourceArr);
    }

    public static ChangeReceiverSource valueOf(String str) {
        return (ChangeReceiverSource) Enum.valueOf(ChangeReceiverSource.class, str);
    }

    public ChangeReceiverSource(String str, int i) {
    }
}
