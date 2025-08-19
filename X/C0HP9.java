package X;

import androidx.lifecycle.GeneratedAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0HP9, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HP9 {
    public static final Map<Class<?>, Integer> LIZ = new HashMap();
    public static final Map<Class<?>, List<Constructor<? extends GeneratedAdapter>>> LIZIZ = new HashMap();

    @JvmStatic
    public static final String LIZIZ(String className) {
        Intrinsics.checkNotNullParameter(className, "className");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(StringsKt__StringsJVMKt.replace$default(className, ".", "_", false, 4, (Object) null));
        sb.append("_LifecycleAdapter");
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x010a A[PHI: r5
      0x010a: PHI (r5v1 java.util.ArrayList) = (r5v0 java.util.ArrayList), (r5v0 java.util.ArrayList), (r5v6 java.util.ArrayList) binds: [B:41:0x00e2, B:43:0x00ea, B:46:0x00f8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0148 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZJ(java.lang.Class r8) throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 349
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0HP9.LIZJ(java.lang.Class):int");
    }

    public static GeneratedAdapter LIZ(Constructor constructor, Object obj) {
        try {
            Object objNewInstance = constructor.newInstance(obj);
            Intrinsics.checkNotNullExpressionValue(objNewInstance, "{\n            constructo…tance(`object`)\n        }");
            return (GeneratedAdapter) objNewInstance;
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        } catch (InstantiationException e2) {
            throw new RuntimeException(e2);
        } catch (InvocationTargetException e3) {
            throw new RuntimeException(e3);
        }
    }
}
