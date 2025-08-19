package X;

import com.lynx.animax.util.AnimaXLog;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0wOu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1783410wOu {
    public final Map<Class<? extends InterfaceC1783370wOq>, InterfaceC1783370wOq> LIZ = new ConcurrentHashMap();
    public final C1139520feN LIZIZ;

    public C1783410wOu(C1139520feN c1139520feN) {
        this.LIZIZ = c1139520feN;
    }

    public final <T extends InterfaceC1783370wOq> T LIZ(Class<T> cls) {
        Object obj = ((ConcurrentHashMap) this.LIZ).get(cls);
        if (obj != null) {
            return cls.cast(obj);
        }
        if (C1783420wOv.LIZIZ == null) {
            synchronized (C1783420wOv.class) {
                if (C1783420wOv.LIZIZ == null) {
                    C1783420wOv.LIZIZ = new C1783420wOv();
                }
            }
        }
        C1783420wOv c1783420wOv = C1783420wOv.LIZIZ;
        C1139520feN c1139520feN = this.LIZIZ;
        Map map = (Map) ((ConcurrentHashMap) c1783420wOv.LIZ).get(c1139520feN);
        if (map != null && map.containsKey(cls)) {
            return (T) map.get(cls);
        }
        AnimaXLog.LIZ("AnimaXServiceCenter", String.format("%s is unregistered in scope %s", cls.getSimpleName(), c1139520feN));
        return null;
    }
}
