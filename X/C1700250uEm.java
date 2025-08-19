package X;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0uEm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1700250uEm implements InterfaceC2371409Av<C1694240u55> {
    public InterfaceC1700290uEq a;
    public C1691240u0F b;
    public C1681250tk8 c;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        C1694240u55 c1694240u55 = (C1694240u55) obj;
        if (c1694240u55 != null) {
            C1700260uEn c1700260uEn = new C1700260uEn();
            c1700260uEn.LIZ = c1694240u55.LIZ;
            c1700260uEn.LIZIZ = TypeIntrinsics.asMutableMap(c1694240u55.LIZIZ);
            c1700260uEn.LIZJ = c1694240u55.LIZJ;
            c1700260uEn.LIZLLL = c1694240u55.LIZLLL;
            c1700260uEn.LJ = c1694240u55.LJ;
            InterfaceC1700290uEq interfaceC1700290uEq = this.a;
            if (interfaceC1700290uEq != null) {
                interfaceC1700290uEq.LJII(c1700260uEn);
            }
        }
    }

    public C1700250uEm(C1691240u0F payRefreshVM, C1681250tk8 adPaymentRefreshVM) {
        Intrinsics.checkNotNullParameter(payRefreshVM, "payRefreshVM");
        Intrinsics.checkNotNullParameter(adPaymentRefreshVM, "adPaymentRefreshVM");
        this.b = payRefreshVM;
        this.c = adPaymentRefreshVM;
    }
}
