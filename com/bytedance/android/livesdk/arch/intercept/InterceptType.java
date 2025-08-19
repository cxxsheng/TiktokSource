package com.bytedance.android.livesdk.arch.intercept;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class InterceptType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InterceptType[] $VALUES;
    public static final InterceptType BizCheck;
    public static final InterceptType ConfigCheck;
    public final String desc;

    public static EnumEntries<InterceptType> getEntries() {
        return $ENTRIES;
    }

    public final String getDesc() {
        return this.desc;
    }

    public static InterceptType[] values() {
        return (InterceptType[]) $VALUES.clone();
    }

    static {
        InterceptType interceptType = new InterceptType("BizCheck", 0, "业务二次确认");
        BizCheck = interceptType;
        InterceptType interceptType2 = new InterceptType("ConfigCheck", 1, "配置条件检查");
        ConfigCheck = interceptType2;
        InterceptType[] interceptTypeArr = {interceptType, interceptType2};
        $VALUES = interceptTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(interceptTypeArr);
    }

    public static InterceptType valueOf(String str) {
        return (InterceptType) Enum.valueOf(InterceptType.class, str);
    }

    public InterceptType(String str, int i, String str2) {
        this.desc = str2;
    }
}
