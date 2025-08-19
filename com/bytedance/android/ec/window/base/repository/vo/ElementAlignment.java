package com.bytedance.android.ec.window.base.repository.vo;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class ElementAlignment {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ElementAlignment[] $VALUES;
    public static final ElementAlignment CENTER;
    public static final ElementAlignment LEADING;
    public static final ElementAlignment TRAILING;
    public final int type;

    public static EnumEntries<ElementAlignment> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static ElementAlignment[] values() {
        return (ElementAlignment[]) $VALUES.clone();
    }

    static {
        ElementAlignment elementAlignment = new ElementAlignment("LEADING", 0, 0);
        LEADING = elementAlignment;
        ElementAlignment elementAlignment2 = new ElementAlignment("CENTER", 1, 1);
        CENTER = elementAlignment2;
        ElementAlignment elementAlignment3 = new ElementAlignment("TRAILING", 2, 2);
        TRAILING = elementAlignment3;
        ElementAlignment[] elementAlignmentArr = {elementAlignment, elementAlignment2, elementAlignment3};
        $VALUES = elementAlignmentArr;
        $ENTRIES = EnumEntriesKt.enumEntries(elementAlignmentArr);
    }

    public static ElementAlignment valueOf(String str) {
        return (ElementAlignment) Enum.valueOf(ElementAlignment.class, str);
    }

    public ElementAlignment(String str, int i, int i2) {
        this.type = i2;
    }
}
