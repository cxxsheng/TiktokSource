package com.bytedance.android.live.broadcast.api.gamepromote;

import X.C0UMA;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class GameBizMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GameBizMode[] $VALUES;
    public static final GameBizMode CPA;
    public static final GameBizMode CPC;
    public static final GameBizMode CPS;
    public static final C0UMA Companion;
    public static final GameBizMode POI;
    public static final GameBizMode SALARY;
    public final long mode;

    public static EnumEntries<GameBizMode> getEntries() {
        return $ENTRIES;
    }

    public final long getMode() {
        return this.mode;
    }

    public static GameBizMode[] values() {
        return (GameBizMode[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0UMA] */
    static {
        GameBizMode gameBizMode = new GameBizMode("CPS", 0, 0L);
        CPS = gameBizMode;
        GameBizMode gameBizMode2 = new GameBizMode("CPA", 1, 1L);
        CPA = gameBizMode2;
        GameBizMode gameBizMode3 = new GameBizMode("SALARY", 2, 2L);
        SALARY = gameBizMode3;
        GameBizMode gameBizMode4 = new GameBizMode("POI", 3, 3L);
        POI = gameBizMode4;
        GameBizMode gameBizMode5 = new GameBizMode("CPC", 4, 4L);
        CPC = gameBizMode5;
        GameBizMode[] gameBizModeArr = {gameBizMode, gameBizMode2, gameBizMode3, gameBizMode4, gameBizMode5};
        $VALUES = gameBizModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(gameBizModeArr);
        Companion = new Object() { // from class: X.0UMA
        };
    }

    public static GameBizMode valueOf(String str) {
        return (GameBizMode) Enum.valueOf(GameBizMode.class, str);
    }

    public GameBizMode(String str, int i, long j) {
        this.mode = j;
    }
}
