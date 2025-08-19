package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class GiftTopicShowStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GiftTopicShowStatus[] $VALUES;
    public static final GiftTopicShowStatus GONE = new GiftTopicShowStatus("GONE", 0);
    public static final GiftTopicShowStatus VISIBLE = new GiftTopicShowStatus("VISIBLE", 1);

    public static final /* synthetic */ GiftTopicShowStatus[] $values() {
        return new GiftTopicShowStatus[]{GONE, VISIBLE};
    }

    public static EnumEntries<GiftTopicShowStatus> getEntries() {
        return $ENTRIES;
    }

    public static GiftTopicShowStatus[] values() {
        return (GiftTopicShowStatus[]) $VALUES.clone();
    }

    static {
        GiftTopicShowStatus[] giftTopicShowStatusArr$values = $values();
        $VALUES = giftTopicShowStatusArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(giftTopicShowStatusArr$values);
    }

    public static GiftTopicShowStatus valueOf(String str) {
        return (GiftTopicShowStatus) Enum.valueOf(GiftTopicShowStatus.class, str);
    }

    public GiftTopicShowStatus(String str, int i) {
    }
}
