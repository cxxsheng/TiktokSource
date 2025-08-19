package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yVt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1864620yVt {
    public final List<C1864690yW0> LIZ = new ArrayList();

    public final void LIZIZ(Function1 provide) {
        Intrinsics.checkNotNullParameter(provide, "provide");
        ((ArrayList) this.LIZ).add(new C1864690yW0(AFLambdaS334S0000000_36.get$arr$(404), provide));
    }

    public final InterfaceC1721300umj LIZJ(InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        for (C1864690yW0 c1864690yW0 : this.LIZ) {
            if (c1864690yW0.LIZ.invoke().booleanValue()) {
                return c1864690yW0.LIZIZ.invoke(ripsContext);
            }
        }
        return null;
    }

    public final void LIZ(Function0 predicate, Function1 provide) {
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        Intrinsics.checkNotNullParameter(provide, "provide");
        ((ArrayList) this.LIZ).add(new C1864690yW0(predicate, provide));
    }
}
