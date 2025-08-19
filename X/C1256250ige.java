package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.launcher.config.impl.RouterManagerConfigImpl;
import com.ss.android.ugc.aweme.router.IRouterManagerConfig;

/* renamed from: X.0ige, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1256250ige<T> {
    public volatile boolean LIZ;
    public InterfaceC2249151Ctq LIZIZ;

    public final InterfaceC2249151Ctq LIZ() {
        IRouterManagerConfig routerManagerConfigImpl;
        InterfaceC2249151Ctq interfaceC2249151Ctq = this.LIZIZ;
        if (interfaceC2249151Ctq != null) {
            return interfaceC2249151Ctq;
        }
        if (this.LIZ) {
            return this.LIZIZ;
        }
        synchronized (this) {
            if (this.LIZ) {
                return this.LIZIZ;
            }
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IRouterManagerConfig.class, false);
            if (serviceFromMap != null) {
                routerManagerConfigImpl = (IRouterManagerConfig) serviceFromMap;
            } else {
                routerManagerConfigImpl = new RouterManagerConfigImpl();
            }
            this.LIZIZ = routerManagerConfigImpl.LIZIZ();
            this.LIZ = true;
            return this.LIZIZ;
        }
    }
}
