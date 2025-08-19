package com.bytedance.android.gamecp.business.gamedetail.page.root;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes30.dex */
public final class GameDetailPreRequestTriggerFrom {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GameDetailPreRequestTriggerFrom[] $VALUES;
    public static final GameDetailPreRequestTriggerFrom AI;
    public static final GameDetailPreRequestTriggerFrom GAME_CROWD;
    public static final GameDetailPreRequestTriggerFrom SELF;
    public final String key;

    public static EnumEntries<GameDetailPreRequestTriggerFrom> getEntries() {
        return $ENTRIES;
    }

    public final String getKey() {
        return this.key;
    }

    public static GameDetailPreRequestTriggerFrom[] values() {
        return (GameDetailPreRequestTriggerFrom[]) $VALUES.clone();
    }

    static {
        GameDetailPreRequestTriggerFrom gameDetailPreRequestTriggerFrom = new GameDetailPreRequestTriggerFrom("GAME_CROWD", 0, "circled_cache");
        GAME_CROWD = gameDetailPreRequestTriggerFrom;
        GameDetailPreRequestTriggerFrom gameDetailPreRequestTriggerFrom2 = new GameDetailPreRequestTriggerFrom("AI", 1, "ai_cache");
        AI = gameDetailPreRequestTriggerFrom2;
        GameDetailPreRequestTriggerFrom gameDetailPreRequestTriggerFrom3 = new GameDetailPreRequestTriggerFrom("SELF", 2, "self_cache");
        SELF = gameDetailPreRequestTriggerFrom3;
        GameDetailPreRequestTriggerFrom[] gameDetailPreRequestTriggerFromArr = {gameDetailPreRequestTriggerFrom, gameDetailPreRequestTriggerFrom2, gameDetailPreRequestTriggerFrom3};
        $VALUES = gameDetailPreRequestTriggerFromArr;
        $ENTRIES = EnumEntriesKt.enumEntries(gameDetailPreRequestTriggerFromArr);
    }

    public static GameDetailPreRequestTriggerFrom valueOf(String str) {
        return (GameDetailPreRequestTriggerFrom) Enum.valueOf(GameDetailPreRequestTriggerFrom.class, str);
    }

    public GameDetailPreRequestTriggerFrom(String str, int i, String str2) {
        this.key = str2;
    }
}
