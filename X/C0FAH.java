package X;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0FAH, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FAH implements InterfaceC391000FEp<Object, Object> {
    public final /* synthetic */ Function2<InterfaceC595802Dx, Object, Object> LIZ;
    public final /* synthetic */ Function1<Object, Object> LIZIZ;

    public final Object LIZIZ(Object obj) {
        return this.LIZIZ.invoke(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0FAH(Function2<? super InterfaceC595802Dx, Object, Object> function2, Function1<Object, Object> function1) {
        this.LIZ = function2;
        this.LIZIZ = function1;
    }

    @Override // X.InterfaceC391000FEp
    public final Object LIZ(InterfaceC595802Dx interfaceC595802Dx, Object obj) {
        return this.LIZ.invoke(interfaceC595802Dx, obj);
    }
}
