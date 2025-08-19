package X;

import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dUo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1056710dUo {
    public static final List<InterfaceC1056730dUq> LIZ = C1056720dUp.LIZ;

    @JvmStatic
    public static final void LIZ(C1053850dQC param) {
        Intrinsics.checkNotNullParameter(param, "param");
        for (InterfaceC1056730dUq interfaceC1056730dUq : LIZ) {
            interfaceC1056730dUq.shouldShow();
            interfaceC1056730dUq.LIZ(param);
        }
    }
}
