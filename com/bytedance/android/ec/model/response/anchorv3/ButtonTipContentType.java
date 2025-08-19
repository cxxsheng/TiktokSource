package com.bytedance.android.ec.model.response.anchorv3;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class ButtonTipContentType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ButtonTipContentType[] $VALUES;
    public final int contentType;
    public static final ButtonTipContentType PURE_TEXT = new ButtonTipContentType("PURE_TEXT", 0, 1);
    public static final ButtonTipContentType COUNTDOWN_TO_END_TIME = new ButtonTipContentType("COUNTDOWN_TO_END_TIME", 1, 2);
    public static final ButtonTipContentType COUNTDOWN_TO_BEGIN_TIME = new ButtonTipContentType("COUNTDOWN_TO_BEGIN_TIME", 2, 3);

    public static final /* synthetic */ ButtonTipContentType[] $values() {
        return new ButtonTipContentType[]{PURE_TEXT, COUNTDOWN_TO_END_TIME, COUNTDOWN_TO_BEGIN_TIME};
    }

    public static EnumEntries<ButtonTipContentType> getEntries() {
        return $ENTRIES;
    }

    public final int getContentType() {
        return this.contentType;
    }

    public static ButtonTipContentType[] values() {
        return (ButtonTipContentType[]) $VALUES.clone();
    }

    static {
        ButtonTipContentType[] buttonTipContentTypeArr$values = $values();
        $VALUES = buttonTipContentTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(buttonTipContentTypeArr$values);
    }

    public static ButtonTipContentType valueOf(String str) {
        return (ButtonTipContentType) Enum.valueOf(ButtonTipContentType.class, str);
    }

    public ButtonTipContentType(String str, int i, int i2) {
        this.contentType = i2;
    }
}
