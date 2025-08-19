package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0Pes, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C654390Pes implements InterfaceC654430Pew {
    public Function2<? super Boolean, ? super Long, Unit> a;
    public final String b = "background";

    @Override // X.InterfaceC654430Pew
    public final Function2<Boolean, Long, Unit> getOneDrawCallback() {
        return this.a;
    }

    @Override // X.InterfaceC654460Pez
    public final String getTypeName() {
        return this.b;
    }

    @Override // X.InterfaceC654430Pew
    public final void setOneDrawCallback(Function2<? super Boolean, ? super Long, Unit> function2) {
        this.a = function2;
    }
}
