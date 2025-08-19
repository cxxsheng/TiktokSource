package X;

import Y.AActionS602S0100000_43;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17s4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21206517s4 {
    public static final void LIZ(C21158117kG c21158117kG, final InterfaceC1162204Zt target) {
        Intrinsics.checkNotNullParameter(c21158117kG, "<this>");
        Intrinsics.checkNotNullParameter(target, "target");
        target.onValueChanged().doOnComplete(new AActionS602S0100000_43(c21158117kG.LIZ(new InterfaceC21158017kF() { // from class: X.17sG
            @Override // X.InterfaceC21158017kF
            public final void LIZ(Object it) {
                InterfaceC1162204Zt interfaceC1162204Zt = target;
                Intrinsics.checkNotNullParameter(it, "it");
                interfaceC1162204Zt.setValue(it);
            }
        }), 33));
    }
}
