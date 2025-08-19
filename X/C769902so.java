package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.projectscreen_api.awemepaas_adapt.douyin.ProjectScreenFlavorServiceDefaultImpl;
import com.ss.android.ugc.aweme.projectscreen_api.awemepaas_adapt.service.IProjectScreenFlavorService;

/* renamed from: X.02so, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C769902so implements IProjectScreenFlavorService {
    public static final C769902so LIZIZ = new C769902so();
    public final /* synthetic */ IProjectScreenFlavorService LIZ;

    @Override // com.ss.android.ugc.aweme.projectscreen_api.awemepaas_adapt.service.IProjectScreenFlavorService
    public final boolean canShowCastEntry() {
        return this.LIZ.canShowCastEntry();
    }

    @Override // com.ss.android.ugc.aweme.projectscreen_api.awemepaas_adapt.service.IProjectScreenFlavorService
    public final boolean canShowMultiDeviceCastEntry() {
        return this.LIZ.canShowMultiDeviceCastEntry();
    }

    public C769902so() {
        IProjectScreenFlavorService iProjectScreenFlavorServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IProjectScreenFlavorService.class, false);
        if (serviceFromMap != null) {
            iProjectScreenFlavorServiceLIZ = (IProjectScreenFlavorService) serviceFromMap;
        } else {
            iProjectScreenFlavorServiceLIZ = ProjectScreenFlavorServiceDefaultImpl.LIZ();
        }
        this.LIZ = iProjectScreenFlavorServiceLIZ;
    }
}
