package com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.datamodel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class DirectCardClickEvent {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DirectCardClickEvent[] $VALUES;
    public static final DirectCardClickEvent DISLIKE;
    public static final DirectCardClickEvent ENTER_GAME;
    public static final DirectCardClickEvent ENTER_GAME_BUTTON;
    public static final DirectCardClickEvent NONE;
    public static final DirectCardClickEvent UNSUBSCRIBE;
    public final int value;

    public static EnumEntries<DirectCardClickEvent> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static DirectCardClickEvent[] values() {
        return (DirectCardClickEvent[]) $VALUES.clone();
    }

    static {
        DirectCardClickEvent directCardClickEvent = new DirectCardClickEvent("NONE", 0, 0);
        NONE = directCardClickEvent;
        DirectCardClickEvent directCardClickEvent2 = new DirectCardClickEvent("UNSUBSCRIBE", 1, 1);
        UNSUBSCRIBE = directCardClickEvent2;
        DirectCardClickEvent directCardClickEvent3 = new DirectCardClickEvent("ENTER_GAME", 2, 2);
        ENTER_GAME = directCardClickEvent3;
        DirectCardClickEvent directCardClickEvent4 = new DirectCardClickEvent("ENTER_GAME_BUTTON", 3, 3);
        ENTER_GAME_BUTTON = directCardClickEvent4;
        DirectCardClickEvent directCardClickEvent5 = new DirectCardClickEvent("DISLIKE", 4, 4);
        DISLIKE = directCardClickEvent5;
        DirectCardClickEvent[] directCardClickEventArr = {directCardClickEvent, directCardClickEvent2, directCardClickEvent3, directCardClickEvent4, directCardClickEvent5};
        $VALUES = directCardClickEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(directCardClickEventArr);
    }

    public static DirectCardClickEvent valueOf(String str) {
        return (DirectCardClickEvent) Enum.valueOf(DirectCardClickEvent.class, str);
    }

    public DirectCardClickEvent(String str, int i, int i2) {
        this.value = i2;
    }
}
