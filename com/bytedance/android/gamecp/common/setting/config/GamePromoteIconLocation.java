package com.bytedance.android.gamecp.common.setting.config;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes32.dex */
public final class GamePromoteIconLocation {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GamePromoteIconLocation[] $VALUES;
    public static final GamePromoteIconLocation GAME_DETAIL_ICON;
    public static final GamePromoteIconLocation GAME_DETAIL_INTRO_HORIZONTAL;
    public static final GamePromoteIconLocation GAME_DETAIL_INTRO_VERTICAL;
    public static final GamePromoteIconLocation GAME_PROMOTE_ICON;
    public final String location;

    public static EnumEntries<GamePromoteIconLocation> getEntries() {
        return $ENTRIES;
    }

    public final String getLocation() {
        return this.location;
    }

    public static GamePromoteIconLocation[] values() {
        return (GamePromoteIconLocation[]) $VALUES.clone();
    }

    static {
        GamePromoteIconLocation gamePromoteIconLocation = new GamePromoteIconLocation("GAME_PROMOTE_ICON", 0, "game_promote_icon");
        GAME_PROMOTE_ICON = gamePromoteIconLocation;
        GamePromoteIconLocation gamePromoteIconLocation2 = new GamePromoteIconLocation("GAME_DETAIL_INTRO_VERTICAL", 1, "game_detail_intro_vertical");
        GAME_DETAIL_INTRO_VERTICAL = gamePromoteIconLocation2;
        GamePromoteIconLocation gamePromoteIconLocation3 = new GamePromoteIconLocation("GAME_DETAIL_INTRO_HORIZONTAL", 2, "game_detail_intro_horizontal");
        GAME_DETAIL_INTRO_HORIZONTAL = gamePromoteIconLocation3;
        GamePromoteIconLocation gamePromoteIconLocation4 = new GamePromoteIconLocation("GAME_DETAIL_ICON", 3, "game_detail_icon");
        GAME_DETAIL_ICON = gamePromoteIconLocation4;
        GamePromoteIconLocation[] gamePromoteIconLocationArr = {gamePromoteIconLocation, gamePromoteIconLocation2, gamePromoteIconLocation3, gamePromoteIconLocation4};
        $VALUES = gamePromoteIconLocationArr;
        $ENTRIES = EnumEntriesKt.enumEntries(gamePromoteIconLocationArr);
    }

    public static GamePromoteIconLocation valueOf(String str) {
        return (GamePromoteIconLocation) Enum.valueOf(GamePromoteIconLocation.class, str);
    }

    public GamePromoteIconLocation(String str, int i, String str2) {
        this.location = str2;
    }
}
