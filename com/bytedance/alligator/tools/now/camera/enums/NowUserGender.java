package com.bytedance.alligator.tools.now.camera.enums;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class NowUserGender {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NowUserGender[] $VALUES;
    public static final NowUserGender Female;
    public static final NowUserGender Male;
    public static final NowUserGender Unknown;

    public static EnumEntries<NowUserGender> getEntries() {
        return $ENTRIES;
    }

    public static NowUserGender[] values() {
        return (NowUserGender[]) $VALUES.clone();
    }

    static {
        NowUserGender nowUserGender = new NowUserGender("Unknown", 0);
        Unknown = nowUserGender;
        NowUserGender nowUserGender2 = new NowUserGender("Male", 1);
        Male = nowUserGender2;
        NowUserGender nowUserGender3 = new NowUserGender("Female", 2);
        Female = nowUserGender3;
        NowUserGender[] nowUserGenderArr = {nowUserGender, nowUserGender2, nowUserGender3};
        $VALUES = nowUserGenderArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nowUserGenderArr);
    }

    public static NowUserGender valueOf(String str) {
        return (NowUserGender) Enum.valueOf(NowUserGender.class, str);
    }

    public NowUserGender(String str, int i) {
    }
}
