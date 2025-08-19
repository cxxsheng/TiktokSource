package com.bytedance.android.accessibilityLib_Core.config.remote.repo;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class ConfigFileProviderMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ConfigFileProviderMode[] $VALUES;
    public static final ConfigFileProviderMode LOCAL;
    public static final ConfigFileProviderMode REMOTE_DEVELOP;
    public static final ConfigFileProviderMode REMOTE_RELEASE;

    public static EnumEntries<ConfigFileProviderMode> getEntries() {
        return $ENTRIES;
    }

    public static ConfigFileProviderMode[] values() {
        return (ConfigFileProviderMode[]) $VALUES.clone();
    }

    static {
        ConfigFileProviderMode configFileProviderMode = new ConfigFileProviderMode("LOCAL", 0);
        LOCAL = configFileProviderMode;
        ConfigFileProviderMode configFileProviderMode2 = new ConfigFileProviderMode("REMOTE_RELEASE", 1);
        REMOTE_RELEASE = configFileProviderMode2;
        ConfigFileProviderMode configFileProviderMode3 = new ConfigFileProviderMode("REMOTE_DEVELOP", 2);
        REMOTE_DEVELOP = configFileProviderMode3;
        ConfigFileProviderMode[] configFileProviderModeArr = {configFileProviderMode, configFileProviderMode2, configFileProviderMode3};
        $VALUES = configFileProviderModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(configFileProviderModeArr);
    }

    public static ConfigFileProviderMode valueOf(String str) {
        return (ConfigFileProviderMode) Enum.valueOf(ConfigFileProviderMode.class, str);
    }

    public ConfigFileProviderMode(String str, int i) {
    }
}
