package com.bytedance.android.live.recharge.platform.service;

import X.AnonymousClass0782;
import X.C21167817lp;
import X.C21170917mK;
import X.InterfaceC21186017ol;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes39.dex */
public interface IExchangeService extends AnonymousClass0782 {
    void LJJIL(C21170917mK c21170917mK, C21167817lp c21167817lp, InterfaceC21186017ol interfaceC21186017ol);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ExchangeApiType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ExchangeApiType[] $VALUES;
        public static final ExchangeApiType CASH;
        public static final ExchangeApiType GOLD_BALANCE;
        public static final ExchangeApiType HUOSHAN_FLAME;
        public static final ExchangeApiType UNKNOWN;
        public final int value;

        public static EnumEntries<ExchangeApiType> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static ExchangeApiType[] values() {
            return (ExchangeApiType[]) $VALUES.clone();
        }

        static {
            ExchangeApiType exchangeApiType = new ExchangeApiType("UNKNOWN", 0, -1);
            UNKNOWN = exchangeApiType;
            ExchangeApiType exchangeApiType2 = new ExchangeApiType("CASH", 1, 0);
            CASH = exchangeApiType2;
            ExchangeApiType exchangeApiType3 = new ExchangeApiType("GOLD_BALANCE", 2, 1);
            GOLD_BALANCE = exchangeApiType3;
            ExchangeApiType exchangeApiType4 = new ExchangeApiType("HUOSHAN_FLAME", 3, 2);
            HUOSHAN_FLAME = exchangeApiType4;
            ExchangeApiType[] exchangeApiTypeArr = {exchangeApiType, exchangeApiType2, exchangeApiType3, exchangeApiType4};
            $VALUES = exchangeApiTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(exchangeApiTypeArr);
        }

        public static ExchangeApiType valueOf(String str) {
            return (ExchangeApiType) Enum.valueOf(ExchangeApiType.class, str);
        }

        public ExchangeApiType(String str, int i, int i2) {
            this.value = i2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ExchangeProgress {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ExchangeProgress[] $VALUES;
        public static final ExchangeProgress FAIL;
        public static final ExchangeProgress START;
        public static final ExchangeProgress SUCCESS;
        public static final ExchangeProgress UNKNOWN;
        public final int value;

        public static EnumEntries<ExchangeProgress> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static ExchangeProgress[] values() {
            return (ExchangeProgress[]) $VALUES.clone();
        }

        static {
            ExchangeProgress exchangeProgress = new ExchangeProgress("UNKNOWN", 0, -1);
            UNKNOWN = exchangeProgress;
            ExchangeProgress exchangeProgress2 = new ExchangeProgress("START", 1, 0);
            START = exchangeProgress2;
            ExchangeProgress exchangeProgress3 = new ExchangeProgress("SUCCESS", 2, 1);
            SUCCESS = exchangeProgress3;
            ExchangeProgress exchangeProgress4 = new ExchangeProgress("FAIL", 3, 2);
            FAIL = exchangeProgress4;
            ExchangeProgress[] exchangeProgressArr = {exchangeProgress, exchangeProgress2, exchangeProgress3, exchangeProgress4};
            $VALUES = exchangeProgressArr;
            $ENTRIES = EnumEntriesKt.enumEntries(exchangeProgressArr);
        }

        public static ExchangeProgress valueOf(String str) {
            return (ExchangeProgress) Enum.valueOf(ExchangeProgress.class, str);
        }

        public ExchangeProgress(String str, int i, int i2) {
            this.value = i2;
        }
    }
}
