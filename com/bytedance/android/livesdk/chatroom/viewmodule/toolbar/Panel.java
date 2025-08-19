package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class Panel {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Panel[] $VALUES;
    public static final Panel BEAUTY;
    public static final Panel MORE;

    public static EnumEntries<Panel> getEntries() {
        return $ENTRIES;
    }

    public static Panel[] values() {
        return (Panel[]) $VALUES.clone();
    }

    static {
        Panel panel = new Panel("MORE", 0);
        MORE = panel;
        Panel panel2 = new Panel("BEAUTY", 1);
        BEAUTY = panel2;
        Panel[] panelArr = {panel, panel2};
        $VALUES = panelArr;
        $ENTRIES = EnumEntriesKt.enumEntries(panelArr);
    }

    public static Panel valueOf(String str) {
        return (Panel) Enum.valueOf(Panel.class, str);
    }

    public Panel(String str, int i) {
    }
}
