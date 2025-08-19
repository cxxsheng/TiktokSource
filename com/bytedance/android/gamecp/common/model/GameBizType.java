package com.bytedance.android.gamecp.common.model;

import X.C120D;
import X.C120E;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class GameBizType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GameBizType[] $VALUES;
    public static final C120E Companion;
    public static final GameBizType Enterprise;
    public static final GameBizType GAMECP;
    public static final GameBizType None;
    public static final GameBizType STAR;
    public final int type;
    public Integer value;

    public static EnumEntries<GameBizType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public final Integer getValue() {
        return this.value;
    }

    public static GameBizType[] values() {
        return (GameBizType[]) $VALUES.clone();
    }

    public final String toTrackString() {
        int i = C120D.LIZ[ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return "comp";
                    }
                    throw new NoWhenBranchMatchedException();
                }
                return "star";
            }
            return "douyingame";
        }
        return String.valueOf(this.value);
    }

    static {
        GameBizType gameBizType = new GameBizType("None", 0, -1);
        None = gameBizType;
        GameBizType gameBizType2 = new GameBizType("GAMECP", 1, 0);
        GAMECP = gameBizType2;
        GameBizType gameBizType3 = new GameBizType("STAR", 2, 1);
        STAR = gameBizType3;
        GameBizType gameBizType4 = new GameBizType("Enterprise", 3, 2);
        Enterprise = gameBizType4;
        GameBizType[] gameBizTypeArr = {gameBizType, gameBizType2, gameBizType3, gameBizType4};
        $VALUES = gameBizTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(gameBizTypeArr);
        Companion = new C120E();
    }

    public final void setValue(Integer num) {
        this.value = num;
    }

    public static GameBizType valueOf(String str) {
        return (GameBizType) Enum.valueOf(GameBizType.class, str);
    }

    public GameBizType(String str, int i, int i2) {
        this.type = i2;
    }
}
