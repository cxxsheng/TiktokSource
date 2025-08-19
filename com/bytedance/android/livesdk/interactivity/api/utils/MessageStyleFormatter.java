package com.bytedance.android.livesdk.interactivity.api.utils;

import X.C1587780rJN;
import X.C2389191IXy;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS351S0000000_53;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final class MessageStyleFormatter {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(13));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(11));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(12));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(10));

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class StyleType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ StyleType[] $VALUES;
        public static final StyleType CHAT;
        public static final StyleType DEFAULT;
        public static final StyleType ENTER;
        public static final StyleType GIFT;
        public static final StyleType INTERACT;
        public static final StyleType RED_BOX;
        public static final StyleType SYSTEM;

        public static EnumEntries<StyleType> getEntries() {
            return $ENTRIES;
        }

        public static StyleType[] values() {
            return (StyleType[]) $VALUES.clone();
        }

        static {
            StyleType styleType = new StyleType("CHAT", 0);
            CHAT = styleType;
            StyleType styleType2 = new StyleType("GIFT", 1);
            GIFT = styleType2;
            StyleType styleType3 = new StyleType("INTERACT", 2);
            INTERACT = styleType3;
            StyleType styleType4 = new StyleType("SYSTEM", 3);
            SYSTEM = styleType4;
            StyleType styleType5 = new StyleType("DEFAULT", 4);
            DEFAULT = styleType5;
            StyleType styleType6 = new StyleType("ENTER", 5);
            ENTER = styleType6;
            StyleType styleType7 = new StyleType("RED_BOX", 6);
            RED_BOX = styleType7;
            StyleType[] styleTypeArr = {styleType, styleType2, styleType3, styleType4, styleType5, styleType6, styleType7};
            $VALUES = styleTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(styleTypeArr);
        }

        public static StyleType valueOf(String str) {
            return (StyleType) Enum.valueOf(StyleType.class, str);
        }

        public StyleType(String str, int i) {
        }
    }

    @JvmStatic
    public static final C1587780rJN LIZ(StyleType styleType, boolean z) {
        C2389191IXy c2389191IXy;
        if (z) {
            c2389191IXy = (C2389191IXy) LIZLLL.getValue();
        } else {
            c2389191IXy = (C2389191IXy) LIZJ.getValue();
        }
        HashMap<StyleType, C1587780rJN> map = c2389191IXy.LIZ;
        C1587780rJN c1587780rJN = map.get(styleType);
        if (c1587780rJN == null) {
            C1587780rJN c1587780rJN2 = map.get(StyleType.DEFAULT);
            Intrinsics.checkNotNull(c1587780rJN2);
            return c1587780rJN2;
        }
        return c1587780rJN;
    }
}
