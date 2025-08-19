package X;

import bytedance.jvm.time.format.ResolverStyle;
import bytedance.jvm.time.temporal.ValueRange;
import java.util.Map;

/* renamed from: X.1Hrg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public interface InterfaceC2375211Hrg {
    <R extends InterfaceC2375371Hrw> R adjustInto(R r, long j);

    long getFrom(InterfaceC2375081HrT interfaceC2375081HrT);

    boolean isDateBased();

    boolean isSupportedBy(InterfaceC2375081HrT interfaceC2375081HrT);

    boolean isTimeBased();

    ValueRange range();

    ValueRange rangeRefinedBy(InterfaceC2375081HrT interfaceC2375081HrT);

    InterfaceC2375081HrT resolve(Map<InterfaceC2375211Hrg, Long> map, InterfaceC2375081HrT interfaceC2375081HrT, ResolverStyle resolverStyle);

    String toString();
}
