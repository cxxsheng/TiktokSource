package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HJE, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HJE<LIST_DATA, RESULT> extends C1HJH<InterfaceC887880Ylb<LIST_DATA, RESULT>> implements C1HJG<LIST_DATA, RESULT> {
    @Override // X.C1HJG
    public final RESULT LIZ() {
        return (RESULT) ((InterfaceC887880Ylb) this.LIZ).h();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1HJE(InterfaceC887880Ylb<LIST_DATA, RESULT> module) {
        super(module);
        Intrinsics.checkNotNullParameter(module, "module");
    }
}
