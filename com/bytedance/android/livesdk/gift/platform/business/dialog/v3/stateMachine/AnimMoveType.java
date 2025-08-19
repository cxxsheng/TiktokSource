package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes38.dex */
public final class AnimMoveType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AnimMoveType[] $VALUES;
    public static final AnimMoveType Left = new AnimMoveType("Left", 0);
    public static final AnimMoveType Right = new AnimMoveType("Right", 1);
    public static final AnimMoveType Keep = new AnimMoveType("Keep", 2);

    public static final /* synthetic */ AnimMoveType[] $values() {
        return new AnimMoveType[]{Left, Right, Keep};
    }

    public static EnumEntries<AnimMoveType> getEntries() {
        return $ENTRIES;
    }

    public static AnimMoveType[] values() {
        return (AnimMoveType[]) $VALUES.clone();
    }

    static {
        AnimMoveType[] animMoveTypeArr$values = $values();
        $VALUES = animMoveTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(animMoveTypeArr$values);
    }

    public static AnimMoveType valueOf(String str) {
        return (AnimMoveType) Enum.valueOf(AnimMoveType.class, str);
    }

    public AnimMoveType(String str, int i) {
    }
}
