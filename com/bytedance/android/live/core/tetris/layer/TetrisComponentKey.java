package com.bytedance.android.live.core.tetris.layer;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class TetrisComponentKey {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TetrisComponentKey[] $VALUES;
    public static final TetrisComponentKey UNIQUE_NATIVE_VIEW;
    public final String key = "unique_native";

    public static EnumEntries<TetrisComponentKey> getEntries() {
        return $ENTRIES;
    }

    public final String getKey() {
        return this.key;
    }

    public static TetrisComponentKey[] values() {
        return (TetrisComponentKey[]) $VALUES.clone();
    }

    static {
        TetrisComponentKey tetrisComponentKey = new TetrisComponentKey();
        UNIQUE_NATIVE_VIEW = tetrisComponentKey;
        TetrisComponentKey[] tetrisComponentKeyArr = {tetrisComponentKey};
        $VALUES = tetrisComponentKeyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tetrisComponentKeyArr);
    }

    public static TetrisComponentKey valueOf(String str) {
        return (TetrisComponentKey) Enum.valueOf(TetrisComponentKey.class, str);
    }
}
