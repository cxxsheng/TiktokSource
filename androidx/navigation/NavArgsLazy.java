package androidx.navigation;

import X.C811560Vln;
import android.os.Bundle;
import androidx.collection.RenamedArrayMap;
import androidx.navigation.NavArgs;
import com.GlobalProxyLancet;
import java.lang.reflect.Method;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* loaded from: classes13.dex */
public final class NavArgsLazy<Args extends NavArgs> implements Lazy<Args> {
    public final KClass<Args> a;
    public final Function0<Bundle> b;
    public Args c;

    @Override // kotlin.Lazy
    public final boolean isInitialized() {
        if (this.c != null) {
            return true;
        }
        return false;
    }

    @Override // kotlin.Lazy
    public final Object getValue() throws NoSuchMethodException, SecurityException {
        Args args = this.c;
        if (args == null) {
            Bundle bundleInvoke = this.b.invoke();
            RenamedArrayMap<KClass<? extends NavArgs>, Method> renamedArrayMap = C811560Vln.LIZIZ;
            Method method = renamedArrayMap.get(this.a);
            if (method == null) {
                method = JvmClassMappingKt.getJavaClass((KClass) this.a).getMethod("fromBundle", (Class[]) Arrays.copyOf(C811560Vln.LIZ, 1));
                renamedArrayMap.put(this.a, method);
                Intrinsics.checkNotNullExpressionValue(method, "navArgsClass.java.getMet…hod\n                    }");
            }
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[]{bundleInvoke});
            Intrinsics.checkNotNull(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, "null cannot be cast to non-null type Args of androidx.navigation.NavArgsLazy");
            Args args2 = (Args) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
            this.c = args2;
            return args2;
        }
        return args;
    }

    public NavArgsLazy(KClass<Args> navArgsClass, Function0<Bundle> argumentProducer) {
        Intrinsics.checkNotNullParameter(navArgsClass, "navArgsClass");
        Intrinsics.checkNotNullParameter(argumentProducer, "argumentProducer");
        this.a = navArgsClass;
        this.b = argumentProducer;
    }
}
