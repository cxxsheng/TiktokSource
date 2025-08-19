package com.bytedance.android.live.recharge.util;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class GiftToRechargeParamsKey {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GiftToRechargeParamsKey[] $VALUES;
    public static final GiftToRechargeParamsKey KEY_GIFT_NO_BALANCE_SCENE;
    public static final GiftToRechargeParamsKey KEY_GIFT_PANEL_SESSION_ID;
    public static final GiftToRechargeParamsKey KEY_SEND_GIFT_CHARGE_REASON;
    public final String keyName;

    public static EnumEntries<GiftToRechargeParamsKey> getEntries() {
        return $ENTRIES;
    }

    public final String getKeyName() {
        return this.keyName;
    }

    public static GiftToRechargeParamsKey[] values() {
        return (GiftToRechargeParamsKey[]) $VALUES.clone();
    }

    static {
        GiftToRechargeParamsKey giftToRechargeParamsKey = new GiftToRechargeParamsKey("KEY_GIFT_NO_BALANCE_SCENE", 0, "gift_no_balance_scene");
        KEY_GIFT_NO_BALANCE_SCENE = giftToRechargeParamsKey;
        GiftToRechargeParamsKey giftToRechargeParamsKey2 = new GiftToRechargeParamsKey("KEY_SEND_GIFT_CHARGE_REASON", 1, "charge_reason");
        KEY_SEND_GIFT_CHARGE_REASON = giftToRechargeParamsKey2;
        GiftToRechargeParamsKey giftToRechargeParamsKey3 = new GiftToRechargeParamsKey("KEY_GIFT_PANEL_SESSION_ID", 2, "gift_panel_session_id");
        KEY_GIFT_PANEL_SESSION_ID = giftToRechargeParamsKey3;
        GiftToRechargeParamsKey[] giftToRechargeParamsKeyArr = {giftToRechargeParamsKey, giftToRechargeParamsKey2, giftToRechargeParamsKey3};
        $VALUES = giftToRechargeParamsKeyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(giftToRechargeParamsKeyArr);
    }

    public static GiftToRechargeParamsKey valueOf(String str) {
        return (GiftToRechargeParamsKey) Enum.valueOf(GiftToRechargeParamsKey.class, str);
    }

    public GiftToRechargeParamsKey(String str, int i, String str2) {
        this.keyName = str2;
    }
}
