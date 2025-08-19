package com.bytedance.android.gamecp.host_api.model;

import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class GamePromoteBizMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GamePromoteBizMode[] $VALUES;
    public static final GamePromoteBizMode BASE_SALARY;
    public static final GamePromoteBizMode BOUNTY;
    public static final GamePromoteBizMode CPS;
    public static final GamePromoteBizMode POI;
    public final String value;

    public static EnumEntries<GamePromoteBizMode> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static GamePromoteBizMode[] values() {
        return (GamePromoteBizMode[]) $VALUES.clone();
    }

    static {
        GamePromoteBizMode gamePromoteBizMode = new GamePromoteBizMode("CPS", 0, "0");
        CPS = gamePromoteBizMode;
        GamePromoteBizMode gamePromoteBizMode2 = new GamePromoteBizMode("BOUNTY", 1, ProfileManager.VERSION);
        BOUNTY = gamePromoteBizMode2;
        GamePromoteBizMode gamePromoteBizMode3 = new GamePromoteBizMode("BASE_SALARY", 2, "2");
        BASE_SALARY = gamePromoteBizMode3;
        GamePromoteBizMode gamePromoteBizMode4 = new GamePromoteBizMode("POI", 3, "3");
        POI = gamePromoteBizMode4;
        GamePromoteBizMode[] gamePromoteBizModeArr = {gamePromoteBizMode, gamePromoteBizMode2, gamePromoteBizMode3, gamePromoteBizMode4};
        $VALUES = gamePromoteBizModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(gamePromoteBizModeArr);
    }

    public static GamePromoteBizMode valueOf(String str) {
        return (GamePromoteBizMode) Enum.valueOf(GamePromoteBizMode.class, str);
    }

    public GamePromoteBizMode(String str, int i, String str2) {
        this.value = str2;
    }
}
