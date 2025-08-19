package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.listen.awemepass_adapt.douyin.ListenAwemeFlavorServiceDefaultImpl;
import com.ss.android.ugc.aweme.listen.awemepass_adapt.service.IListenAwemeFlavorService;

/* renamed from: X.13tW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20196313tW implements IListenAwemeFlavorService {
    public static final C20196313tW LIZIZ = new C20196313tW();
    public final /* synthetic */ IListenAwemeFlavorService LIZ;

    @Override // com.ss.android.ugc.aweme.listen.awemepass_adapt.service.IListenAwemeFlavorService
    public final String getListenAwemeTitle() {
        return this.LIZ.getListenAwemeTitle();
    }

    @Override // com.ss.android.ugc.aweme.listen.awemepass_adapt.service.IListenAwemeFlavorService
    public final boolean isListenAwemeEnableInDiscovery() {
        return this.LIZ.isListenAwemeEnableInDiscovery();
    }

    public C20196313tW() {
        IListenAwemeFlavorService iListenAwemeFlavorServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IListenAwemeFlavorService.class, false);
        if (serviceFromMap != null) {
            iListenAwemeFlavorServiceLIZ = (IListenAwemeFlavorService) serviceFromMap;
        } else {
            iListenAwemeFlavorServiceLIZ = ListenAwemeFlavorServiceDefaultImpl.LIZ();
        }
        this.LIZ = iListenAwemeFlavorServiceLIZ;
    }
}
