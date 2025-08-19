package com.bytedance.android.ec.model;

import com.xiaomi.camera.sdk.BuildConfig;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class ButtonType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ButtonType[] $VALUES;
    public static final ButtonType Auction;
    public static final ButtonType DepositFindGoods;
    public static final ButtonType DepositPresale;
    public static final ButtonType DepositPresaleAppointed;
    public static final ButtonType DepositPresaleNotAppointed;
    public static final ButtonType GroupBuy;
    public static final ButtonType GroupBuyAlone;
    public static final ButtonType MatchPurchase;
    public static final ButtonType MillionSubsid;
    public static final ButtonType MultiChannelSale;
    public static final ButtonType NORMAL;
    public static final ButtonType Presale;
    public static final ButtonType Seckill;
    public static final ButtonType TimingSale;
    public static final ButtonType TimingSaleAppointed;
    public static final ButtonType TimingSaleNotAppointed;
    public static final ButtonType UserLimit;
    public final int type;

    public static EnumEntries<ButtonType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static ButtonType[] values() {
        return (ButtonType[]) $VALUES.clone();
    }

    static {
        ButtonType buttonType = new ButtonType("NORMAL", 0, 0);
        NORMAL = buttonType;
        ButtonType buttonType2 = new ButtonType("TimingSale", 1, 140);
        TimingSale = buttonType2;
        ButtonType buttonType3 = new ButtonType("TimingSaleAppointed", 2, 141);
        TimingSaleAppointed = buttonType3;
        ButtonType buttonType4 = new ButtonType("TimingSaleNotAppointed", 3, 142);
        TimingSaleNotAppointed = buttonType4;
        ButtonType buttonType5 = new ButtonType("MillionSubsid", 4, 72);
        MillionSubsid = buttonType5;
        ButtonType buttonType6 = new ButtonType("Auction", 5, 12);
        Auction = buttonType6;
        ButtonType buttonType7 = new ButtonType("Seckill", 6, 7);
        Seckill = buttonType7;
        ButtonType buttonType8 = new ButtonType("GroupBuy", 7, 120);
        GroupBuy = buttonType8;
        ButtonType buttonType9 = new ButtonType("GroupBuyAlone", 8, BuildConfig.VERSION_CODE);
        GroupBuyAlone = buttonType9;
        ButtonType buttonType10 = new ButtonType("DepositPresale", 9, 10);
        DepositPresale = buttonType10;
        ButtonType buttonType11 = new ButtonType("DepositPresaleAppointed", 10, 101);
        DepositPresaleAppointed = buttonType11;
        ButtonType buttonType12 = new ButtonType("DepositPresaleNotAppointed", 11, 102);
        DepositPresaleNotAppointed = buttonType12;
        ButtonType buttonType13 = new ButtonType("UserLimit", 12, 14);
        UserLimit = buttonType13;
        ButtonType buttonType14 = new ButtonType("Presale", 13, 2);
        Presale = buttonType14;
        ButtonType buttonType15 = new ButtonType("DepositFindGoods", 14, 3);
        DepositFindGoods = buttonType15;
        ButtonType buttonType16 = new ButtonType("MultiChannelSale", 15, 13);
        MultiChannelSale = buttonType16;
        ButtonType buttonType17 = new ButtonType("MatchPurchase", 16, 15);
        MatchPurchase = buttonType17;
        ButtonType[] buttonTypeArr = {buttonType, buttonType2, buttonType3, buttonType4, buttonType5, buttonType6, buttonType7, buttonType8, buttonType9, buttonType10, buttonType11, buttonType12, buttonType13, buttonType14, buttonType15, buttonType16, buttonType17};
        $VALUES = buttonTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(buttonTypeArr);
    }

    public static ButtonType valueOf(String str) {
        return (ButtonType) Enum.valueOf(ButtonType.class, str);
    }

    public ButtonType(String str, int i, int i2) {
        this.type = i2;
    }
}
