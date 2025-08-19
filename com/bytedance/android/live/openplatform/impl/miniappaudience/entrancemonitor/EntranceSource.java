package com.bytedance.android.live.openplatform.impl.miniappaudience.entrancemonitor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class EntranceSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EntranceSource[] $VALUES;
    public static final EntranceSource EnterRoom;
    public static final EntranceSource ImMessage;
    public static final EntranceSource Invalid;
    public final String value;

    public static EnumEntries<EntranceSource> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static EntranceSource[] values() {
        return (EntranceSource[]) $VALUES.clone();
    }

    static {
        EntranceSource entranceSource = new EntranceSource("EnterRoom", 0, "enter_room");
        EnterRoom = entranceSource;
        EntranceSource entranceSource2 = new EntranceSource("ImMessage", 1, "im_message");
        ImMessage = entranceSource2;
        EntranceSource entranceSource3 = new EntranceSource("Invalid", 2, "invalid");
        Invalid = entranceSource3;
        EntranceSource[] entranceSourceArr = {entranceSource, entranceSource2, entranceSource3};
        $VALUES = entranceSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(entranceSourceArr);
    }

    public static EntranceSource valueOf(String str) {
        return (EntranceSource) Enum.valueOf(EntranceSource.class, str);
    }

    public EntranceSource(String str, int i, String str2) {
        this.value = str2;
    }
}
