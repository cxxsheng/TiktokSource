package X;

import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.0B0Z, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0B0Z {
    public final HashMap<String, WeakReference<C12KO>> LIZ = new HashMap<>();
    public final HashMap<String, WeakReference<AnonymousClass1200>> LIZIZ = new HashMap<>();

    public final void LIZ() {
        if (this.LIZ.size() >= 200) {
            Iterator<Map.Entry<String, WeakReference<C12KO>>> it = this.LIZ.entrySet().iterator();
            while (it.hasNext()) {
                if (it.next().getValue().get() == null) {
                    it.remove();
                }
            }
        }
        if (this.LIZIZ.size() >= 200) {
            Iterator<Map.Entry<String, WeakReference<AnonymousClass1200>>> it2 = this.LIZIZ.entrySet().iterator();
            while (it2.hasNext()) {
                if (it2.next().getValue().get() == null) {
                    it2.remove();
                }
            }
        }
    }
}
