package com.bytedance.android.live.recharge.model;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class ExchangeInfo {
    public final boolean disable;
    public final long equivalentCashValue;
    public int exchangeBalance;
    public final int exchangeDiamond;
    public final String flameTitle;
    public final int giftAmount;
    public final int giftPanelType;
    public final int goldBalance;
    public final boolean hideCashExchange;
    public final boolean hideCombineExchange;
    public final boolean isFirstExchange;
    public final int leftAmount;
    public final int maxCash;
    public final int maxGoldCount;
    public final int rebateLimit;

    public final ExchangeInfo copy(int i, int i2, boolean z, String str, int i3, int i4, int i5, int i6, int i7, int i8, boolean z2, boolean z3, int i9, boolean z4, long j) {
        return new ExchangeInfo(i, i2, z, str, i3, i4, i5, i6, i7, i8, z2, z3, i9, z4, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ExchangeInfo)) {
            return false;
        }
        ExchangeInfo exchangeInfo = (ExchangeInfo) obj;
        return this.exchangeBalance == exchangeInfo.exchangeBalance && this.exchangeDiamond == exchangeInfo.exchangeDiamond && this.isFirstExchange == exchangeInfo.isFirstExchange && Intrinsics.areEqual(this.flameTitle, exchangeInfo.flameTitle) && this.rebateLimit == exchangeInfo.rebateLimit && this.giftAmount == exchangeInfo.giftAmount && this.leftAmount == exchangeInfo.leftAmount && this.maxCash == exchangeInfo.maxCash && this.maxGoldCount == exchangeInfo.maxGoldCount && this.goldBalance == exchangeInfo.goldBalance && this.hideCombineExchange == exchangeInfo.hideCombineExchange && this.hideCashExchange == exchangeInfo.hideCashExchange && this.giftPanelType == exchangeInfo.giftPanelType && this.disable == exchangeInfo.disable && this.equivalentCashValue == exchangeInfo.equivalentCashValue;
    }

    public int hashCode() {
        int i = ((((this.exchangeBalance * 31) + this.exchangeDiamond) * 31) + (this.isFirstExchange ? 1231 : 1237)) * 31;
        String str = this.flameTitle;
        int iHashCode = (((((((((((((((((((((i + (str == null ? 0 : str.hashCode())) * 31) + this.rebateLimit) * 31) + this.giftAmount) * 31) + this.leftAmount) * 31) + this.maxCash) * 31) + this.maxGoldCount) * 31) + this.goldBalance) * 31) + (this.hideCombineExchange ? 1231 : 1237)) * 31) + (this.hideCashExchange ? 1231 : 1237)) * 31) + this.giftPanelType) * 31) + (this.disable ? 1231 : 1237)) * 31;
        long j = this.equivalentCashValue;
        return iHashCode + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        return "ExchangeInfo(exchangeBalance=" + this.exchangeBalance + ", exchangeDiamond=" + this.exchangeDiamond + ", isFirstExchange=" + this.isFirstExchange + ", flameTitle=" + this.flameTitle + ", rebateLimit=" + this.rebateLimit + ", giftAmount=" + this.giftAmount + ", leftAmount=" + this.leftAmount + ", maxCash=" + this.maxCash + ", maxGoldCount=" + this.maxGoldCount + ", goldBalance=" + this.goldBalance + ", hideCombineExchange=" + this.hideCombineExchange + ", hideCashExchange=" + this.hideCashExchange + ", giftPanelType=" + this.giftPanelType + ", disable=" + this.disable + ", equivalentCashValue=" + this.equivalentCashValue + ')';
    }

    public final boolean getDisable() {
        return this.disable;
    }

    public final long getEquivalentCashValue() {
        return this.equivalentCashValue;
    }

    public final int getExchangeBalance() {
        return this.exchangeBalance;
    }

    public final int getExchangeDiamond() {
        return this.exchangeDiamond;
    }

    public final String getFlameTitle() {
        return this.flameTitle;
    }

    public final int getGiftAmount() {
        return this.giftAmount;
    }

    public final int getGiftPanelType() {
        return this.giftPanelType;
    }

    public final int getGoldBalance() {
        return this.goldBalance;
    }

    public final boolean getHideCashExchange() {
        return this.hideCashExchange;
    }

    public final boolean getHideCombineExchange() {
        return this.hideCombineExchange;
    }

    public final int getLeftAmount() {
        return this.leftAmount;
    }

    public final int getMaxCash() {
        return this.maxCash;
    }

    public final int getMaxGoldCount() {
        return this.maxGoldCount;
    }

    public final int getRebateLimit() {
        return this.rebateLimit;
    }

    public final boolean isFirstExchange() {
        return this.isFirstExchange;
    }

    public final void setExchangeBalance(int i) {
        this.exchangeBalance = i;
    }

    public ExchangeInfo(int i, int i2, boolean z, String str, int i3, int i4, int i5, int i6, int i7, int i8, boolean z2, boolean z3, int i9, boolean z4, long j) {
        this.exchangeBalance = i;
        this.exchangeDiamond = i2;
        this.isFirstExchange = z;
        this.flameTitle = str;
        this.rebateLimit = i3;
        this.giftAmount = i4;
        this.leftAmount = i5;
        this.maxCash = i6;
        this.maxGoldCount = i7;
        this.goldBalance = i8;
        this.hideCombineExchange = z2;
        this.hideCashExchange = z3;
        this.giftPanelType = i9;
        this.disable = z4;
        this.equivalentCashValue = j;
    }
}
