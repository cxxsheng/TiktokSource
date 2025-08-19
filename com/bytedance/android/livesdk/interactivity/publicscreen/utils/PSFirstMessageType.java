package com.bytedance.android.livesdk.interactivity.publicscreen.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PSFirstMessageType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PSFirstMessageType[] $VALUES;
    public static final PSFirstMessageType BACKEND_TOP;
    public static final PSFirstMessageType HISTORY;
    public static final PSFirstMessageType REALTIME;
    public final int statusCode = 1 << ordinal();

    public static EnumEntries<PSFirstMessageType> getEntries() {
        return $ENTRIES;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public static PSFirstMessageType[] values() {
        return (PSFirstMessageType[]) $VALUES.clone();
    }

    static {
        PSFirstMessageType pSFirstMessageType = new PSFirstMessageType("REALTIME", 0);
        REALTIME = pSFirstMessageType;
        PSFirstMessageType pSFirstMessageType2 = new PSFirstMessageType("HISTORY", 1);
        HISTORY = pSFirstMessageType2;
        PSFirstMessageType pSFirstMessageType3 = new PSFirstMessageType("BACKEND_TOP", 2);
        BACKEND_TOP = pSFirstMessageType3;
        PSFirstMessageType[] pSFirstMessageTypeArr = {pSFirstMessageType, pSFirstMessageType2, pSFirstMessageType3};
        $VALUES = pSFirstMessageTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pSFirstMessageTypeArr);
    }

    public static PSFirstMessageType valueOf(String str) {
        return (PSFirstMessageType) Enum.valueOf(PSFirstMessageType.class, str);
    }

    public PSFirstMessageType(String str, int i) {
    }
}
