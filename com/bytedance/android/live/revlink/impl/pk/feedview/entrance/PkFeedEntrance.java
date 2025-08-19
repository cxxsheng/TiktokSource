package com.bytedance.android.live.revlink.impl.pk.feedview.entrance;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class PkFeedEntrance {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PkFeedEntrance[] $VALUES;
    public static final PkFeedEntrance FullCard;
    public static final PkFeedEntrance ImCardLive;
    public static final PkFeedEntrance SearchCard;

    public static EnumEntries<PkFeedEntrance> getEntries() {
        return $ENTRIES;
    }

    public static PkFeedEntrance[] values() {
        return (PkFeedEntrance[]) $VALUES.clone();
    }

    static {
        PkFeedEntrance pkFeedEntrance = new PkFeedEntrance("ImCardLive", 0);
        ImCardLive = pkFeedEntrance;
        PkFeedEntrance pkFeedEntrance2 = new PkFeedEntrance("SearchCard", 1);
        SearchCard = pkFeedEntrance2;
        PkFeedEntrance pkFeedEntrance3 = new PkFeedEntrance("FullCard", 2);
        FullCard = pkFeedEntrance3;
        PkFeedEntrance[] pkFeedEntranceArr = {pkFeedEntrance, pkFeedEntrance2, pkFeedEntrance3};
        $VALUES = pkFeedEntranceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pkFeedEntranceArr);
    }

    public static PkFeedEntrance valueOf(String str) {
        return (PkFeedEntrance) Enum.valueOf(PkFeedEntrance.class, str);
    }

    public PkFeedEntrance(String str, int i) {
    }
}
