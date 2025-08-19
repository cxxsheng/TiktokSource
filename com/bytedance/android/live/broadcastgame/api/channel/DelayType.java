package com.bytedance.android.live.broadcastgame.api.channel;

import X.C0UN6;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class DelayType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DelayType[] $VALUES;
    public static final C0UN6 Companion;
    public static final DelayType DELAY_FLOW_STREAM;
    public static final DelayType NO_DELAY;
    public final int value;

    public static EnumEntries<DelayType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static DelayType[] values() {
        return (DelayType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0UN6] */
    static {
        DelayType delayType = new DelayType("NO_DELAY", 0, 0);
        NO_DELAY = delayType;
        DelayType delayType2 = new DelayType("DELAY_FLOW_STREAM", 1, 1);
        DELAY_FLOW_STREAM = delayType2;
        DelayType[] delayTypeArr = {delayType, delayType2};
        $VALUES = delayTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(delayTypeArr);
        Companion = new Object() { // from class: X.0UN6
        };
    }

    public static DelayType valueOf(String str) {
        return (DelayType) Enum.valueOf(DelayType.class, str);
    }

    public DelayType(String str, int i, int i2) {
        this.value = i2;
    }
}
