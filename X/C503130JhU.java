package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JhU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C503130JhU {
    public volatile int LIZ;
    public final Map<Integer, Object> LIZIZ = new LinkedHashMap();

    public final Object LIZIZ(int i) {
        Object obj;
        synchronized (this.LIZIZ) {
            obj = ((LinkedHashMap) this.LIZIZ).get(Integer.valueOf(i));
            if (obj == null) {
                obj = new Object();
                this.LIZIZ.put(Integer.valueOf(i), obj);
            }
        }
        return obj;
    }

    public final boolean LIZ(int i, Function0<Unit> loader) {
        Intrinsics.checkNotNullParameter(loader, "loader");
        if ((this.LIZ & i) == i) {
            return false;
        }
        Object objLIZIZ = LIZIZ(i);
        synchronized (objLIZIZ) {
            if ((this.LIZ & i) == i) {
                return false;
            }
            loader.invoke();
            synchronized (this) {
                this.LIZ = i | this.LIZ;
            }
            objLIZIZ.notifyAll();
            return true;
        }
    }
}
