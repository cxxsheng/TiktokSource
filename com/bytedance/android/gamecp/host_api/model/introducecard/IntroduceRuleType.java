package com.bytedance.android.gamecp.host_api.model.introducecard;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class IntroduceRuleType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IntroduceRuleType[] $VALUES;
    public static final IntroduceRuleType DOWNLOADING;
    public static final IntroduceRuleType INSTALL_CANCEL;
    public static final IntroduceRuleType INSTALL_UNFINISHED;
    public final String type;

    public static EnumEntries<IntroduceRuleType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static IntroduceRuleType[] values() {
        return (IntroduceRuleType[]) $VALUES.clone();
    }

    static {
        IntroduceRuleType introduceRuleType = new IntroduceRuleType("DOWNLOADING", 0, "downloading");
        DOWNLOADING = introduceRuleType;
        IntroduceRuleType introduceRuleType2 = new IntroduceRuleType("INSTALL_CANCEL", 1, "install_cancel");
        INSTALL_CANCEL = introduceRuleType2;
        IntroduceRuleType introduceRuleType3 = new IntroduceRuleType("INSTALL_UNFINISHED", 2, "install_unfinished");
        INSTALL_UNFINISHED = introduceRuleType3;
        IntroduceRuleType[] introduceRuleTypeArr = {introduceRuleType, introduceRuleType2, introduceRuleType3};
        $VALUES = introduceRuleTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(introduceRuleTypeArr);
    }

    public static IntroduceRuleType valueOf(String str) {
        return (IntroduceRuleType) Enum.valueOf(IntroduceRuleType.class, str);
    }

    public IntroduceRuleType(String str, int i, String str2) {
        this.type = str2;
    }
}
