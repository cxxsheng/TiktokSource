package X;

import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0INm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C469750INm {
    public final ConcurrentHashMap<String, Object> LIZ = new ConcurrentHashMap<>();
    public final CopyOnWriteArrayList<C0INN> LIZIZ = new CopyOnWriteArrayList<>();

    public static C469750INm LIZ() {
        return C469760INn.LIZ;
    }

    public C469750INm() {
        C0IT3.LIZ();
    }

    public final void LIZIZ(Object obj, String str) {
        if (this.LIZ.containsKey(str) && this.LIZ.get(str) != null && !this.LIZ.get(str).equals(obj)) {
            Iterator<C0INN> it = this.LIZIZ.iterator();
            while (it.hasNext()) {
                it.next().LIZ(obj, str);
            }
        } else if (!this.LIZ.containsKey(str)) {
            Iterator<C0INN> it2 = this.LIZIZ.iterator();
            while (it2.hasNext()) {
                it2.next().LIZ(obj, str);
            }
        } else {
            TTVideoEngineLog.d("PortraitEngine", "same label");
        }
        this.LIZ.put(str, obj);
    }
}
