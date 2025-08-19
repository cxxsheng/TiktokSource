package com.bytedance.android.ec.model.response;

import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class TrackEventType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TrackEventType[] $VALUES;

    @SerializedName(ProfileManager.VERSION)
    public static final TrackEventType InvalidProduct;

    @SerializedName("3")
    public static final TrackEventType Product;

    @SerializedName("2")
    public static final TrackEventType UnRecProduct;

    public static EnumEntries<TrackEventType> getEntries() {
        return $ENTRIES;
    }

    public static TrackEventType[] values() {
        return (TrackEventType[]) $VALUES.clone();
    }

    static {
        TrackEventType trackEventType = new TrackEventType("InvalidProduct", 0);
        InvalidProduct = trackEventType;
        TrackEventType trackEventType2 = new TrackEventType("UnRecProduct", 1);
        UnRecProduct = trackEventType2;
        TrackEventType trackEventType3 = new TrackEventType("Product", 2);
        Product = trackEventType3;
        TrackEventType[] trackEventTypeArr = {trackEventType, trackEventType2, trackEventType3};
        $VALUES = trackEventTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(trackEventTypeArr);
    }

    public static TrackEventType valueOf(String str) {
        return (TrackEventType) Enum.valueOf(TrackEventType.class, str);
    }

    public TrackEventType(String str, int i) {
    }
}
