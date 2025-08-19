package X;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mG2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1393510mG2 {
    public static final void LIZ(InterfaceC1393240mFb interfaceC1393240mFb, AbstractC1394030mGs operation) {
        Intrinsics.checkNotNullParameter(interfaceC1393240mFb, "<this>");
        Intrinsics.checkNotNullParameter(operation, "operation");
        if (operation instanceof C1393880mGd) {
            interfaceC1393240mFb.LJIIIZ().clear();
            interfaceC1393240mFb.LJIIIZ().addAll(((C1393880mGd) operation).LIZ);
        } else if (operation instanceof C1393890mGe) {
            interfaceC1393240mFb.LJIIIZ().addAll(((C1393890mGe) operation).LIZ);
        } else if (operation instanceof C1393820mGX) {
            C1393820mGX c1393820mGX = (C1393820mGX) operation;
            interfaceC1393240mFb.LJIIIZ().removeAll(c1393820mGX.LIZ);
            interfaceC1393240mFb.LJIIIZ().addAll(c1393820mGX.LIZIZ);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        interfaceC1393240mFb.LJJIFFI().LJI(interfaceC1393240mFb.LJIIIZ());
    }
}
