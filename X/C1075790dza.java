package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: X.0dza, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1075790dza implements InterfaceC1075770dzY<Object>, InterfaceC1075810dzc<Object> {
    public final /* synthetic */ InterfaceC1075810dzc<Object> LIZJ;
    public final /* synthetic */ Function1<Object, Unit> LIZLLL;

    @Override // X.InterfaceC1075810dzc
    public final Object LIZ(KProperty property) {
        Intrinsics.checkNotNullParameter(property, "property");
        return this.LIZJ.LIZ(property);
    }

    public C1075790dza(C1075780dzZ c1075780dzZ, Function1 function1) {
        this.LIZLLL = function1;
        this.LIZJ = c1075780dzZ;
    }

    public final void LIZIZ(KProperty property, Object obj) {
        Intrinsics.checkNotNullParameter(property, "property");
        this.LIZLLL.invoke(obj);
    }
}
