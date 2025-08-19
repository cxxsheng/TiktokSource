package com.bytedance.android.livesdk.gift.platform.core.ui.configuration;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class GiftEffectSwitchConfigType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GiftEffectSwitchConfigType[] $VALUES;
    public static final GiftEffectSwitchConfigType EffectGame;
    public static final GiftEffectSwitchConfigType NormalGiftSwitch;
    public static final GiftEffectSwitchConfigType SoundAndVibrationSwitch;
    public static final GiftEffectSwitchConfigType StickerGiftSwitch;

    public static EnumEntries<GiftEffectSwitchConfigType> getEntries() {
        return $ENTRIES;
    }

    public static GiftEffectSwitchConfigType[] values() {
        return (GiftEffectSwitchConfigType[]) $VALUES.clone();
    }

    static {
        GiftEffectSwitchConfigType giftEffectSwitchConfigType = new GiftEffectSwitchConfigType("NormalGiftSwitch", 0);
        NormalGiftSwitch = giftEffectSwitchConfigType;
        GiftEffectSwitchConfigType giftEffectSwitchConfigType2 = new GiftEffectSwitchConfigType("StickerGiftSwitch", 1);
        StickerGiftSwitch = giftEffectSwitchConfigType2;
        GiftEffectSwitchConfigType giftEffectSwitchConfigType3 = new GiftEffectSwitchConfigType("SoundAndVibrationSwitch", 2);
        SoundAndVibrationSwitch = giftEffectSwitchConfigType3;
        GiftEffectSwitchConfigType giftEffectSwitchConfigType4 = new GiftEffectSwitchConfigType("EffectGame", 3);
        EffectGame = giftEffectSwitchConfigType4;
        GiftEffectSwitchConfigType[] giftEffectSwitchConfigTypeArr = {giftEffectSwitchConfigType, giftEffectSwitchConfigType2, giftEffectSwitchConfigType3, giftEffectSwitchConfigType4};
        $VALUES = giftEffectSwitchConfigTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(giftEffectSwitchConfigTypeArr);
    }

    public static GiftEffectSwitchConfigType valueOf(String str) {
        return (GiftEffectSwitchConfigType) Enum.valueOf(GiftEffectSwitchConfigType.class, str);
    }

    public GiftEffectSwitchConfigType(String str, int i) {
    }
}
