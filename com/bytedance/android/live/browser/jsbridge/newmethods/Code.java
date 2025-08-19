package com.bytedance.android.live.browser.jsbridge.newmethods;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class Code {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Code[] $VALUES;
    public static final Code Downloaded;
    public static final Code None;
    public static final Code NotReady;
    public final short value;

    public static EnumEntries<Code> getEntries() {
        return $ENTRIES;
    }

    public final short getValue() {
        return this.value;
    }

    public static Code[] values() {
        return (Code[]) $VALUES.clone();
    }

    static {
        Code code = new Code("None", 0, (short) 0);
        None = code;
        Code code2 = new Code("NotReady", 1, (short) 1);
        NotReady = code2;
        Code code3 = new Code("Downloaded", 2, (short) 2);
        Downloaded = code3;
        Code[] codeArr = {code, code2, code3};
        $VALUES = codeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(codeArr);
    }

    public static Code valueOf(String str) {
        return (Code) Enum.valueOf(Code.class, str);
    }

    public Code(String str, int i, short s) {
        this.value = s;
    }
}
