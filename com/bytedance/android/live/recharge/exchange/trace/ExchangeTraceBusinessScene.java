package com.bytedance.android.live.recharge.exchange.trace;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ExchangeTraceBusinessScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ExchangeTraceBusinessScene[] $VALUES;
    public static final ExchangeTraceBusinessScene EXCHANGE_BUSINESS_SCENE_DIAMOND;
    public static final ExchangeTraceBusinessScene EXCHANGE_BUSINESS_SCENE_EXCHANGE_JSB_COMMON;
    public static final ExchangeTraceBusinessScene EXCHANGE_BUSINESS_SCENE_UNKNOWN;
    public final int value;

    public static EnumEntries<ExchangeTraceBusinessScene> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ExchangeTraceBusinessScene[] values() {
        return (ExchangeTraceBusinessScene[]) $VALUES.clone();
    }

    static {
        ExchangeTraceBusinessScene exchangeTraceBusinessScene = new ExchangeTraceBusinessScene("EXCHANGE_BUSINESS_SCENE_UNKNOWN", 0, -1);
        EXCHANGE_BUSINESS_SCENE_UNKNOWN = exchangeTraceBusinessScene;
        ExchangeTraceBusinessScene exchangeTraceBusinessScene2 = new ExchangeTraceBusinessScene("EXCHANGE_BUSINESS_SCENE_DIAMOND", 1, 1);
        EXCHANGE_BUSINESS_SCENE_DIAMOND = exchangeTraceBusinessScene2;
        ExchangeTraceBusinessScene exchangeTraceBusinessScene3 = new ExchangeTraceBusinessScene("EXCHANGE_BUSINESS_SCENE_EXCHANGE_JSB_COMMON", 2, 6);
        EXCHANGE_BUSINESS_SCENE_EXCHANGE_JSB_COMMON = exchangeTraceBusinessScene3;
        ExchangeTraceBusinessScene[] exchangeTraceBusinessSceneArr = {exchangeTraceBusinessScene, exchangeTraceBusinessScene2, exchangeTraceBusinessScene3};
        $VALUES = exchangeTraceBusinessSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(exchangeTraceBusinessSceneArr);
    }

    public static ExchangeTraceBusinessScene valueOf(String str) {
        return (ExchangeTraceBusinessScene) Enum.valueOf(ExchangeTraceBusinessScene.class, str);
    }

    public ExchangeTraceBusinessScene(String str, int i, int i2) {
        this.value = i2;
    }
}
