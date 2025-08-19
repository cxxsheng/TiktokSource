package com.bytedance.android.live.liveinteract.voicechat.emoji.icon;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class IconFilterFactory$Receiver {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IconFilterFactory$Receiver[] $VALUES;
    public static final IconFilterFactory$Receiver AI_GUEST;
    public static final IconFilterFactory$Receiver ANCHOR;
    public static final IconFilterFactory$Receiver ANONYMOUS;
    public static final IconFilterFactory$Receiver MYSTERY;
    public static final IconFilterFactory$Receiver NORMAL;

    public static EnumEntries<IconFilterFactory$Receiver> getEntries() {
        return $ENTRIES;
    }

    public static IconFilterFactory$Receiver[] values() {
        return (IconFilterFactory$Receiver[]) $VALUES.clone();
    }

    static {
        IconFilterFactory$Receiver iconFilterFactory$Receiver = new IconFilterFactory$Receiver("NORMAL", 0);
        NORMAL = iconFilterFactory$Receiver;
        IconFilterFactory$Receiver iconFilterFactory$Receiver2 = new IconFilterFactory$Receiver("MYSTERY", 1);
        MYSTERY = iconFilterFactory$Receiver2;
        IconFilterFactory$Receiver iconFilterFactory$Receiver3 = new IconFilterFactory$Receiver("ANONYMOUS", 2);
        ANONYMOUS = iconFilterFactory$Receiver3;
        IconFilterFactory$Receiver iconFilterFactory$Receiver4 = new IconFilterFactory$Receiver("ANCHOR", 3);
        ANCHOR = iconFilterFactory$Receiver4;
        IconFilterFactory$Receiver iconFilterFactory$Receiver5 = new IconFilterFactory$Receiver("AI_GUEST", 4);
        AI_GUEST = iconFilterFactory$Receiver5;
        IconFilterFactory$Receiver[] iconFilterFactory$ReceiverArr = {iconFilterFactory$Receiver, iconFilterFactory$Receiver2, iconFilterFactory$Receiver3, iconFilterFactory$Receiver4, iconFilterFactory$Receiver5};
        $VALUES = iconFilterFactory$ReceiverArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iconFilterFactory$ReceiverArr);
    }

    public static IconFilterFactory$Receiver valueOf(String str) {
        return (IconFilterFactory$Receiver) Enum.valueOf(IconFilterFactory$Receiver.class, str);
    }

    public IconFilterFactory$Receiver(String str, int i) {
    }
}
