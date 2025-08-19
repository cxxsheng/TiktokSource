package X;

import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17zE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21250917zE {
    @JvmStatic
    public static C21251017zF LIZ(Class javaClass) {
        Intrinsics.checkNotNullParameter(javaClass, "javaClass");
        ConcurrentHashMap<Class<?>, C21251017zF> concurrentHashMap = ReflectiveFlexDataNode.classInfoCache;
        C21251017zF c21251017zF = concurrentHashMap.get(javaClass);
        if (c21251017zF != null) {
            return c21251017zF;
        }
        if (Intrinsics.areEqual(javaClass, Object.class)) {
            return null;
        }
        C21251017zF c21251017zF2 = new C21251017zF(javaClass);
        concurrentHashMap.put(javaClass, c21251017zF2);
        return c21251017zF2;
    }
}
