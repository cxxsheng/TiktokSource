package X;

import com.bytedance.ieslivestreamsdk.nodes.NodeName;
import com.bytedance.live.pipenode.VeLivePipeNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Oc8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C627210Oc8 {
    public static String LIZ(VeLivePipeNode node) {
        Intrinsics.checkNotNullParameter(node, "node");
        Class<?>[] interfaces = node.getClass().getInterfaces();
        Intrinsics.checkNotNullExpressionValue(interfaces, "node.javaClass.interfaces");
        if (interfaces.length != 0) {
            for (Class<?> cls : interfaces) {
                if (cls.isAnnotationPresent(NodeName.class)) {
                    String simpleName = cls.getSimpleName();
                    Intrinsics.checkNotNullExpressionValue(simpleName, "i.simpleName");
                    return simpleName;
                }
            }
        }
        String simpleName2 = node.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName2, "node.javaClass.simpleName");
        return simpleName2;
    }
}
