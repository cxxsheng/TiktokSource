package androidx.lifecycle.compose;

import X.C0FH9;
import X.C385940Exx;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import kotlin.Deprecated;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class LocalLifecycleOwnerKt {
    public static final C0FH9<LifecycleOwner> LIZ;

    static {
        Object objCreateFailure;
        Object obj = null;
        try {
            ClassLoader classLoader = LifecycleOwner.class.getClassLoader();
            Intrinsics.checkNotNull(classLoader);
            Method method = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(classLoader, "androidx.compose.ui.platform.AndroidCompositionLocals_androidKt").getMethod("getLocalLifecycleOwner", new Class[0]);
            Annotation[] annotations = method.getAnnotations();
            int length = annotations.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    if (annotations[i] instanceof Deprecated) {
                        break;
                    } else {
                        i++;
                    }
                } else {
                    Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[0]);
                    if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke instanceof C0FH9) {
                        objCreateFailure = (C0FH9) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
                    }
                }
            }
            objCreateFailure = null;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        C0FH9<LifecycleOwner> c385940Exx = (C0FH9) obj;
        if (c385940Exx == null) {
            c385940Exx = new C385940Exx<>(AFLambdaS304S0000000_8.get$arr$(62));
        }
        LIZ = c385940Exx;
    }
}
