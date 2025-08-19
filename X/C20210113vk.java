package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.homepage.api.ITabLandBackService;
import com.ss.android.ugc.aweme.homepage.tab.land.back.TabLandBackService;

/* renamed from: X.13vk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20210113vk implements ITabLandBackService {
    public static final C20210113vk LIZIZ = new C20210113vk();
    public final /* synthetic */ ITabLandBackService LIZ;

    @Override // com.ss.android.ugc.aweme.homepage.api.ITabLandBackService
    public final boolean LIZ() {
        return this.LIZ.LIZ();
    }

    public C20210113vk() {
        ITabLandBackService iTabLandBackServiceLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ITabLandBackService.class, false);
        if (serviceFromMap != null) {
            iTabLandBackServiceLIZIZ = (ITabLandBackService) serviceFromMap;
        } else {
            iTabLandBackServiceLIZIZ = TabLandBackService.LIZIZ();
        }
        this.LIZ = iTabLandBackServiceLIZIZ;
    }
}
