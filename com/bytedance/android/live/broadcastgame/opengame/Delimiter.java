package com.bytedance.android.live.broadcastgame.opengame;

import com.xiaomi.mipush.sdk.Constants;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class Delimiter {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Delimiter[] $VALUES;
    public static final Delimiter BACKSLASH;
    public static final Delimiter COMMA;
    public static final Delimiter SPACE;
    public final String value;

    public static EnumEntries<Delimiter> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static Delimiter[] values() {
        return (Delimiter[]) $VALUES.clone();
    }

    static {
        Delimiter delimiter = new Delimiter("COMMA", 0, Constants.ACCEPT_TIME_SEPARATOR_SP);
        COMMA = delimiter;
        Delimiter delimiter2 = new Delimiter("SPACE", 1, " ");
        SPACE = delimiter2;
        Delimiter delimiter3 = new Delimiter("BACKSLASH", 2, "/");
        BACKSLASH = delimiter3;
        Delimiter[] delimiterArr = {delimiter, delimiter2, delimiter3};
        $VALUES = delimiterArr;
        $ENTRIES = EnumEntriesKt.enumEntries(delimiterArr);
    }

    public static Delimiter valueOf(String str) {
        return (Delimiter) Enum.valueOf(Delimiter.class, str);
    }

    public Delimiter(String str, int i, String str2) {
        this.value = str2;
    }
}
