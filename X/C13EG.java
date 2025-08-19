package X;

import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.13EG, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13EG implements InterfaceC19932112s0 {
    public C13EJ LIZ = new C13EJ(0);
    public final Map<String, Object> LIZIZ = new LinkedHashMap();
    public final Map<String, Map<String, Object>> LIZJ = new LinkedHashMap();
    public final List<String> LIZLLL = new ArrayList();
    public final ReentrantLock LJ = new ReentrantLock();
    public final PthreadTimer LJFF = new PthreadTimer("DolphinFeaturesService");

    public final void LJIILJJIL() {
        this.LJFF.cancel();
    }

    public final void LJIILIIL(C13EJ config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        if (config.LIZJ > 0) {
            long j = 1000 * this.LIZ.LIZJ;
            this.LJFF.schedule(new TransmitTimerTask() { // from class: X.13EF
                public CallbackRunnable _d_p;

                @Override // java.util.TimerTask, java.lang.Runnable
                public final void run() {
                    try {
                        StackCarrier.replay(this);
                        LIZ();
                    } finally {
                        StackCarrier.restore(this);
                    }
                }

                public final void LIZ() {
                    C13EG c13eg = this.b;
                    c13eg.LJ.lock();
                    int size = c13eg.LIZJ.size() - c13eg.LIZ.LIZ;
                    if (size > 0) {
                        Iterator it = ((ArrayList) c13eg.LIZLLL).iterator();
                        while (it.hasNext()) {
                            Object next = it.next();
                            it.remove();
                            c13eg.LIZJ.remove(next);
                            size--;
                            if (size <= 0) {
                                break;
                            }
                        }
                    }
                    int size2 = c13eg.LIZIZ.size() - c13eg.LIZ.LIZIZ;
                    if (size2 > 0) {
                        Iterator it2 = ((LinkedHashMap) c13eg.LIZIZ).entrySet().iterator();
                        while (it2.hasNext()) {
                            it2.remove();
                            size2--;
                            if (size2 <= 0) {
                                break;
                            }
                        }
                    }
                    c13eg.LJ.unlock();
                }
            }, j, j);
        }
    }

    @Override // X.InterfaceC19932112s0
    public final String LIZIZ(String name, String str) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LJ.lock();
        if (str == null) {
            str = "";
        }
        Object objLJIIL = LJIIL(name, str);
        this.LJ.unlock();
        if (objLJIIL == null || !(objLJIIL instanceof String)) {
            return "";
        }
        return (String) objLJIIL;
    }

    @Override // X.InterfaceC19932112s0
    public final synchronized boolean LIZJ(String name, JSONArray value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        if (name.length() == 0) {
            return false;
        }
        this.LJ.lock();
        this.LIZIZ.put(name, value);
        this.LJ.unlock();
        return true;
    }

    @Override // X.InterfaceC19932112s0
    public final JSONObject LIZLLL(String name, String str) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LJ.lock();
        if (str == null) {
            str = "";
        }
        Object objLJIIL = LJIIL(name, str);
        this.LJ.unlock();
        if (objLJIIL == null || !(objLJIIL instanceof JSONObject)) {
            return null;
        }
        return (JSONObject) objLJIIL;
    }

    @Override // X.InterfaceC19932112s0
    public final JSONArray LJ(String name, String str) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LJ.lock();
        if (str == null) {
            str = "";
        }
        Object objLJIIL = LJIIL(name, str);
        this.LJ.unlock();
        if (objLJIIL == null || !(objLJIIL instanceof JSONArray)) {
            return null;
        }
        return (JSONArray) objLJIIL;
    }

    @Override // X.InterfaceC19932112s0
    public final synchronized boolean LJI(String name, JSONObject value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        if (name.length() == 0) {
            return false;
        }
        this.LJ.lock();
        this.LIZIZ.put(name, value);
        this.LJ.unlock();
        return true;
    }

    @Override // X.InterfaceC19932112s0
    public final synchronized boolean LJII(float f, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (name.length() == 0) {
            return false;
        }
        this.LJ.lock();
        this.LIZIZ.put(name, Float.valueOf(f));
        this.LJ.unlock();
        return true;
    }

    @Override // X.InterfaceC19932112s0
    public final float LJIIIIZZ(String name, String str) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LJ.lock();
        if (str == null) {
            str = "";
        }
        Object objLJIIL = LJIIL(name, str);
        this.LJ.unlock();
        if (objLJIIL == null || !(objLJIIL instanceof Float)) {
            return -1.0f;
        }
        return ((Number) objLJIIL).floatValue();
    }

    @Override // X.InterfaceC19932112s0
    public final synchronized boolean LJIIIZ(String name, String value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        if (name.length() == 0) {
            return false;
        }
        this.LJ.lock();
        this.LIZIZ.put(name, value);
        this.LJ.unlock();
        return true;
    }

    public final Object LJIIL(String str, String str2) {
        if (str2.length() > 0) {
            Map map = (Map) ((LinkedHashMap) this.LIZJ).get(str2);
            if (map != null) {
                return map.get(str);
            }
            return null;
        }
        return ((LinkedHashMap) this.LIZIZ).get(str);
    }

    @Override // X.InterfaceC19932112s0
    public final void LIZ(String name, String value, String itemId) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        this.LJ.lock();
        Map<String, Object> linkedHashMap = (Map) ((LinkedHashMap) this.LIZJ).get(itemId);
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap<>();
            this.LIZJ.put(itemId, linkedHashMap);
            ((ArrayList) this.LIZLLL).add(itemId);
        }
        linkedHashMap.put(name, value);
        this.LJ.unlock();
    }

    @Override // X.InterfaceC19932112s0
    public final void LJFF(String name, JSONArray value, String itemId) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        this.LJ.lock();
        Map<String, Object> linkedHashMap = (Map) ((LinkedHashMap) this.LIZJ).get(itemId);
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap<>();
            this.LIZJ.put(itemId, linkedHashMap);
            ((ArrayList) this.LIZLLL).add(itemId);
        }
        linkedHashMap.put(name, value);
        this.LJ.unlock();
    }

    @Override // X.InterfaceC19932112s0
    public final void LJIIJ(String name, float f, String itemId) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        this.LJ.lock();
        Map<String, Object> linkedHashMap = (Map) ((LinkedHashMap) this.LIZJ).get(itemId);
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap<>();
            this.LIZJ.put(itemId, linkedHashMap);
            ((ArrayList) this.LIZLLL).add(itemId);
        }
        linkedHashMap.put(name, Float.valueOf(f));
        this.LJ.unlock();
    }

    @Override // X.InterfaceC19932112s0
    public final void LJIIJJI(String name, String itemId, JSONObject value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        this.LJ.lock();
        Map<String, Object> linkedHashMap = (Map) ((LinkedHashMap) this.LIZJ).get(itemId);
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap<>();
            this.LIZJ.put(itemId, linkedHashMap);
            ((ArrayList) this.LIZLLL).add(itemId);
        }
        linkedHashMap.put(name, value);
        this.LJ.unlock();
    }
}
