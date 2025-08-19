package com.bytedance.android.live.revlink.impl.multianchor.dialog;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class MultiLinkConfig {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MultiLinkConfig[] $VALUES;
    public static final MultiLinkConfig FORBID_APPLY;
    public static final MultiLinkConfig FORBID_INVITE;
    public static final MultiLinkConfig UNKNOWN;

    public static EnumEntries<MultiLinkConfig> getEntries() {
        return $ENTRIES;
    }

    public static MultiLinkConfig[] values() {
        return (MultiLinkConfig[]) $VALUES.clone();
    }

    static {
        MultiLinkConfig multiLinkConfig = new MultiLinkConfig("UNKNOWN", 0);
        UNKNOWN = multiLinkConfig;
        MultiLinkConfig multiLinkConfig2 = new MultiLinkConfig("FORBID_INVITE", 1);
        FORBID_INVITE = multiLinkConfig2;
        MultiLinkConfig multiLinkConfig3 = new MultiLinkConfig("FORBID_APPLY", 2);
        FORBID_APPLY = multiLinkConfig3;
        MultiLinkConfig[] multiLinkConfigArr = {multiLinkConfig, multiLinkConfig2, multiLinkConfig3};
        $VALUES = multiLinkConfigArr;
        $ENTRIES = EnumEntriesKt.enumEntries(multiLinkConfigArr);
    }

    public static MultiLinkConfig valueOf(String str) {
        return (MultiLinkConfig) Enum.valueOf(MultiLinkConfig.class, str);
    }

    public MultiLinkConfig(String str, int i) {
    }
}
