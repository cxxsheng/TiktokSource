package com.bytedance.android.gamecp.business.orderdownload.order.constant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class GameOrderConstant$TAG {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GameOrderConstant$TAG[] $VALUES;
    public static final GameOrderConstant$TAG TAG_ORDER_UPDATE;
    public final String tag = "order_update";

    public static EnumEntries<GameOrderConstant$TAG> getEntries() {
        return $ENTRIES;
    }

    public final String getTag() {
        return this.tag;
    }

    public static GameOrderConstant$TAG[] values() {
        return (GameOrderConstant$TAG[]) $VALUES.clone();
    }

    static {
        GameOrderConstant$TAG gameOrderConstant$TAG = new GameOrderConstant$TAG();
        TAG_ORDER_UPDATE = gameOrderConstant$TAG;
        GameOrderConstant$TAG[] gameOrderConstant$TAGArr = {gameOrderConstant$TAG};
        $VALUES = gameOrderConstant$TAGArr;
        $ENTRIES = EnumEntriesKt.enumEntries(gameOrderConstant$TAGArr);
    }

    public static GameOrderConstant$TAG valueOf(String str) {
        return (GameOrderConstant$TAG) Enum.valueOf(GameOrderConstant$TAG.class, str);
    }
}
