package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iQI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1246110iQI {
    public static C833280Wfj LIZ(C1246130iQK c1246130iQK) {
        Object obj = c1246130iQK.e;
        if (obj != null && (obj instanceof Method)) {
            StringBuilder sb = StringBuilderCache.get();
            Method method = (Method) obj;
            Class<?> declaringClass = method.getDeclaringClass();
            Intrinsics.checkExpressionValueIsNotNull(declaringClass, "thisOrClass.declaringClass");
            sb.append(declaringClass.getName());
            sb.append('.');
            sb.append(method.getName());
            String strRelease = StringBuilderCache.release(sb);
            C1246840iRT.LJ.getClass();
            Integer numLIZIZ = C1246840iRT.LIZIZ(C1246840iRT.LIZ.get(strRelease));
            if (numLIZIZ != null) {
                int iIntValue = numLIZIZ.intValue();
                c1246130iQK.a = Integer.valueOf(iIntValue);
                return new C833280Wfj(iIntValue);
            }
            return null;
        }
        return null;
    }
}
