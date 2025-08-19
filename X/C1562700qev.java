package X;

import com.bytedance.lynx.hybrid.IKitInitParam;
import com.bytedance.lynx.hybrid.base.HybridKitType;
import com.bytedance.lynx.hybrid.base.IKitView;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0qev, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1562700qev {
    public static final Map<String, WeakReference<IKitView>> LIZ = new LinkedHashMap();
    public static final Map<String, WeakReference<IKitView>> LIZIZ = new LinkedHashMap();

    public static void LIZ(IKitView iKitView) {
        HybridKitType type;
        if (iKitView != null) {
            String containerId = iKitView.getHybridContext().getContainerId();
            IKitInitParam iKitInitParam = iKitView.getHybridContext().LIZLLL;
            if (iKitInitParam != null && (type = iKitInitParam.getType()) != null) {
                int i = C1563140qfd.LIZ[type.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        LIZIZ.put(containerId, new WeakReference<>(iKitView));
                        return;
                    }
                    return;
                }
                LIZ.put(containerId, new WeakReference<>(iKitView));
            }
        }
    }

    public static IKitView LIZIZ(String str) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) LIZIZ;
        if (linkedHashMap.get(str) != null) {
            Reference reference = (Reference) linkedHashMap.get(str);
            if (reference != null) {
                return (IKitView) reference.get();
            }
            return null;
        }
        Reference reference2 = (Reference) ((LinkedHashMap) LIZ).get(str);
        if (reference2 != null) {
            return (IKitView) reference2.get();
        }
        return null;
    }
}
