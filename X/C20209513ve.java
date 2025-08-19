package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.discovery.service.IDuoshanDiscoveryService;
import com.ss.android.ugc.aweme.discovery.service.defaultImpl.DuoshanDiscoveryServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13ve, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20209513ve implements IDuoshanDiscoveryService {
    public static final C20209513ve LIZIZ = new C20209513ve();
    public final /* synthetic */ IDuoshanDiscoveryService LIZ;

    @Override // com.ss.android.ugc.aweme.discovery.service.IDuoshanDiscoveryService
    public final boolean LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.discovery.service.IDuoshanDiscoveryService
    public final Class<?> LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.discovery.service.IDuoshanDiscoveryService
    public final boolean LIZJ(Aweme aweme, String str) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return this.LIZ.LIZJ(aweme, str);
    }

    public C20209513ve() {
        IDuoshanDiscoveryService iDuoshanDiscoveryServiceLIZLLL;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDuoshanDiscoveryService.class, false);
        if (serviceFromMap != null) {
            iDuoshanDiscoveryServiceLIZLLL = (IDuoshanDiscoveryService) serviceFromMap;
        } else {
            iDuoshanDiscoveryServiceLIZLLL = DuoshanDiscoveryServiceImpl.LIZLLL();
        }
        this.LIZ = iDuoshanDiscoveryServiceLIZLLL;
    }
}
