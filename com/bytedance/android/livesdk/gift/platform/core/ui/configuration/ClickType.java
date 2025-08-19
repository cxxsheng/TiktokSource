package com.bytedance.android.livesdk.gift.platform.core.ui.configuration;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class ClickType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ClickType[] $VALUES;
    public static final ClickType CloseButton;
    public static final ClickType EffectGame;
    public static final ClickType NormalGiftEffectSwitch;
    public static final ClickType RoleSkill;
    public static final ClickType StickerGiftEffectSwitch;
    public static final ClickType StickerInfoDialog;
    public final String value;

    public static EnumEntries<ClickType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static ClickType[] values() {
        return (ClickType[]) $VALUES.clone();
    }

    static {
        ClickType clickType = new ClickType("NormalGiftEffectSwitch", 0, "gift_effects_setting_switch");
        NormalGiftEffectSwitch = clickType;
        ClickType clickType2 = new ClickType("StickerGiftEffectSwitch", 1, "face_gift_setting_switch");
        StickerGiftEffectSwitch = clickType2;
        ClickType clickType3 = new ClickType("CloseButton", 2, "close_btn");
        CloseButton = clickType3;
        ClickType clickType4 = new ClickType("StickerInfoDialog", 3, "face_gift_introduce");
        StickerInfoDialog = clickType4;
        ClickType clickType5 = new ClickType("EffectGame", 4, "receive_game_gift");
        EffectGame = clickType5;
        ClickType clickType6 = new ClickType("RoleSkill", 5, "role_skill_effect");
        RoleSkill = clickType6;
        ClickType[] clickTypeArr = {clickType, clickType2, clickType3, clickType4, clickType5, clickType6};
        $VALUES = clickTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(clickTypeArr);
    }

    public static ClickType valueOf(String str) {
        return (ClickType) Enum.valueOf(ClickType.class, str);
    }

    public ClickType(String str, int i, String str2) {
        this.value = str2;
    }
}
