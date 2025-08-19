package com.bytedance.android.live.incentive.balance;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class BalanceException extends Exception {
    public final Reason reason;

    public final Reason getReason() {
        return this.reason;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.reason.toString();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Reason {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Reason[] $VALUES;
        public static final Reason CurrencyNotAvailable;
        public static final Reason Unknown;

        public static EnumEntries<Reason> getEntries() {
            return $ENTRIES;
        }

        public static Reason[] values() {
            return (Reason[]) $VALUES.clone();
        }

        static {
            Reason reason = new Reason("Unknown", 0);
            Unknown = reason;
            Reason reason2 = new Reason("CurrencyNotAvailable", 1);
            CurrencyNotAvailable = reason2;
            Reason[] reasonArr = {reason, reason2};
            $VALUES = reasonArr;
            $ENTRIES = EnumEntriesKt.enumEntries(reasonArr);
        }

        public static Reason valueOf(String str) {
            return (Reason) Enum.valueOf(Reason.class, str);
        }

        public Reason(String str, int i) {
        }
    }

    public BalanceException(Reason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.reason = reason;
    }
}
