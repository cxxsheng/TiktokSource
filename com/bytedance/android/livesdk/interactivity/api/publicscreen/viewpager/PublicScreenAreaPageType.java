package com.bytedance.android.livesdk.interactivity.api.publicscreen.viewpager;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class PublicScreenAreaPageType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PublicScreenAreaPageType[] $VALUES;
    public static final PublicScreenAreaPageType ChatChannel;
    public static final PublicScreenAreaPageType Empty;
    public static final PublicScreenAreaPageType PublicScreen;

    public static EnumEntries<PublicScreenAreaPageType> getEntries() {
        return $ENTRIES;
    }

    public static PublicScreenAreaPageType[] values() {
        return (PublicScreenAreaPageType[]) $VALUES.clone();
    }

    static {
        PublicScreenAreaPageType publicScreenAreaPageType = new PublicScreenAreaPageType("PublicScreen", 0);
        PublicScreen = publicScreenAreaPageType;
        PublicScreenAreaPageType publicScreenAreaPageType2 = new PublicScreenAreaPageType("ChatChannel", 1);
        ChatChannel = publicScreenAreaPageType2;
        PublicScreenAreaPageType publicScreenAreaPageType3 = new PublicScreenAreaPageType("Empty", 2);
        Empty = publicScreenAreaPageType3;
        PublicScreenAreaPageType[] publicScreenAreaPageTypeArr = {publicScreenAreaPageType, publicScreenAreaPageType2, publicScreenAreaPageType3};
        $VALUES = publicScreenAreaPageTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(publicScreenAreaPageTypeArr);
    }

    public static PublicScreenAreaPageType valueOf(String str) {
        return (PublicScreenAreaPageType) Enum.valueOf(PublicScreenAreaPageType.class, str);
    }

    public PublicScreenAreaPageType(String str, int i) {
    }
}
