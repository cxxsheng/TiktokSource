package X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: X.0dzZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1075780dzZ implements InterfaceC1075810dzc<Object> {
    public final /* synthetic */ Function0<Object> LIZJ;

    public C1075780dzZ(Function0<Object> function0) {
        this.LIZJ = function0;
    }

    @Override // X.InterfaceC1075810dzc
    public final Object LIZ(KProperty property) {
        Intrinsics.checkNotNullParameter(property, "property");
        return this.LIZJ.invoke();
    }
}
