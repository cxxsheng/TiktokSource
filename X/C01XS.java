package X;

import com.bytedance.android.auto_tracker.util.ServiceManager;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.01XS, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01XS {
    public static void LIZ(Map map) {
        ConcurrentHashMap<Class<?>, C01XR> concurrentHashMap = ServiceManager.LIZ;
        C01XR c01xr = ServiceManager.LIZ.get(C01XQ.class);
        Object obj = null;
        if (!(c01xr instanceof C01XR)) {
            c01xr = null;
        }
        C01XR c01xr2 = c01xr;
        if (c01xr2 == null) {
            Object obj2 = ((ConcurrentHashMap) ServiceManager.LIZIZ.getValue()).get(C01XQ.class);
            if (obj2 instanceof C01XR) {
                obj = obj2;
            }
            c01xr2 = (C01XR) obj;
        }
        C01XQ c01xq = (C01XQ) c01xr2;
        if (c01xq != null) {
            c01xq.onEvent(map);
        }
    }
}
