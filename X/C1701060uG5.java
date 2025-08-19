package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uG5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1701060uG5 implements InterfaceC2371409Av<C1693980u4f> {
    public InterfaceC1701070uG6 a;
    public C1691240u0F b;
    public C1681250tk8 c;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        InterfaceC1701070uG6 interfaceC1701070uG6;
        if (((C1693980u4f) obj) != null && (interfaceC1701070uG6 = this.a) != null) {
            interfaceC1701070uG6.onLoginSuccess();
        }
    }

    public C1701060uG5(C1691240u0F payRefreshVM, C1681250tk8 adPaymentRefreshVM) {
        Intrinsics.checkNotNullParameter(payRefreshVM, "payRefreshVM");
        Intrinsics.checkNotNullParameter(adPaymentRefreshVM, "adPaymentRefreshVM");
        this.b = payRefreshVM;
        this.c = adPaymentRefreshVM;
    }
}
