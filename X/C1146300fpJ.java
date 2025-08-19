package X;

import com.bytedance.ies.xbridge.XBridge;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fpJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1146300fpJ {
    public static List<String> LIZ = new ArrayList();

    public static void LIZ(Class cls, String str) {
        List<String> list = LIZ;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(it.next(), str)) {
                    return;
                }
            }
        }
        XBridge.INSTANCE.registerMethod(cls, XBridgePlatformType.ALL, "sif_x_bridge");
    }
}
