package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.homepage.api.CombineRequestScene;
import com.ss.android.ugc.aweme.homepage.api.IHomepageCombineDataService;
import com.ss.android.ugc.aweme.homepage.net.service.HomepageCombineDataServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XRm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C852990XRm implements IHomepageCombineDataService {
    public static final C852990XRm LIZIZ = new C852990XRm();
    public final /* synthetic */ IHomepageCombineDataService LIZ;

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomepageCombineDataService
    public final void LIZ(C0XPR requestBody, CombineRequestScene scene) {
        Intrinsics.checkNotNullParameter(requestBody, "requestBody");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ.LIZ(requestBody, scene);
    }

    public C852990XRm() {
        IHomepageCombineDataService iHomepageCombineDataServiceLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHomepageCombineDataService.class, false);
        if (serviceFromMap != null) {
            iHomepageCombineDataServiceLIZIZ = (IHomepageCombineDataService) serviceFromMap;
        } else {
            iHomepageCombineDataServiceLIZIZ = HomepageCombineDataServiceImpl.LIZIZ();
        }
        this.LIZ = iHomepageCombineDataServiceLIZIZ;
    }
}
