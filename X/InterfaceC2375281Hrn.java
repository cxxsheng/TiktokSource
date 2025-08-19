package X;

import bytedance.jvm.time.Clock;
import bytedance.jvm.time.Instant;
import bytedance.jvm.time.ZoneId;
import bytedance.jvm.time.ZoneOffset;
import bytedance.jvm.time.format.ResolverStyle;
import bytedance.jvm.time.temporal.ChronoField;
import bytedance.jvm.time.temporal.ValueRange;
import java.util.List;
import java.util.Map;

/* renamed from: X.1Hrn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public interface InterfaceC2375281Hrn extends Comparable<InterfaceC2375281Hrn> {
    int compareTo(InterfaceC2375281Hrn interfaceC2375281Hrn);

    InterfaceC2375221Hrh date(int i, int i2, int i3);

    InterfaceC2375221Hrh date(InterfaceC2375081HrT interfaceC2375081HrT);

    InterfaceC2375221Hrh dateEpochDay(long j);

    InterfaceC2375221Hrh dateNow(Clock clock);

    InterfaceC2375221Hrh dateYearDay(int i, int i2);

    long epochSecond(int i, int i2, int i3, int i4, int i5, int i6, ZoneOffset zoneOffset);

    boolean equals(Object obj);

    InterfaceC2374931HrE eraOf(int i);

    List<InterfaceC2374931HrE> eras();

    String getCalendarType();

    String getId();

    int hashCode();

    boolean isLeapYear(long j);

    InterfaceC2375241Hrj<? extends InterfaceC2375221Hrh> localDateTime(InterfaceC2375081HrT interfaceC2375081HrT);

    int prolepticYear(InterfaceC2374931HrE interfaceC2374931HrE, int i);

    ValueRange range(ChronoField chronoField);

    InterfaceC2375221Hrh resolveDate(Map<InterfaceC2375211Hrg, Long> map, ResolverStyle resolverStyle);

    String toString();

    InterfaceC2375231Hri<? extends InterfaceC2375221Hrh> zonedDateTime(InterfaceC2375081HrT interfaceC2375081HrT);

    InterfaceC2375231Hri<? extends InterfaceC2375221Hrh> zonedDateTime(Instant instant, ZoneId zoneId);
}
