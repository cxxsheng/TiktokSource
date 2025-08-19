package com.bytedance.android.ec.window.base.repository.vo;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class TextOverLengthStrategy {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TextOverLengthStrategy[] $VALUES;
    public static final TextOverLengthStrategy END_ELLIPSIS;
    public static final TextOverLengthStrategy TRUNCATE;
    public final int type;

    public static EnumEntries<TextOverLengthStrategy> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static TextOverLengthStrategy[] values() {
        return (TextOverLengthStrategy[]) $VALUES.clone();
    }

    static {
        TextOverLengthStrategy textOverLengthStrategy = new TextOverLengthStrategy("TRUNCATE", 0, 1);
        TRUNCATE = textOverLengthStrategy;
        TextOverLengthStrategy textOverLengthStrategy2 = new TextOverLengthStrategy("END_ELLIPSIS", 1, 2);
        END_ELLIPSIS = textOverLengthStrategy2;
        TextOverLengthStrategy[] textOverLengthStrategyArr = {textOverLengthStrategy, textOverLengthStrategy2};
        $VALUES = textOverLengthStrategyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(textOverLengthStrategyArr);
    }

    public static TextOverLengthStrategy valueOf(String str) {
        return (TextOverLengthStrategy) Enum.valueOf(TextOverLengthStrategy.class, str);
    }

    public TextOverLengthStrategy(String str, int i, int i2) {
        this.type = i2;
    }
}
