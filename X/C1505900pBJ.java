package X;

import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pBJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1505900pBJ {
    public static final ConcurrentHashMap<Class<? extends IDLXBridgeMethod>, C1505910pBK> LIZ = new ConcurrentHashMap<>();

    public static Class LIZJ(Class clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return LIZIZ(clazz, XBridgeParamModel.class);
    }

    public static void LIZ(Class clazz, C1505910pBK methodModelBean) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(methodModelBean, "methodModelBean");
        ConcurrentHashMap<Class<? extends IDLXBridgeMethod>, C1505910pBK> concurrentHashMap = LIZ;
        if (!concurrentHashMap.containsKey(clazz)) {
            concurrentHashMap.put(clazz, methodModelBean);
        }
    }

    public static Class LIZIZ(Class clazz, Class annotation) {
        C1505910pBK c1505910pBK;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(annotation, "annotation");
        if (Intrinsics.areEqual(annotation, XBridgeParamModel.class)) {
            C1505910pBK c1505910pBK2 = LIZ.get(clazz);
            if (c1505910pBK2 == null) {
                return null;
            }
            return c1505910pBK2.LIZ;
        }
        if (!Intrinsics.areEqual(annotation, XBridgeResultModel.class) || (c1505910pBK = LIZ.get(clazz)) == null) {
            return null;
        }
        return c1505910pBK.LIZIZ;
    }
}
