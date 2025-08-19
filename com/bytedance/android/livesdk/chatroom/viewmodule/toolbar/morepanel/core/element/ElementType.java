package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.morepanel.core.element;

import X.C1868207Dh;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes34.dex */
public final class ElementType {
    public static final /* synthetic */ ElementType[] $VALUES;
    public static final ElementType Basic;
    public static final ElementType BottomSpace;
    public static final ElementType Extend;
    public static final ElementType ShareIM;
    public static final ElementType SimpleDivider;
    public static final ElementType Toolbar;
    public static final ElementType Unknown;
    public final String desc;
    public final int id;

    public final String getDesc() {
        return this.desc;
    }

    public final int getId() {
        return this.id;
    }

    public static ElementType[] values() {
        return (ElementType[]) $VALUES.clone();
    }

    static {
        int i;
        ElementType elementType = new ElementType("Unknown", 0, -1998, "未知类型");
        Unknown = elementType;
        ElementType elementType2 = new ElementType("Basic", 1, 1, "基础功能块， 横向可滑动");
        Basic = elementType2;
        ElementType elementType3 = new ElementType("Extend", 2, 2, "扩展块，横向可滑动");
        Extend = elementType3;
        ElementType elementType4 = new ElementType("ShareIM", 3, 3, "分享行");
        ShareIM = elementType4;
        C1868207Dh c1868207Dh = C1868207Dh.LIZ;
        synchronized (c1868207Dh) {
            int i2 = C1868207Dh.LIZIZ;
            i = i2 + 1000;
            C1868207Dh.LIZIZ = i2 + 1;
        }
        ElementType elementType5 = new ElementType("Toolbar", 4, i, "toolbar区");
        Toolbar = elementType5;
        ElementType elementType6 = new ElementType("SimpleDivider", 5, c1868207Dh.LIZ(), "简单的————————————分割线");
        SimpleDivider = elementType6;
        ElementType elementType7 = new ElementType("BottomSpace", 6, c1868207Dh.LIZ(), "底部的间距");
        BottomSpace = elementType7;
        $VALUES = new ElementType[]{elementType, elementType2, elementType3, elementType4, elementType5, elementType6, elementType7};
    }

    public static ElementType valueOf(String str) {
        return (ElementType) Enum.valueOf(ElementType.class, str);
    }

    public ElementType(String str, int i, int i2, String str2) {
        this.id = i2;
        this.desc = str2;
    }
}
