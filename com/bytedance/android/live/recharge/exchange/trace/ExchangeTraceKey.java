package com.bytedance.android.live.recharge.exchange.trace;

import com.bytedance.scene.Scene;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes39.dex */
public final class ExchangeTraceKey {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ExchangeTraceKey[] $VALUES;
    public static final ExchangeTraceKey KEY_BUSINESS_SCENE;
    public static final ExchangeTraceKey KEY_CASH_COUNT;
    public static final ExchangeTraceKey KEY_CHARGE_REASON;
    public static final ExchangeTraceKey KEY_CHARGE_SCENE;
    public static final ExchangeTraceKey KEY_DIAMOND_COUNT;
    public static final ExchangeTraceKey KEY_EXCHANGE_SCENE;
    public static final ExchangeTraceKey KEY_EXCHANGE_SWITCH_OPT;
    public static final ExchangeTraceKey KEY_GIFT_ID;
    public static final ExchangeTraceKey KEY_GIFT_SHOW_FROM;
    public static final ExchangeTraceKey KEY_GIFT_SOURCE;
    public static final ExchangeTraceKey KEY_GOLD_COUNT;
    public static final ExchangeTraceKey KEY_IS_AUTO_EXCHANGE;
    public static final ExchangeTraceKey KEY_IS_COMBINE_EXCHANGE;
    public static final ExchangeTraceKey KEY_IS_LACK_DIAMOND_DIALOG;
    public static final ExchangeTraceKey KEY_REQUEST_PAGE;
    public final String value;

    public static EnumEntries<ExchangeTraceKey> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static ExchangeTraceKey[] values() {
        return (ExchangeTraceKey[]) $VALUES.clone();
    }

    static {
        ExchangeTraceKey exchangeTraceKey = new ExchangeTraceKey("KEY_BUSINESS_SCENE", 0, Scene.SCENE_SERVICE);
        KEY_BUSINESS_SCENE = exchangeTraceKey;
        ExchangeTraceKey exchangeTraceKey2 = new ExchangeTraceKey("KEY_EXCHANGE_SCENE", 1, "exchange_scene");
        KEY_EXCHANGE_SCENE = exchangeTraceKey2;
        ExchangeTraceKey exchangeTraceKey3 = new ExchangeTraceKey("KEY_IS_AUTO_EXCHANGE", 2, "is_auto_exchange");
        KEY_IS_AUTO_EXCHANGE = exchangeTraceKey3;
        ExchangeTraceKey exchangeTraceKey4 = new ExchangeTraceKey("KEY_EXCHANGE_SWITCH_OPT", 3, "exchange_switch_opt");
        KEY_EXCHANGE_SWITCH_OPT = exchangeTraceKey4;
        ExchangeTraceKey exchangeTraceKey5 = new ExchangeTraceKey("KEY_IS_COMBINE_EXCHANGE", 4, "is_combine_exchange");
        KEY_IS_COMBINE_EXCHANGE = exchangeTraceKey5;
        ExchangeTraceKey exchangeTraceKey6 = new ExchangeTraceKey("KEY_DIAMOND_COUNT", 5, "diamond_count");
        KEY_DIAMOND_COUNT = exchangeTraceKey6;
        ExchangeTraceKey exchangeTraceKey7 = new ExchangeTraceKey("KEY_GIFT_ID", 6, "gift_id");
        KEY_GIFT_ID = exchangeTraceKey7;
        ExchangeTraceKey exchangeTraceKey8 = new ExchangeTraceKey("KEY_IS_LACK_DIAMOND_DIALOG", 7, "is_lack_diamond_dialog");
        KEY_IS_LACK_DIAMOND_DIALOG = exchangeTraceKey8;
        ExchangeTraceKey exchangeTraceKey9 = new ExchangeTraceKey("KEY_GOLD_COUNT", 8, "gold_count");
        KEY_GOLD_COUNT = exchangeTraceKey9;
        ExchangeTraceKey exchangeTraceKey10 = new ExchangeTraceKey("KEY_CASH_COUNT", 9, "cash_count");
        KEY_CASH_COUNT = exchangeTraceKey10;
        ExchangeTraceKey exchangeTraceKey11 = new ExchangeTraceKey("KEY_GIFT_SOURCE", 10, "gift_source");
        KEY_GIFT_SOURCE = exchangeTraceKey11;
        ExchangeTraceKey exchangeTraceKey12 = new ExchangeTraceKey("KEY_GIFT_SHOW_FROM", 11, "gift_show_from");
        KEY_GIFT_SHOW_FROM = exchangeTraceKey12;
        ExchangeTraceKey exchangeTraceKey13 = new ExchangeTraceKey("KEY_REQUEST_PAGE", 12, "request_page");
        KEY_REQUEST_PAGE = exchangeTraceKey13;
        ExchangeTraceKey exchangeTraceKey14 = new ExchangeTraceKey("KEY_CHARGE_REASON", 13, "charge_reason");
        KEY_CHARGE_REASON = exchangeTraceKey14;
        ExchangeTraceKey exchangeTraceKey15 = new ExchangeTraceKey("KEY_CHARGE_SCENE", 14, "charge_scene");
        KEY_CHARGE_SCENE = exchangeTraceKey15;
        ExchangeTraceKey[] exchangeTraceKeyArr = {exchangeTraceKey, exchangeTraceKey2, exchangeTraceKey3, exchangeTraceKey4, exchangeTraceKey5, exchangeTraceKey6, exchangeTraceKey7, exchangeTraceKey8, exchangeTraceKey9, exchangeTraceKey10, exchangeTraceKey11, exchangeTraceKey12, exchangeTraceKey13, exchangeTraceKey14, exchangeTraceKey15};
        $VALUES = exchangeTraceKeyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(exchangeTraceKeyArr);
    }

    public static ExchangeTraceKey valueOf(String str) {
        return (ExchangeTraceKey) Enum.valueOf(ExchangeTraceKey.class, str);
    }

    public ExchangeTraceKey(String str, int i, String str2) {
        this.value = str2;
    }
}
