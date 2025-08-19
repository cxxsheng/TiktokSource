package X;

import X.InterfaceC2375221Hrh;
import bytedance.jvm.time.LocalTime;
import bytedance.jvm.time.ZoneId;
import bytedance.jvm.time.ZoneOffset;

/* renamed from: X.1Hrj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public interface InterfaceC2375241Hrj<D extends InterfaceC2375221Hrh> extends InterfaceC2375371Hrw, InterfaceC2375531HsC, Comparable<InterfaceC2375241Hrj<?>> {
    InterfaceC2375231Hri<D> atZone(ZoneId zoneId);

    int compareTo(InterfaceC2375241Hrj<?> interfaceC2375241Hrj);

    InterfaceC2375281Hrn getChronology();

    int hashCode();

    @Override // X.InterfaceC2375371Hrw
    InterfaceC2375241Hrj<D> minus(long j, InterfaceC2375501Hs9 interfaceC2375501Hs9);

    /* renamed from: minus */
    InterfaceC2375241Hrj<D> m95minus(InterfaceC2375381Hrx interfaceC2375381Hrx);

    /* renamed from: plus */
    InterfaceC2375241Hrj<D> m96plus(InterfaceC2375381Hrx interfaceC2375381Hrx);

    long toEpochSecond(ZoneOffset zoneOffset);

    D toLocalDate();

    LocalTime toLocalTime();

    String toString();
}
