package X;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS433S0000000_20;
import kotlin.jvm.internal.AFLambdaS474S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15F6, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15F6<K, V, K1, V1> extends C15F9<K, V, K1, V1> {
    public Function2<? super K, ? super V, ? extends K1> LIZIZ;
    public Function3<? super K, ? super V, ? super V1, ? extends V1> LIZJ;

    public C15F6() {
        this(0);
    }

    public /* synthetic */ C15F6(int i) {
        this(AFLambdaS474S0000000_12.get$arr$(0), AFLambdaS433S0000000_20.get$arr$(3));
    }

    public C15F6(Function3 merge, Function2 key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(merge, "merge");
        this.LIZIZ = key;
        this.LIZJ = merge;
    }
}
