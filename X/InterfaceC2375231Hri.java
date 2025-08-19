package X;

import X.InterfaceC2375221Hrh;
import bytedance.jvm.time.LocalTime;
import bytedance.jvm.time.ZoneId;
import bytedance.jvm.time.ZoneOffset;

/* renamed from: X.1Hri, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public interface InterfaceC2375231Hri<D extends InterfaceC2375221Hrh> extends InterfaceC2375371Hrw, Comparable<InterfaceC2375231Hri<?>> {
    int compareTo(InterfaceC2375231Hri<?> interfaceC2375231Hri);

    InterfaceC2375281Hrn getChronology();

    ZoneOffset getOffset();

    ZoneId getZone();

    @Override // X.InterfaceC2375371Hrw
    InterfaceC2375231Hri<D> minus(long j, InterfaceC2375501Hs9 interfaceC2375501Hs9);

    /* renamed from: minus */
    InterfaceC2375231Hri<D> m119minus(InterfaceC2375381Hrx interfaceC2375381Hrx);

    /* renamed from: plus */
    InterfaceC2375231Hri<D> m120plus(InterfaceC2375381Hrx interfaceC2375381Hrx);

    long toEpochSecond();

    D toLocalDate();

    InterfaceC2375241Hrj<D> toLocalDateTime();

    LocalTime toLocalTime();

    @Override // X.InterfaceC2375371Hrw
    InterfaceC2375231Hri<D> with(InterfaceC2375531HsC interfaceC2375531HsC);

    InterfaceC2375231Hri<D> withZoneSameInstant(ZoneId zoneId);

    InterfaceC2375231Hri<D> withZoneSameLocal(ZoneId zoneId);
}
