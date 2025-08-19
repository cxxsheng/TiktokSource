package X;

import com.bytedance.android.anya.BaseMVIDataStore;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.17df, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21117217df<DATA_STORE extends BaseMVIDataStore<?>> implements InterfaceC21118017dn {
    public final Map<C21117117de<?, ?>, Object> LIZ = new LinkedHashMap();
    public volatile boolean LIZIZ;

    @Override // X.InterfaceC21118017dn
    public final <T> T LIZIZ(InterfaceC21118217dp<DATA_STORE, T> interfaceC21118217dp) {
        C21117117de c21117117de = (C21117117de) interfaceC21118217dp;
        if (!this.LIZIZ) {
            return (T) c21117117de.LIZ();
        }
        "Changes are already published. Consider using mutate{...} or mutateExternal{...} in async callbacks.".toString();
        throw new IllegalStateException("Changes are already published. Consider using mutate{...} or mutateExternal{...} in async callbacks.");
    }

    @Override // X.InterfaceC21118017dn
    public final <T> void LIZ(InterfaceC21118217dp<DATA_STORE, T> interfaceC21118217dp, T t2) {
        C21117117de<?, ?> c21117117de = (C21117117de) interfaceC21118217dp;
        if (!this.LIZIZ) {
            Object objLIZ = c21117117de.LIZ();
            Map<Object, Object> map = c21117117de.b.d;
            if (t2 == null) {
                t2 = (T) C21109517cQ.LIZ;
            }
            ((ConcurrentHashMap) map).put(c21117117de, t2);
            if (!this.LIZ.containsKey(c21117117de)) {
                this.LIZ.put(c21117117de, objLIZ);
                return;
            }
            return;
        }
        "Changes are already published. Consider using mutate{...} or mutateExternal{...} in async callbacks.".toString();
        throw new IllegalStateException("Changes are already published. Consider using mutate{...} or mutateExternal{...} in async callbacks.");
    }
}
