package com.bytedance.android.livesdk.interactivity.api.publicscreen;

import X.C1587050rIC;
import com.byted.mgl.merge.local.BuildConfig;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class PublicScreenConfig$ViewBinderType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PublicScreenConfig$ViewBinderType[] $VALUES;
    public static final PublicScreenConfig$ViewBinderType AI_AUTO_REPLY;
    public static final PublicScreenConfig$ViewBinderType COMMON_TEXT;
    public static final C1587050rIC Companion;
    public static final PublicScreenConfig$ViewBinderType EMOJI_COMMON_TEXT;
    public static final PublicScreenConfig$ViewBinderType HOVER_AREA;
    public static final PublicScreenConfig$ViewBinderType INTERACTIVITY_SHARE;
    public static final PublicScreenConfig$ViewBinderType TEST_CUSTOM_VIEW;
    public static final PublicScreenConfig$ViewBinderType[] VALUES;
    public final int viewType;

    public static EnumEntries<PublicScreenConfig$ViewBinderType> getEntries() {
        return $ENTRIES;
    }

    public final int getViewType() {
        return this.viewType;
    }

    public static PublicScreenConfig$ViewBinderType[] values() {
        return (PublicScreenConfig$ViewBinderType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.0rIC] */
    static {
        PublicScreenConfig$ViewBinderType publicScreenConfig$ViewBinderType = new PublicScreenConfig$ViewBinderType("COMMON_TEXT", 0, 10000);
        COMMON_TEXT = publicScreenConfig$ViewBinderType;
        PublicScreenConfig$ViewBinderType publicScreenConfig$ViewBinderType2 = new PublicScreenConfig$ViewBinderType("TEST_CUSTOM_VIEW", 1, 99999);
        TEST_CUSTOM_VIEW = publicScreenConfig$ViewBinderType2;
        PublicScreenConfig$ViewBinderType publicScreenConfig$ViewBinderType3 = new PublicScreenConfig$ViewBinderType("EMOJI_COMMON_TEXT", 2, 10001);
        EMOJI_COMMON_TEXT = publicScreenConfig$ViewBinderType3;
        PublicScreenConfig$ViewBinderType publicScreenConfig$ViewBinderType4 = new PublicScreenConfig$ViewBinderType("INTERACTIVITY_SHARE", 3, BuildConfig.VERSION_CODE);
        INTERACTIVITY_SHARE = publicScreenConfig$ViewBinderType4;
        PublicScreenConfig$ViewBinderType publicScreenConfig$ViewBinderType5 = new PublicScreenConfig$ViewBinderType("HOVER_AREA", 4, 10003);
        HOVER_AREA = publicScreenConfig$ViewBinderType5;
        PublicScreenConfig$ViewBinderType publicScreenConfig$ViewBinderType6 = new PublicScreenConfig$ViewBinderType("AI_AUTO_REPLY", 5, 10004);
        AI_AUTO_REPLY = publicScreenConfig$ViewBinderType6;
        PublicScreenConfig$ViewBinderType[] publicScreenConfig$ViewBinderTypeArr = {publicScreenConfig$ViewBinderType, publicScreenConfig$ViewBinderType2, publicScreenConfig$ViewBinderType3, publicScreenConfig$ViewBinderType4, publicScreenConfig$ViewBinderType5, publicScreenConfig$ViewBinderType6};
        $VALUES = publicScreenConfig$ViewBinderTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(publicScreenConfig$ViewBinderTypeArr);
        Companion = new Object() { // from class: X.0rIC
        };
        VALUES = values();
    }

    public static PublicScreenConfig$ViewBinderType valueOf(String str) {
        return (PublicScreenConfig$ViewBinderType) Enum.valueOf(PublicScreenConfig$ViewBinderType.class, str);
    }

    public PublicScreenConfig$ViewBinderType(String str, int i, int i2) {
        this.viewType = i2;
    }
}
