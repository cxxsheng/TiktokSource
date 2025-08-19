package X;

import com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider;
import com.bytedance.ttnet.ITTNetDepend;
import java.util.List;

/* renamed from: X.1A5N, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A5N implements C1A3Y {
    public static volatile C1A5N LIZJ;
    public ICronetAppProvider LIZ;
    public ITTNetDepend LIZIZ;

    public final List<String> LIZ() {
        ICronetAppProvider iCronetAppProvider = this.LIZ;
        if (iCronetAppProvider != null) {
            return iCronetAppProvider.getAbSdkVersion();
        }
        return null;
    }

    public static C1A5N LIZIZ() {
        if (LIZJ == null) {
            synchronized (C1A5N.class) {
                if (LIZJ == null) {
                    LIZJ = new C1A5N();
                }
            }
        }
        return LIZJ;
    }
}
