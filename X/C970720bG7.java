package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bG7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final /* synthetic */ class C970720bG7 implements Function2 {
    public final /* synthetic */ Function0 a;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Function0 function0 = this.a;
        ((Integer) obj2).intValue();
        Intrinsics.checkNotNullParameter(obj, "<unused var>");
        function0.invoke();
        return Unit.INSTANCE;
    }
}
