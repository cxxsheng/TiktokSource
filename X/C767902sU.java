package X;

import Y.AObjectS11S0000000_1;
import coil3.network.bytedance.internal.ICoilInterceptorProvider;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* renamed from: X.02sU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C767902sU implements ICoilInterceptorProvider {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new AObjectS11S0000000_1(0));

    @Override // coil3.network.bytedance.internal.ICoilInterceptorProvider
    public final List<Object> providerInterceptors() {
        return (List) this.LIZ.getValue();
    }
}
