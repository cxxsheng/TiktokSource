package X;

import bytedance.jvm.time.temporal.ChronoField;

/* renamed from: X.1Hro, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final /* synthetic */ class C2375291Hro implements InterfaceC2375531HsC {
    @Override // X.InterfaceC2375531HsC
    public final InterfaceC2375371Hrw adjustInto(InterfaceC2375371Hrw interfaceC2375371Hrw) {
        ChronoField chronoField = ChronoField.DAY_OF_MONTH;
        return interfaceC2375371Hrw.with(chronoField, interfaceC2375371Hrw.range(chronoField).getMaximum());
    }
}
