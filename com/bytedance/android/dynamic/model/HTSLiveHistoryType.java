package com.bytedance.android.dynamic.model;

import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class HTSLiveHistoryType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ HTSLiveHistoryType[] $VALUES;

    @SerializedName(ProfileManager.VERSION)
    public static final HTSLiveHistoryType fold;

    @SerializedName("0")
    public static final HTSLiveHistoryType normal;
    public final int value;

    public static EnumEntries<HTSLiveHistoryType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static HTSLiveHistoryType[] values() {
        return (HTSLiveHistoryType[]) $VALUES.clone();
    }

    static {
        HTSLiveHistoryType hTSLiveHistoryType = new HTSLiveHistoryType(LiveAudienceAvatarConfig.DEFAULT, 0, 0);
        normal = hTSLiveHistoryType;
        HTSLiveHistoryType hTSLiveHistoryType2 = new HTSLiveHistoryType("fold", 1, 1);
        fold = hTSLiveHistoryType2;
        HTSLiveHistoryType[] hTSLiveHistoryTypeArr = {hTSLiveHistoryType, hTSLiveHistoryType2};
        $VALUES = hTSLiveHistoryTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(hTSLiveHistoryTypeArr);
    }

    public static HTSLiveHistoryType valueOf(String str) {
        return (HTSLiveHistoryType) Enum.valueOf(HTSLiveHistoryType.class, str);
    }

    public HTSLiveHistoryType(String str, int i, int i2) {
        this.value = i2;
    }
}
