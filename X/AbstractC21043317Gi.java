package X;

import com.bytedance.android.live.revenue.platform.network.api.INetworkService;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.17Gi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public abstract class AbstractC21043317Gi {
    public abstract List<AbstractC21067417Pp> LIZ();

    public abstract INetworkService.Biz LIZIZ();

    public AbstractC21043317Gi() {
        Iterator<T> it = LIZ().iterator();
        while (it.hasNext()) {
            ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJIJJ(LIZIZ(), (AbstractC21067417Pp) it.next());
        }
    }
}
