package X;

import com.bytedance.jarvis.experiencemap.grading.LoadLevel;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.13nv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20161613nv {
    public static volatile C20161613nv LIZIZ;
    public final Map<String, C20161813nx<?>> LIZ = new ConcurrentHashMap();

    public static C20161613nv LIZ() {
        if (LIZIZ == null) {
            synchronized (C20161613nv.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C20161613nv();
                }
            }
        }
        return LIZIZ;
    }

    public final C20159313nY LIZIZ() {
        C20159313nY c20159313nY;
        C20161813nx c20161813nx = (C20161813nx) ((ConcurrentHashMap) this.LIZ).get("CPU");
        if (c20161813nx != null) {
            synchronized (c20161813nx) {
                LoadLevel loadLevel = c20161813nx.LJFF;
                double d = c20161813nx.LJI;
                c20161813nx.LIZLLL.getType();
                c20159313nY = new C20159313nY(loadLevel, d);
            }
            return c20159313nY;
        }
        return null;
    }
}
