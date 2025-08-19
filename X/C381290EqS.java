package X;

import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EqS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C381290EqS<V> {
    public final String LIZ;
    public final int LIZIZ;
    public final List<C381260EqP<?, V>> LIZJ;
    public final Function0<List<List<String>>> LIZLLL;
    public final Function1<String, V> LJ;
    public final Lazy LJFF;
    public final Lazy LJI;

    public C381290EqS(int i, List allLoaders, Function0 loaderTypeGroupProvider, Function1 resultTypeFactory) {
        Intrinsics.checkNotNullParameter(allLoaders, "allLoaders");
        Intrinsics.checkNotNullParameter(loaderTypeGroupProvider, "loaderTypeGroupProvider");
        Intrinsics.checkNotNullParameter(resultTypeFactory, "resultTypeFactory");
        this.LIZ = "imuser";
        this.LIZIZ = i;
        this.LIZJ = allLoaders;
        this.LIZLLL = loaderTypeGroupProvider;
        this.LJ = resultTypeFactory;
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, (C381290EqS<Object>) 396));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, (C381290EqS<Object>) 395));
    }
}
