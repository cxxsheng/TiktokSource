package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.ShowTeenDialogFrom;
import com.ss.android.ugc.aweme.compliance.protection.awemepaas_adapt.douyin.TeenModeFlavorServiceDefaultImpl;
import com.ss.android.ugc.aweme.compliance.protection.awemepaas_adapt.service.ITeenModeFlavorService;

/* renamed from: X.0kEj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1315820kEj implements ITeenModeFlavorService {
    public static final C1315820kEj LIZIZ = new C1315820kEj();
    public final /* synthetic */ ITeenModeFlavorService LIZ;

    @Override // com.ss.android.ugc.aweme.compliance.protection.awemepaas_adapt.service.ITeenModeFlavorService
    public final boolean shouldShowTeenModeGuideDialog(ShowTeenDialogFrom showTeenDialogFrom) {
        return this.LIZ.shouldShowTeenModeGuideDialog(showTeenDialogFrom);
    }

    public C1315820kEj() {
        ITeenModeFlavorService iTeenModeFlavorServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ITeenModeFlavorService.class, false);
        if (serviceFromMap != null) {
            iTeenModeFlavorServiceLIZ = (ITeenModeFlavorService) serviceFromMap;
        } else {
            iTeenModeFlavorServiceLIZ = TeenModeFlavorServiceDefaultImpl.LIZ();
        }
        this.LIZ = iTeenModeFlavorServiceLIZ;
    }
}
