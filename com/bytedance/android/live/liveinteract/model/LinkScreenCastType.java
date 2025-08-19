package com.bytedance.android.live.liveinteract.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class LinkScreenCastType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LinkScreenCastType[] $VALUES;
    public static final LinkScreenCastType CAST_TYPE_GAME;
    public static final LinkScreenCastType CAST_TYPE_MINI_APP;
    public static final LinkScreenCastType CAST_TYPE_UNKNOWN;
    public final String typeName;
    public final int typeValue;

    public static EnumEntries<LinkScreenCastType> getEntries() {
        return $ENTRIES;
    }

    public final String getTypeName() {
        return this.typeName;
    }

    public final int getTypeValue() {
        return this.typeValue;
    }

    public static LinkScreenCastType[] values() {
        return (LinkScreenCastType[]) $VALUES.clone();
    }

    static {
        LinkScreenCastType linkScreenCastType = new LinkScreenCastType("CAST_TYPE_UNKNOWN", 0, "未知类型", 0);
        CAST_TYPE_UNKNOWN = linkScreenCastType;
        LinkScreenCastType linkScreenCastType2 = new LinkScreenCastType("CAST_TYPE_GAME", 1, "小游戏", 1);
        CAST_TYPE_GAME = linkScreenCastType2;
        LinkScreenCastType linkScreenCastType3 = new LinkScreenCastType("CAST_TYPE_MINI_APP", 2, "小程序", 2);
        CAST_TYPE_MINI_APP = linkScreenCastType3;
        LinkScreenCastType[] linkScreenCastTypeArr = {linkScreenCastType, linkScreenCastType2, linkScreenCastType3};
        $VALUES = linkScreenCastTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(linkScreenCastTypeArr);
    }

    public static LinkScreenCastType valueOf(String str) {
        return (LinkScreenCastType) Enum.valueOf(LinkScreenCastType.class, str);
    }

    public LinkScreenCastType(String str, int i, String str2, int i2) {
        this.typeName = str2;
        this.typeValue = i2;
    }
}
