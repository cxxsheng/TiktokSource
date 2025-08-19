package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostFeed;
import java.util.List;

/* renamed from: X.0mcr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1407660mcr implements InterfaceC926810a7I {
    public final List<C2284211EMe> LIZ() {
        IHostFeed iHostFeed = (IHostFeed) ServiceManager.getService(IHostFeed.class);
        if (iHostFeed != null) {
            return iHostFeed.getTabList();
        }
        return null;
    }
}
