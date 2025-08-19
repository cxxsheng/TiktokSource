package com.bytedance.android.gamecp.business.orderdownload.order.constant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class GameOrderConstant$RESERVE_TYPE {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GameOrderConstant$RESERVE_TYPE[] $VALUES;
    public static final GameOrderConstant$RESERVE_TYPE ORDER_DOWNLOAD;
    public static final GameOrderConstant$RESERVE_TYPE ORDER_UPDATE;
    public final int type;

    public static EnumEntries<GameOrderConstant$RESERVE_TYPE> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static GameOrderConstant$RESERVE_TYPE[] values() {
        return (GameOrderConstant$RESERVE_TYPE[]) $VALUES.clone();
    }

    static {
        GameOrderConstant$RESERVE_TYPE gameOrderConstant$RESERVE_TYPE = new GameOrderConstant$RESERVE_TYPE("ORDER_DOWNLOAD", 0, 1);
        ORDER_DOWNLOAD = gameOrderConstant$RESERVE_TYPE;
        GameOrderConstant$RESERVE_TYPE gameOrderConstant$RESERVE_TYPE2 = new GameOrderConstant$RESERVE_TYPE("ORDER_UPDATE", 1, 2);
        ORDER_UPDATE = gameOrderConstant$RESERVE_TYPE2;
        GameOrderConstant$RESERVE_TYPE[] gameOrderConstant$RESERVE_TYPEArr = {gameOrderConstant$RESERVE_TYPE, gameOrderConstant$RESERVE_TYPE2};
        $VALUES = gameOrderConstant$RESERVE_TYPEArr;
        $ENTRIES = EnumEntriesKt.enumEntries(gameOrderConstant$RESERVE_TYPEArr);
    }

    public static GameOrderConstant$RESERVE_TYPE valueOf(String str) {
        return (GameOrderConstant$RESERVE_TYPE) Enum.valueOf(GameOrderConstant$RESERVE_TYPE.class, str);
    }

    public GameOrderConstant$RESERVE_TYPE(String str, int i, int i2) {
        this.type = i2;
    }
}
