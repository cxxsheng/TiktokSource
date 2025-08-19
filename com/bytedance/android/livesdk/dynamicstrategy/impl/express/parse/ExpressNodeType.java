package com.bytedance.android.livesdk.dynamicstrategy.impl.express.parse;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes43.dex */
public final class ExpressNodeType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ExpressNodeType[] $VALUES;
    public static final ExpressNodeType CONST_BOOLEAN;
    public static final ExpressNodeType CONST_DOUBLE;
    public static final ExpressNodeType CONST_FLOAT;
    public static final ExpressNodeType CONST_INT;
    public static final ExpressNodeType CONST_LONG;
    public static final ExpressNodeType LEFT_BRACKET;
    public static final ExpressNodeType OPERATOR_AND;
    public static final ExpressNodeType OPERATOR_COMPARE;
    public static final ExpressNodeType OPERATOR_OR;
    public static final ExpressNodeType PARAM;
    public static final ExpressNodeType RIGHT_BRACKET;

    public static EnumEntries<ExpressNodeType> getEntries() {
        return $ENTRIES;
    }

    public static ExpressNodeType[] values() {
        return (ExpressNodeType[]) $VALUES.clone();
    }

    static {
        ExpressNodeType expressNodeType = new ExpressNodeType("CONST_INT", 0);
        CONST_INT = expressNodeType;
        ExpressNodeType expressNodeType2 = new ExpressNodeType("CONST_FLOAT", 1);
        CONST_FLOAT = expressNodeType2;
        ExpressNodeType expressNodeType3 = new ExpressNodeType("CONST_LONG", 2);
        CONST_LONG = expressNodeType3;
        ExpressNodeType expressNodeType4 = new ExpressNodeType("CONST_DOUBLE", 3);
        CONST_DOUBLE = expressNodeType4;
        ExpressNodeType expressNodeType5 = new ExpressNodeType("CONST_BOOLEAN", 4);
        CONST_BOOLEAN = expressNodeType5;
        ExpressNodeType expressNodeType6 = new ExpressNodeType("LEFT_BRACKET", 5);
        LEFT_BRACKET = expressNodeType6;
        ExpressNodeType expressNodeType7 = new ExpressNodeType("RIGHT_BRACKET", 6);
        RIGHT_BRACKET = expressNodeType7;
        ExpressNodeType expressNodeType8 = new ExpressNodeType("OPERATOR_COMPARE", 7);
        OPERATOR_COMPARE = expressNodeType8;
        ExpressNodeType expressNodeType9 = new ExpressNodeType("OPERATOR_AND", 8);
        OPERATOR_AND = expressNodeType9;
        ExpressNodeType expressNodeType10 = new ExpressNodeType("OPERATOR_OR", 9);
        OPERATOR_OR = expressNodeType10;
        ExpressNodeType expressNodeType11 = new ExpressNodeType("PARAM", 10);
        PARAM = expressNodeType11;
        ExpressNodeType[] expressNodeTypeArr = {expressNodeType, expressNodeType2, expressNodeType3, expressNodeType4, expressNodeType5, expressNodeType6, expressNodeType7, expressNodeType8, expressNodeType9, expressNodeType10, expressNodeType11};
        $VALUES = expressNodeTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(expressNodeTypeArr);
    }

    public static ExpressNodeType valueOf(String str) {
        return (ExpressNodeType) Enum.valueOf(ExpressNodeType.class, str);
    }

    public ExpressNodeType(String str, int i) {
    }
}
