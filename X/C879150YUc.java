package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commercialize.depend.CommercializeAdServiceImpl;
import com.ss.android.ugc.aweme.commercialize_ad_api.service.ICommercializeAdService;

/* renamed from: X.0YUc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C879150YUc {
    public static final InterfaceC879130YUa LIZ;

    static {
        ICommercializeAdService iCommercializeAdServiceLIZIZ;
        InterfaceC879140YUb interfaceC879140YUbLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICommercializeAdService.class, false);
        if (serviceFromMap != null) {
            iCommercializeAdServiceLIZIZ = (ICommercializeAdService) serviceFromMap;
        } else {
            iCommercializeAdServiceLIZIZ = CommercializeAdServiceImpl.LIZIZ();
        }
        if (iCommercializeAdServiceLIZIZ != null) {
            interfaceC879140YUbLIZ = iCommercializeAdServiceLIZIZ.LIZ(13);
        } else {
            interfaceC879140YUbLIZ = null;
        }
        LIZ = (InterfaceC879130YUa) interfaceC879140YUbLIZ;
    }
}
