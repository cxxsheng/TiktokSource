package X;

import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.0Hws, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C461710Hws {
    public static Set<String> LIZ;

    public static Object LIZ(Object obj, Method method, Object... objArr) {
        Set<String> set = LIZ;
        if (set != null && !((HashSet) set).contains(method.getName())) {
            return method.invoke(obj, objArr);
        }
        if (!HeliosOptimize.shouldSkip(110000, method)) {
            Object[] objArr2 = {obj, objArr};
            if (!HeliosOptimize.shouldSkip(110000, method, objArr2)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(true, "(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;");
                extraInfo.setHashTokenValue(85919319);
                extraInfo.psm = 0;
                Result resultPreInvoke = heliosApiHook.preInvoke(110000, "java/lang/reflect/Method", "invoke", method, objArr2, "java.lang.Object", extraInfo);
                if (resultPreInvoke.isIntercept()) {
                    heliosApiHook.postInvoke(110000, "java/lang/reflect/Method", "invoke", method, objArr2, resultPreInvoke.getReturnValue(), extraInfo, false);
                    return resultPreInvoke.getReturnValue();
                }
                Object objInvoke = method.invoke(obj, objArr);
                heliosApiHook.postInvoke(110000, "java/lang/reflect/Method", "invoke", method, objArr2, objInvoke, extraInfo, true);
                return objInvoke;
            }
        }
        return method.invoke(obj, objArr);
    }
}
