package X;

import com.bytedance.android.livesdk.revenue.util.DataContextUtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o9K, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1466230o9K {
    public final C1630100sPd<C1464280o6B, InterfaceC21085017Wj> LIZ;

    public C1466230o9K(C1929207aJ original) {
        Intrinsics.checkNotNullParameter(original, "original");
        this.LIZ = DataContextUtilsKt.LIZJ(original.jl1(), new InterfaceC1630080sPb<C1464280o6B, InterfaceC21085017Wj>() { // from class: X.0o9J
            @Override // X.InterfaceC1630080sPb
            public final InterfaceC21085017Wj LIZ(C1464280o6B c1464280o6B) {
                C1464280o6B x = c1464280o6B;
                Intrinsics.checkNotNullParameter(x, "x");
                return new C1466210o9I(x);
            }

            @Override // X.InterfaceC1630080sPb
            public final C1464280o6B LIZIZ(InterfaceC21085017Wj interfaceC21085017Wj) {
                InterfaceC21085017Wj y = interfaceC21085017Wj;
                Intrinsics.checkNotNullParameter(y, "y");
                return ((C1466210o9I) y).LIZ;
            }
        });
    }
}
