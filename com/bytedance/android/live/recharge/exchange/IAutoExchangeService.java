package com.bytedance.android.live.recharge.exchange;

import X.AnonymousClass0782;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes39.dex */
public interface IAutoExchangeService extends AnonymousClass0782 {
    boolean LJJJJLL();

    @Deprecated(level = DeprecationLevel.ERROR, message = "Use IIncomeExchangeServiceForLive instead")
    boolean LJJJLIIL();

    @Deprecated(level = DeprecationLevel.ERROR, message = "Use IIncomeExchangeServiceForLive instead")
    boolean LJJLIIIJJI(long j);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes27.dex */
    public static final class ExchangeRiskCode {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ExchangeRiskCode[] $VALUES;
        public static final ExchangeRiskCode ExchangeCodeNameCard;
        public static final ExchangeRiskCode ExchangeCodeRealName;
        public static final ExchangeRiskCode HotsoonExchangeExceeding;
        public final int value;

        public static EnumEntries<ExchangeRiskCode> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static ExchangeRiskCode[] values() {
            return (ExchangeRiskCode[]) $VALUES.clone();
        }

        static {
            ExchangeRiskCode exchangeRiskCode = new ExchangeRiskCode("ExchangeCodeNameCard", 0, 4005178);
            ExchangeCodeNameCard = exchangeRiskCode;
            ExchangeRiskCode exchangeRiskCode2 = new ExchangeRiskCode("ExchangeCodeRealName", 1, 4005177);
            ExchangeCodeRealName = exchangeRiskCode2;
            ExchangeRiskCode exchangeRiskCode3 = new ExchangeRiskCode("HotsoonExchangeExceeding", 2, 20011);
            HotsoonExchangeExceeding = exchangeRiskCode3;
            ExchangeRiskCode[] exchangeRiskCodeArr = {exchangeRiskCode, exchangeRiskCode2, exchangeRiskCode3};
            $VALUES = exchangeRiskCodeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(exchangeRiskCodeArr);
        }

        public static ExchangeRiskCode valueOf(String str) {
            return (ExchangeRiskCode) Enum.valueOf(ExchangeRiskCode.class, str);
        }

        public ExchangeRiskCode(String str, int i, int i2) {
            this.value = i2;
        }
    }
}
