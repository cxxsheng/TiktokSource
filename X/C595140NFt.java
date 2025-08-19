package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commerce.sdk.mall.trafficsupport.backview.service.MallBackViewService;
import com.ss.android.ugc.aweme.commerce.service.IMallBackViewService;

/* renamed from: X.0NFt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C595140NFt implements IMallBackViewService {
    public static final C595140NFt LIZIZ = new C595140NFt();
    public final /* synthetic */ IMallBackViewService LIZ;

    @Override // com.ss.android.ugc.aweme.commerce.service.IMallBackViewService
    public final boolean LIZ(String str) {
        return this.LIZ.LIZ(str);
    }

    public C595140NFt() {
        IMallBackViewService iMallBackViewServiceLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMallBackViewService.class, false);
        if (serviceFromMap != null) {
            iMallBackViewServiceLIZIZ = (IMallBackViewService) serviceFromMap;
        } else {
            iMallBackViewServiceLIZIZ = MallBackViewService.LIZIZ();
        }
        this.LIZ = iMallBackViewServiceLIZIZ;
    }
}
