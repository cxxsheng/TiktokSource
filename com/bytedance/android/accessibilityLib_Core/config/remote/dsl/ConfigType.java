package com.bytedance.android.accessibilityLib_Core.config.remote.dsl;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class ConfigType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ConfigType[] $VALUES;
    public static final ConfigType Dialog;
    public static final ConfigType Normal;

    public static EnumEntries<ConfigType> getEntries() {
        return $ENTRIES;
    }

    public static ConfigType[] values() {
        return (ConfigType[]) $VALUES.clone();
    }

    static {
        ConfigType configType = new ConfigType("Normal", 0);
        Normal = configType;
        ConfigType configType2 = new ConfigType("Dialog", 1);
        Dialog = configType2;
        ConfigType[] configTypeArr = {configType, configType2};
        $VALUES = configTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(configTypeArr);
    }

    public static ConfigType valueOf(String str) {
        return (ConfigType) Enum.valueOf(ConfigType.class, str);
    }

    public ConfigType(String str, int i) {
    }
}
