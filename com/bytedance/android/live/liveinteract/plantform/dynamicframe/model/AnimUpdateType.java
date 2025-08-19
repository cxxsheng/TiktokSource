package com.bytedance.android.live.liveinteract.plantform.dynamicframe.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class AnimUpdateType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AnimUpdateType[] $VALUES;
    public static final AnimUpdateType SEAT;
    public static final AnimUpdateType START_WEBP_ANIM;

    public static EnumEntries<AnimUpdateType> getEntries() {
        return $ENTRIES;
    }

    public static AnimUpdateType[] values() {
        return (AnimUpdateType[]) $VALUES.clone();
    }

    static {
        AnimUpdateType animUpdateType = new AnimUpdateType("START_WEBP_ANIM", 0);
        START_WEBP_ANIM = animUpdateType;
        AnimUpdateType animUpdateType2 = new AnimUpdateType("SEAT", 1);
        SEAT = animUpdateType2;
        AnimUpdateType[] animUpdateTypeArr = {animUpdateType, animUpdateType2};
        $VALUES = animUpdateTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(animUpdateTypeArr);
    }

    public static AnimUpdateType valueOf(String str) {
        return (AnimUpdateType) Enum.valueOf(AnimUpdateType.class, str);
    }

    public AnimUpdateType(String str, int i) {
    }
}
