package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uGK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1701210uGK implements InterfaceC2371409Av<Boolean> {
    public C1697370uA8 a;
    public InterfaceC1659530tB6 b;
    public InterfaceC1701580uGv c;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        InterfaceC1701580uGv interfaceC1701580uGv;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (zBooleanValue && (interfaceC1701580uGv = this.c) != null) {
            interfaceC1701580uGv.LIZLLL(zBooleanValue);
        }
    }

    public C1701210uGK(InterfaceC1659530tB6 feedContext, C1697370uA8 c1697370uA8) {
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.b = feedContext;
        this.a = c1697370uA8;
    }
}
