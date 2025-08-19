package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.promotion.api.monitor.IInteractPromotionMonitorService;
import com.ss.android.ugc.aweme.promotion.monitor.InteractPromotionMonitorServiceImpl;

/* renamed from: X.0kYU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1328070kYU implements IInteractPromotionMonitorService {
    public static final C1328070kYU LIZIZ = new C1328070kYU();
    public final /* synthetic */ IInteractPromotionMonitorService LIZ;

    @Override // com.ss.android.ugc.aweme.promotion.api.monitor.IInteractPromotionMonitorService
    public final InterfaceC1328090kYW getMonitor() {
        return this.LIZ.getMonitor();
    }

    public C1328070kYU() {
        IInteractPromotionMonitorService iInteractPromotionMonitorServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IInteractPromotionMonitorService.class, false);
        if (serviceFromMap != null) {
            iInteractPromotionMonitorServiceLIZ = (IInteractPromotionMonitorService) serviceFromMap;
        } else {
            iInteractPromotionMonitorServiceLIZ = InteractPromotionMonitorServiceImpl.LIZ();
        }
        this.LIZ = iInteractPromotionMonitorServiceLIZ;
    }
}
