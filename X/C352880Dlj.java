package X;

import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.common.protocol.data.NodeData;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0Dlj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C352880Dlj {
    @JvmStatic
    public static final C0E6Y LIZ(YaTaInstance yaTaInstance, String targetComponentName, String targetYataKey) {
        List<C0E6Y> listLJIJ;
        Object objLJIIIZ;
        Intrinsics.checkNotNullParameter(targetComponentName, "targetComponentName");
        Intrinsics.checkNotNullParameter(targetYataKey, "targetYataKey");
        Object obj = null;
        if (yaTaInstance == null || (listLJIJ = yaTaInstance.LJIJ(targetComponentName)) == null) {
            return null;
        }
        Iterator<T> it = listLJIJ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            NodeData nodeData = ((C0E6Y) next).getNodeInfo().getNodeData();
            if (nodeData != null) {
                objLJIIIZ = nodeData.LJIIIZ("yata_key", Reflection.getOrCreateKotlinClass(String.class));
                if (!(objLJIIIZ instanceof String)) {
                    objLJIIIZ = null;
                }
            } else {
                objLJIIIZ = null;
            }
            if (Intrinsics.areEqual(objLJIIIZ, targetYataKey)) {
                obj = next;
                break;
            }
        }
        return (C0E6Y) obj;
    }

    @JvmStatic
    public static final int LIZIZ(YaTaInstance yaTaInstance, String targetComponentName, String targetYataKey) {
        List<C0E6Y> listLJIILLIIL;
        Intrinsics.checkNotNullParameter(targetComponentName, "targetComponentName");
        Intrinsics.checkNotNullParameter(targetYataKey, "targetYataKey");
        if (yaTaInstance != null && (listLJIILLIIL = yaTaInstance.LJIILLIIL("body")) != null) {
            int i = 0;
            for (C0E6Y c0e6y : listLJIILLIIL) {
                if (Intrinsics.areEqual(c0e6y.LJIJ(), targetComponentName)) {
                    NodeData nodeData = c0e6y.getNodeInfo().getNodeData();
                    Object obj = null;
                    if (nodeData != null) {
                        Object objLJIIIZ = nodeData.LJIIIZ("yata_key", Reflection.getOrCreateKotlinClass(String.class));
                        if (objLJIIIZ instanceof String) {
                            obj = objLJIIIZ;
                        }
                    }
                    if (Intrinsics.areEqual(obj, targetYataKey)) {
                        return i;
                    }
                }
                i++;
            }
        }
        return -1;
    }
}
