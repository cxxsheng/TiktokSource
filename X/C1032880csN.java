package X;

import com.bytedance.objectcontainer.ObjectContainer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0csN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1032880csN implements InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final boolean b;
    public final Lazy c;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public C1032880csN(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = true;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 725));
    }
}
