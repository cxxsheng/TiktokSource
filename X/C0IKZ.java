package X;

import com.ss.ttm.player.TraitObject;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.0IKZ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IKZ {
    public final Map<Integer, TraitObject> LIZ = new HashMap();

    public final void LIZIZ() {
        if (((HashMap) this.LIZ).size() <= 0) {
            return;
        }
        HashMap map = new HashMap();
        synchronized (this) {
            map.putAll(this.LIZ);
            ((HashMap) this.LIZ).clear();
        }
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            ((TraitObject) ((Map.Entry) it.next()).getValue()).release();
        }
    }

    public final void LIZ(int i, TraitObject traitObject) {
        synchronized (this) {
            TraitObject traitObject2 = (TraitObject) ((HashMap) this.LIZ).get(Integer.valueOf(i));
            if (traitObject2 == null) {
                if (traitObject == null) {
                    return;
                }
            } else if (traitObject2 == traitObject || (traitObject2 != null && traitObject2.sameAs(traitObject))) {
                return;
            }
            ((HashMap) this.LIZ).put(Integer.valueOf(i), traitObject);
            if (traitObject2 != null) {
                traitObject2.release();
            }
        }
    }
}
