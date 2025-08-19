package com.bytedance.android.ec.model.response;

import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class BottomBannerType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BottomBannerType[] $VALUES;

    @SerializedName(ProfileManager.VERSION)
    public static final BottomBannerType Commentary;

    @SerializedName("2")
    public static final BottomBannerType TryOn;

    public static EnumEntries<BottomBannerType> getEntries() {
        return $ENTRIES;
    }

    public static BottomBannerType[] values() {
        return (BottomBannerType[]) $VALUES.clone();
    }

    static {
        BottomBannerType bottomBannerType = new BottomBannerType("Commentary", 0);
        Commentary = bottomBannerType;
        BottomBannerType bottomBannerType2 = new BottomBannerType("TryOn", 1);
        TryOn = bottomBannerType2;
        BottomBannerType[] bottomBannerTypeArr = {bottomBannerType, bottomBannerType2};
        $VALUES = bottomBannerTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(bottomBannerTypeArr);
    }

    public static BottomBannerType valueOf(String str) {
        return (BottomBannerType) Enum.valueOf(BottomBannerType.class, str);
    }

    public BottomBannerType(String str, int i) {
    }
}
