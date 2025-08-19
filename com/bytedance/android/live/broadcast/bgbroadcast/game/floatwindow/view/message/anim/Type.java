package com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.message.anim;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class Type {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Type[] $VALUES;
    public static final Type IN;
    public static final Type OUT;
    public static final Type STAY_EXTRA;
    public static final Type STAY_MIN;
    public static final Type SWITCH;

    public static EnumEntries<Type> getEntries() {
        return $ENTRIES;
    }

    public static Type[] values() {
        return (Type[]) $VALUES.clone();
    }

    static {
        Type type = new Type("IN", 0);
        IN = type;
        Type type2 = new Type("STAY_MIN", 1);
        STAY_MIN = type2;
        Type type3 = new Type("STAY_EXTRA", 2);
        STAY_EXTRA = type3;
        Type type4 = new Type("OUT", 3);
        OUT = type4;
        Type type5 = new Type("SWITCH", 4);
        SWITCH = type5;
        Type[] typeArr = {type, type2, type3, type4, type5};
        $VALUES = typeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(typeArr);
    }

    public static Type valueOf(String str) {
        return (Type) Enum.valueOf(Type.class, str);
    }

    public Type(String str, int i) {
    }
}
