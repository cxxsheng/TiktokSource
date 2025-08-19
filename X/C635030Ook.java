package X;

import com.GlobalProxyLancet;
import java.lang.reflect.Method;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS540S0200000_15;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ook, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C635030Ook {
    public final Lazy LIZ;
    public final Class<?> LIZIZ;
    public final String LIZJ;

    public final Object LIZ(Object obj, Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Method method = (Method) this.LIZ.getValue();
        if (method != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, Arrays.copyOf(params, params.length));
        }
        return null;
    }

    public C635030Ook(Class clazz, Class... params) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZIZ = clazz;
        this.LIZJ = "getThemeResId";
        this.LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS540S0200000_15(this, params, 82));
    }
}
