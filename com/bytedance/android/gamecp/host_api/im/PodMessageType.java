package com.bytedance.android.gamecp.host_api.im;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PodMessageType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PodMessageType[] $VALUES;
    public static final PodMessageType GameClose;
    public static final PodMessageType TimeUp;
    public static final PodMessageType TimeUpNotify;
    public static final PodMessageType Unknown;
    public static final PodMessageType UserClose;
    public int type;

    public static EnumEntries<PodMessageType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static PodMessageType[] values() {
        return (PodMessageType[]) $VALUES.clone();
    }

    static {
        PodMessageType podMessageType = new PodMessageType("Unknown", 0, 0);
        Unknown = podMessageType;
        PodMessageType podMessageType2 = new PodMessageType("TimeUpNotify", 1, 1);
        TimeUpNotify = podMessageType2;
        PodMessageType podMessageType3 = new PodMessageType("TimeUp", 2, 2);
        TimeUp = podMessageType3;
        PodMessageType podMessageType4 = new PodMessageType("GameClose", 3, 3);
        GameClose = podMessageType4;
        PodMessageType podMessageType5 = new PodMessageType("UserClose", 4, 4);
        UserClose = podMessageType5;
        PodMessageType[] podMessageTypeArr = {podMessageType, podMessageType2, podMessageType3, podMessageType4, podMessageType5};
        $VALUES = podMessageTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(podMessageTypeArr);
    }

    public final void setType(int i) {
        this.type = i;
    }

    public static PodMessageType valueOf(String str) {
        return (PodMessageType) Enum.valueOf(PodMessageType.class, str);
    }

    public PodMessageType(String str, int i, int i2) {
        this.type = i2;
    }
}
