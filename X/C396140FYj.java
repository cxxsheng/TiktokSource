package X;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FYj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C396140FYj implements InterfaceC396170FYm {
    public static final C396140FYj LIZ = new C396140FYj();
    public static InterfaceC396170FYm LIZIZ = new InterfaceC396170FYm() { // from class: X.0FYl
        @Override // X.InterfaceC396170FYm
        public final String LIZ() {
            return "";
        }
    };

    @Override // X.InterfaceC396170FYm
    public final String LIZ() {
        return LIZIZ.LIZ();
    }

    public static void LIZIZ(Function1 builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        final C396130FYi c396130FYi = new C396130FYi();
        builder.invoke(c396130FYi);
        LIZIZ = new InterfaceC396170FYm(c396130FYi) { // from class: X.0FYk
            public final C396130FYi LIZ;

            @Override // X.InterfaceC396170FYm
            public final String LIZ() {
                return this.LIZ.LIZ;
            }

            {
                Intrinsics.checkNotNullParameter(c396130FYi, "builder");
                this.LIZ = c396130FYi;
            }
        };
    }
}
