package X;

import com.ss.ttvideoengine.TTVideoEngine;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0IKj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C468940IKj {
    public static volatile C468940IKj LIZIZ;
    public final Map<Integer, WeakReference<TTVideoEngine>> LIZ = new ConcurrentHashMap();

    public static C468940IKj LIZIZ() {
        if (LIZIZ == null) {
            synchronized (C468940IKj.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C468940IKj();
                }
            }
        }
        return LIZIZ;
    }

    public final void LIZ(TTVideoEngine tTVideoEngine) {
        if (tTVideoEngine == null) {
            return;
        }
        if (!((ConcurrentHashMap) this.LIZ).containsKey(Integer.valueOf(tTVideoEngine.hashCode()))) {
            ((ConcurrentHashMap) this.LIZ).put(Integer.valueOf(tTVideoEngine.hashCode()), new WeakReference(tTVideoEngine));
        }
    }
}
