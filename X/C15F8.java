package X;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS417S0000000_4;
import kotlin.jvm.internal.AFLambdaS425S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15F8, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15F8<K, V, K1, V1> extends C15F9<K, V, K1, V1> {
    public Function2<? super V, ? super V1, Boolean> LIZIZ;
    public Function2<? super V, ? super V1, ? extends V1> LIZJ;

    public C15F8() {
        this(null);
    }

    public C15F8(Object obj) {
        AFLambdaS417S0000000_4 predicate = AFLambdaS417S0000000_4.get$arr$(17);
        AFLambdaS425S0000000_12 merge = AFLambdaS425S0000000_12.get$arr$(4);
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        Intrinsics.checkNotNullParameter(merge, "merge");
        this.LIZIZ = predicate;
        this.LIZJ = merge;
    }
}
