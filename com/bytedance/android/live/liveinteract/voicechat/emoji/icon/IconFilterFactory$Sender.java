package com.bytedance.android.live.liveinteract.voicechat.emoji.icon;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class IconFilterFactory$Sender {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IconFilterFactory$Sender[] $VALUES;
    public static final IconFilterFactory$Sender ADMIN;
    public static final IconFilterFactory$Sender ANCHOR;
    public static final IconFilterFactory$Sender GUEST;

    public static EnumEntries<IconFilterFactory$Sender> getEntries() {
        return $ENTRIES;
    }

    public static IconFilterFactory$Sender[] values() {
        return (IconFilterFactory$Sender[]) $VALUES.clone();
    }

    static {
        IconFilterFactory$Sender iconFilterFactory$Sender = new IconFilterFactory$Sender("ANCHOR", 0);
        ANCHOR = iconFilterFactory$Sender;
        IconFilterFactory$Sender iconFilterFactory$Sender2 = new IconFilterFactory$Sender("ADMIN", 1);
        ADMIN = iconFilterFactory$Sender2;
        IconFilterFactory$Sender iconFilterFactory$Sender3 = new IconFilterFactory$Sender("GUEST", 2);
        GUEST = iconFilterFactory$Sender3;
        IconFilterFactory$Sender[] iconFilterFactory$SenderArr = {iconFilterFactory$Sender, iconFilterFactory$Sender2, iconFilterFactory$Sender3};
        $VALUES = iconFilterFactory$SenderArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iconFilterFactory$SenderArr);
    }

    public static IconFilterFactory$Sender valueOf(String str) {
        return (IconFilterFactory$Sender) Enum.valueOf(IconFilterFactory$Sender.class, str);
    }

    public IconFilterFactory$Sender(String str, int i) {
    }
}
