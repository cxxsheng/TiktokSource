package com.bytedance.android.blender.base.core.basic;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes23.dex */
public final class ApiConfigOption {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ApiConfigOption[] $VALUES;
    public static final ApiConfigOption CONFIG_TIME_OUT;
    public final String value = "timeout";

    public static EnumEntries<ApiConfigOption> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static ApiConfigOption[] values() {
        return (ApiConfigOption[]) $VALUES.clone();
    }

    static {
        ApiConfigOption apiConfigOption = new ApiConfigOption();
        CONFIG_TIME_OUT = apiConfigOption;
        ApiConfigOption[] apiConfigOptionArr = {apiConfigOption};
        $VALUES = apiConfigOptionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(apiConfigOptionArr);
    }

    public static ApiConfigOption valueOf(String str) {
        return (ApiConfigOption) Enum.valueOf(ApiConfigOption.class, str);
    }
}
