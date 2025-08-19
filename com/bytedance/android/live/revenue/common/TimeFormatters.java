package com.bytedance.android.live.revenue.common;

import X.C21075617St;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes36.dex */
public abstract class TimeFormatters {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TimeFormatters[] $VALUES;
    public static final TimeFormatters MM_SS;

    public TimeFormatters() {
        throw null;
    }

    public static EnumEntries<TimeFormatters> getEntries() {
        return $ENTRIES;
    }

    public abstract /* synthetic */ String invoke(C21075617St c21075617St);

    public static TimeFormatters[] values() {
        return (TimeFormatters[]) $VALUES.clone();
    }

    static {
        TimeFormatters timeFormatters = new TimeFormatters("MM_SS", 0) { // from class: com.bytedance.android.live.revenue.common.TimeFormatters.MM_SS
            @Override // com.bytedance.android.live.revenue.common.TimeFormatters
            public String invoke(C21075617St t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                long j = t2.a / C21075617St.d;
                C21075617St rhs = C21075617St.i;
                Intrinsics.checkNotNullParameter(rhs, "rhs");
                long j2 = (t2.a % rhs.a) / C21075617St.c;
                StringBuilder sb = new StringBuilder();
                if (j < 10) {
                    sb.append("0");
                }
                sb.append(j);
                sb.append(':');
                if (j2 < 10) {
                    sb.append("0");
                }
                sb.append(j2);
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                return string;
            }
        };
        MM_SS = timeFormatters;
        TimeFormatters[] timeFormattersArr = {timeFormatters};
        $VALUES = timeFormattersArr;
        $ENTRIES = EnumEntriesKt.enumEntries(timeFormattersArr);
    }

    public static TimeFormatters valueOf(String str) {
        return (TimeFormatters) Enum.valueOf(TimeFormatters.class, str);
    }

    public TimeFormatters(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
    }
}
