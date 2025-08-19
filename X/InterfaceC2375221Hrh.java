package X;

import bytedance.jvm.time.LocalTime;

/* renamed from: X.1Hrh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public interface InterfaceC2375221Hrh extends InterfaceC2375371Hrw, InterfaceC2375531HsC, Comparable<InterfaceC2375221Hrh> {
    InterfaceC2375241Hrj<?> atTime(LocalTime localTime);

    int compareTo(InterfaceC2375221Hrh interfaceC2375221Hrh);

    boolean equals(Object obj);

    InterfaceC2375281Hrn getChronology();

    InterfaceC2374931HrE getEra();

    int hashCode();

    boolean isLeapYear();

    @Override // X.InterfaceC2375081HrT
    boolean isSupported(InterfaceC2375211Hrg interfaceC2375211Hrg);

    @Override // X.InterfaceC2375371Hrw
    InterfaceC2375221Hrh minus(long j, InterfaceC2375501Hs9 interfaceC2375501Hs9);

    @Override // X.InterfaceC2375371Hrw
    InterfaceC2375221Hrh plus(long j, InterfaceC2375501Hs9 interfaceC2375501Hs9);

    /* renamed from: plus */
    InterfaceC2375221Hrh m93plus(InterfaceC2375381Hrx interfaceC2375381Hrx);

    long toEpochDay();

    String toString();

    @Override // X.InterfaceC2375371Hrw
    long until(InterfaceC2375371Hrw interfaceC2375371Hrw, InterfaceC2375501Hs9 interfaceC2375501Hs9);

    @Override // X.InterfaceC2375371Hrw
    InterfaceC2375221Hrh with(InterfaceC2375211Hrg interfaceC2375211Hrg, long j);

    @Override // X.InterfaceC2375371Hrw
    InterfaceC2375221Hrh with(InterfaceC2375531HsC interfaceC2375531HsC);
}
