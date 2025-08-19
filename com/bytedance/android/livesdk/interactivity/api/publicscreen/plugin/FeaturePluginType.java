package com.bytedance.android.livesdk.interactivity.api.publicscreen.plugin;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class FeaturePluginType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FeaturePluginType[] $VALUES;
    public static final FeaturePluginType AudioMessagePlay;
    public static final FeaturePluginType ChatLike;
    public static final FeaturePluginType ChatRoomAuth;

    public static EnumEntries<FeaturePluginType> getEntries() {
        return $ENTRIES;
    }

    public static FeaturePluginType[] values() {
        return (FeaturePluginType[]) $VALUES.clone();
    }

    static {
        FeaturePluginType featurePluginType = new FeaturePluginType("ChatRoomAuth", 0);
        ChatRoomAuth = featurePluginType;
        FeaturePluginType featurePluginType2 = new FeaturePluginType("AudioMessagePlay", 1);
        AudioMessagePlay = featurePluginType2;
        FeaturePluginType featurePluginType3 = new FeaturePluginType("ChatLike", 2);
        ChatLike = featurePluginType3;
        FeaturePluginType[] featurePluginTypeArr = {featurePluginType, featurePluginType2, featurePluginType3};
        $VALUES = featurePluginTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(featurePluginTypeArr);
    }

    public static FeaturePluginType valueOf(String str) {
        return (FeaturePluginType) Enum.valueOf(FeaturePluginType.class, str);
    }

    public FeaturePluginType(String str, int i) {
    }
}
