package com.bytedance.android.livesdk.init;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class InitThread {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InitThread[] $VALUES;
    public static final InitThread BACK_GROUND;
    public static final InitThread MAIN;
    public static final InitThread WITH_CALLER;

    public static EnumEntries<InitThread> getEntries() {
        return $ENTRIES;
    }

    public static InitThread[] values() {
        return (InitThread[]) $VALUES.clone();
    }

    static {
        InitThread initThread = new InitThread("MAIN", 0);
        MAIN = initThread;
        InitThread initThread2 = new InitThread("BACK_GROUND", 1);
        BACK_GROUND = initThread2;
        InitThread initThread3 = new InitThread("WITH_CALLER", 2);
        WITH_CALLER = initThread3;
        InitThread[] initThreadArr = {initThread, initThread2, initThread3};
        $VALUES = initThreadArr;
        $ENTRIES = EnumEntriesKt.enumEntries(initThreadArr);
    }

    public static InitThread valueOf(String str) {
        return (InitThread) Enum.valueOf(InitThread.class, str);
    }

    public InitThread(String str, int i) {
    }
}
