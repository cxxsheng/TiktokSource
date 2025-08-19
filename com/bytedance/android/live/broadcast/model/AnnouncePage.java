package com.bytedance.android.live.broadcast.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class AnnouncePage {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AnnouncePage[] $VALUES;
    public static final AnnouncePage CREATE;
    public static final AnnouncePage LIST;
    public static final AnnouncePage UPDATE;

    public static EnumEntries<AnnouncePage> getEntries() {
        return $ENTRIES;
    }

    public static AnnouncePage[] values() {
        return (AnnouncePage[]) $VALUES.clone();
    }

    static {
        AnnouncePage announcePage = new AnnouncePage("LIST", 0);
        LIST = announcePage;
        AnnouncePage announcePage2 = new AnnouncePage("CREATE", 1);
        CREATE = announcePage2;
        AnnouncePage announcePage3 = new AnnouncePage("UPDATE", 2);
        UPDATE = announcePage3;
        AnnouncePage[] announcePageArr = {announcePage, announcePage2, announcePage3};
        $VALUES = announcePageArr;
        $ENTRIES = EnumEntriesKt.enumEntries(announcePageArr);
    }

    public static AnnouncePage valueOf(String str) {
        return (AnnouncePage) Enum.valueOf(AnnouncePage.class, str);
    }

    public AnnouncePage(String str, int i) {
    }
}
