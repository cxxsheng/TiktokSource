package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uEk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1700230uEk implements InterfaceC2371409Av<C1693640u47> {
    public C1691240u0F a;
    public C1681250tk8 b;
    public InterfaceC1700240uEl c;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        C1693640u47 c1693640u47 = (C1693640u47) obj;
        if (c1693640u47 != null) {
            C1693940u4b c1693940u4b = (C1693940u4b) c1693640u47;
            InterfaceC1700240uEl interfaceC1700240uEl = this.c;
            if (interfaceC1700240uEl != null) {
                interfaceC1700240uEl.LJIIIZ(c1693940u4b.LJIIZILJ);
            }
        }
    }

    public C1700230uEk(C1691240u0F payRefreshVM, C1681250tk8 adPaymentRefreshVM) {
        Intrinsics.checkNotNullParameter(payRefreshVM, "payRefreshVM");
        Intrinsics.checkNotNullParameter(adPaymentRefreshVM, "adPaymentRefreshVM");
        this.a = payRefreshVM;
        this.b = adPaymentRefreshVM;
    }
}
