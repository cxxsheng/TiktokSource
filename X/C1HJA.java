package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HJA, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HJA<DATA> extends C1HJH<InterfaceC891850Ys0<DATA>> implements C1HJJ<DATA> {
    @Override // X.C1HJJ
    public final C1HJ9 LJJLIIIJJIZ() {
        InterfaceC884120YfX interfaceC884120YfXLJJLIIIJJIZ = ((InterfaceC891850Ys0) this.LIZ).LJJLIIIJJIZ();
        if (interfaceC884120YfXLJJLIIIJJIZ == null) {
            return null;
        }
        return new C1HJ9(interfaceC884120YfXLJJLIIIJJIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1HJA(InterfaceC891850Ys0<DATA> module) {
        super(module);
        Intrinsics.checkNotNullParameter(module, "module");
    }
}
