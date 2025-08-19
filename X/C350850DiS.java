package X;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DiS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C350850DiS {
    public final Class<?> LIZ;
    public final String LIZIZ;
    public final Lazy LIZJ;

    public C350850DiS(Class clazz, Class... params) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = clazz;
        this.LIZIZ = "getThemeResId";
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS532S0200000_7(this, (C350850DiS) params, (Class<?>[]) 91));
    }
}
