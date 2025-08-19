package X;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.ipc.annotation.Callback;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.1DmJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public abstract class AbstractC2269961DmJ {
    public final ConcurrentHashMap<String, Class<?>> LIZ = new ConcurrentHashMap<>();

    public final void LIZ(Method method, boolean z) {
        Class<?>[] parameterTypes = method.getParameterTypes();
        Annotation[][] parameterAnnotations = method.getParameterAnnotations();
        if (parameterTypes.length == 0 && parameterAnnotations.length == 0) {
            return;
        }
        if (parameterTypes.length != parameterAnnotations.length) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cacheCallbackClassOfMethod parameter error, method=");
            sb.append(method.getName());
            sb.append(", paramCls.length=");
            sb.append(parameterTypes.length);
            sb.append(", paramAnnotations.length=");
            sb.append(parameterAnnotations.length);
            sb.append(", from ");
            sb.append(method.getDeclaringClass());
            BdpLogger.e("IPC_Invoker", StringBuilderCache.release(sb));
            String name = method.getDeclaringClass().getName();
            String name2 = method.getName();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("cache_callback_");
            sb2.append(parameterTypes.length);
            sb2.append("_");
            sb2.append(parameterAnnotations.length);
            C2270161Dmd.LJIILJJIL("parse_parameter_error", name, name2, StringBuilderCache.release(sb2));
            StringBuilder sb3 = new StringBuilder("parameterType: \n");
            for (Class<?> cls : parameterTypes) {
                sb3.append(cls.getName());
                sb3.append("\n");
            }
            BdpLogger.e("IPC_Invoker", sb3.toString());
            StringBuilder sb4 = new StringBuilder("parameterAnnotationsArray: \n");
            for (Annotation[] annotationArr : parameterAnnotations) {
                sb4.append(Arrays.toString(annotationArr));
                sb4.append("\n");
            }
            BdpLogger.e("IPC_Invoker", sb4.toString());
            return;
        }
        for (int i = 0; i < parameterTypes.length; i++) {
            Class<?> cls2 = parameterTypes[i];
            Annotation[] annotationArr2 = parameterAnnotations[i];
            boolean z2 = C2270161Dmd.LIZ;
            if (annotationArr2 != null && annotationArr2.length > 0) {
                int length = annotationArr2.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    }
                    if (annotationArr2[i2] instanceof Callback) {
                        String simpleName = cls2.getSimpleName();
                        if (z) {
                            this.LIZ.putIfAbsent(simpleName, cls2);
                        } else {
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("handleCallbackClass unRegister: ");
                            sb5.append(simpleName);
                            BdpLogger.i("IPC_Invoker", StringBuilderCache.release(sb5));
                            BdpLogger.i("IPC_Invoker", "handleCallbackClass unRegister avoid Can't find callback class");
                        }
                    } else {
                        i2++;
                    }
                }
            }
        }
    }
}
