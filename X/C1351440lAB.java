package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.discover.DiscoveryServiceImpl;
import com.ss.android.ugc.aweme.discover.IDiscoveryService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;

/* renamed from: X.0lAB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1351440lAB implements IDiscoveryService {
    public static final C1351440lAB LIZIZ = new C1351440lAB();
    public final /* synthetic */ IDiscoveryService LIZ;

    @Override // com.ss.android.ugc.aweme.discover.IDiscoveryService
    public final boolean LIZ(int i, Aweme aweme) {
        return this.LIZ.LIZ(i, aweme);
    }

    @Override // com.ss.android.ugc.aweme.discover.IDiscoveryService
    public final boolean LIZIZ(int i, User user) {
        return this.LIZ.LIZIZ(i, user);
    }

    @Override // com.ss.android.ugc.aweme.discover.IDiscoveryService
    public final InterfaceC1351310l9y getItemListChangeViewRefHolder() {
        return this.LIZ.getItemListChangeViewRefHolder();
    }

    public C1351440lAB() {
        IDiscoveryService iDiscoveryServiceLIZJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDiscoveryService.class, false);
        if (serviceFromMap != null) {
            iDiscoveryServiceLIZJ = (IDiscoveryService) serviceFromMap;
        } else {
            iDiscoveryServiceLIZJ = DiscoveryServiceImpl.LIZJ();
        }
        this.LIZ = iDiscoveryServiceLIZJ;
    }
}
