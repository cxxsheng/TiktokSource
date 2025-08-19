package com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.message.anim;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class Reason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Reason[] $VALUES;
    public static final Reason CLEAR;
    public static final Reason INTERVAL;
    public static final Reason NONE;

    public static EnumEntries<Reason> getEntries() {
        return $ENTRIES;
    }

    public static Reason[] values() {
        return (Reason[]) $VALUES.clone();
    }

    static {
        Reason reason = new Reason("NONE", 0);
        NONE = reason;
        Reason reason2 = new Reason("INTERVAL", 1);
        INTERVAL = reason2;
        Reason reason3 = new Reason("CLEAR", 2);
        CLEAR = reason3;
        Reason[] reasonArr = {reason, reason2, reason3};
        $VALUES = reasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(reasonArr);
    }

    public static Reason valueOf(String str) {
        return (Reason) Enum.valueOf(Reason.class, str);
    }

    public Reason(String str, int i) {
    }
}
