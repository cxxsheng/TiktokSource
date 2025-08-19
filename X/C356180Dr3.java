package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dr3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C356180Dr3 {
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0Dp1] */
    public static final C354920Dp1 LIZ(final C0E6Y c0e6y) {
        Intrinsics.checkNotNullParameter(c0e6y, "<this>");
        return new InterfaceC354600DoV() { // from class: X.0Dp1
            @Override // X.InterfaceC354600DoV
            public final String LIZ() {
                return c0e6y.LJIJJ();
            }

            @Override // X.InterfaceC354600DoV
            public final String getNodeName() {
                return c0e6y.LJIJ();
            }

            @Override // X.InterfaceC354600DoV
            public final Map<String, Object> LIZIZ() {
                Map<String, Object> mapLJIIJ = c0e6y.LJIIJ();
                if (mapLJIIJ != null) {
                    return C337620D5h.LIZIZ(mapLJIIJ);
                }
                return null;
            }
        };
    }
}
