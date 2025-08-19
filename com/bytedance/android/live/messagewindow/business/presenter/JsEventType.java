package com.bytedance.android.live.messagewindow.business.presenter;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class JsEventType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ JsEventType[] $VALUES;
    public static final JsEventType CLOSE_CARD;
    public static final JsEventType HIDE_CARD;
    public static final JsEventType SHOW_CARD;
    public final String desc;
    public final int value;

    public static EnumEntries<JsEventType> getEntries() {
        return $ENTRIES;
    }

    public static JsEventType[] values() {
        return (JsEventType[]) $VALUES.clone();
    }

    static {
        JsEventType jsEventType = new JsEventType("CLOSE_CARD", 0, 1, "关闭（销毁）卡片");
        CLOSE_CARD = jsEventType;
        JsEventType jsEventType2 = new JsEventType("HIDE_CARD", 1, 2, "隐藏卡片");
        HIDE_CARD = jsEventType2;
        JsEventType jsEventType3 = new JsEventType("SHOW_CARD", 2, 3, "展示卡片");
        SHOW_CARD = jsEventType3;
        JsEventType[] jsEventTypeArr = {jsEventType, jsEventType2, jsEventType3};
        $VALUES = jsEventTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(jsEventTypeArr);
    }

    public static JsEventType valueOf(String str) {
        return (JsEventType) Enum.valueOf(JsEventType.class, str);
    }

    public JsEventType(String str, int i, int i2, String str2) {
        this.value = i2;
        this.desc = str2;
    }
}
