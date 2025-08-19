package X;

import androidx.core.util.Pools;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0jYL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1289540jYL {
    public static final Pools.SynchronizedPool<C1289540jYL> LIZJ = new Pools.SynchronizedPool<>(10);
    public final Map LIZ = new HashMap();
    public Map LIZIZ;

    public final JSONObject LIZJ() {
        return new JSONObject(this.LIZ);
    }

    public final void LIZ(Object obj, String str) {
        ((HashMap) this.LIZ).put(str, obj);
    }

    public final void LIZIZ(String str, String str2) {
        ((HashMap) this.LIZ).put(str, str2);
    }
}
