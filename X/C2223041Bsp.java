package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Bsp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2223041Bsp {
    /* JADX WARN: Type inference failed for: r0v1, types: [X.1Bsk] */
    public static C2222991Bsk LIZ(final InterfaceC2222981Bsj interfaceC2222981Bsj, final InterfaceC2222981Bsj other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return new InterfaceC2222981Bsj() { // from class: X.1Bsk
            @Override // X.InterfaceC2222981Bsj
            public final C2222991Bsk LIZJ(InterfaceC2222981Bsj interfaceC2222981Bsj2) {
                return C2223041Bsp.LIZ(this, interfaceC2222981Bsj2);
            }

            @Override // X.InterfaceC2222981Bsj
            public final void onFailed(int i) {
                other.onFailed(i);
                interfaceC2222981Bsj.onFailed(i);
            }

            @Override // X.InterfaceC2222981Bsj
            public final void LIZIZ(C2222501Brx composedResult, boolean z) {
                Intrinsics.checkNotNullParameter(composedResult, "composedResult");
                other.LIZIZ(composedResult, z);
                interfaceC2222981Bsj.LIZIZ(composedResult, z);
            }

            @Override // X.InterfaceC2222981Bsj
            public final void LIZ(int i, int i2, C2222501Brx composedResult) {
                Intrinsics.checkNotNullParameter(composedResult, "composedResult");
                other.LIZ(i, i2, composedResult);
                interfaceC2222981Bsj.LIZ(i, i2, composedResult);
            }
        };
    }
}
