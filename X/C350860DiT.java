package X;

import com.vivo.push.BuildConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DiT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C350860DiT {
    public final Class<?> LIZ;
    public final String LIZIZ;
    public final Lazy LIZJ;

    public C350860DiT(Class clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        this.LIZ = clazz;
        this.LIZIZ = "assetsSeq";
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, BuildConfig.VERSION_CODE));
    }
}
