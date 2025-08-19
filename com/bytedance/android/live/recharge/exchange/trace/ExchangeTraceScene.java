package com.bytedance.android.live.recharge.exchange.trace;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ExchangeTraceScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ExchangeTraceScene[] $VALUES;
    public static final ExchangeTraceScene EXCHANGE_SCENE_COMBINE_PAY;
    public static final ExchangeTraceScene EXCHANGE_SCENE_EXCHANGE_DIALOG;
    public static final ExchangeTraceScene EXCHANGE_SCENE_UNKNOWN;
    public final int value;

    public static EnumEntries<ExchangeTraceScene> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ExchangeTraceScene[] values() {
        return (ExchangeTraceScene[]) $VALUES.clone();
    }

    static {
        ExchangeTraceScene exchangeTraceScene = new ExchangeTraceScene("EXCHANGE_SCENE_UNKNOWN", 0, -1);
        EXCHANGE_SCENE_UNKNOWN = exchangeTraceScene;
        ExchangeTraceScene exchangeTraceScene2 = new ExchangeTraceScene("EXCHANGE_SCENE_EXCHANGE_DIALOG", 1, 1);
        EXCHANGE_SCENE_EXCHANGE_DIALOG = exchangeTraceScene2;
        ExchangeTraceScene exchangeTraceScene3 = new ExchangeTraceScene("EXCHANGE_SCENE_COMBINE_PAY", 2, 5);
        EXCHANGE_SCENE_COMBINE_PAY = exchangeTraceScene3;
        ExchangeTraceScene[] exchangeTraceSceneArr = {exchangeTraceScene, exchangeTraceScene2, exchangeTraceScene3};
        $VALUES = exchangeTraceSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(exchangeTraceSceneArr);
    }

    public static ExchangeTraceScene valueOf(String str) {
        return (ExchangeTraceScene) Enum.valueOf(ExchangeTraceScene.class, str);
    }

    public ExchangeTraceScene(String str, int i, int i2) {
        this.value = i2;
    }
}
