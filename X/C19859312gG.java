package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.pay.PayService;
import com.ss.android.ugc.aweme.pay.service.EmptyPayService;
import com.ss.android.ugc.aweme.pay.service.IPayService;
import kotlin.jvm.JvmStatic;

/* renamed from: X.12gG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19859312gG {
    @JvmStatic
    public static final IPayService LIZ() {
        IPayService iPayServiceLIZJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPayService.class, false);
        if (serviceFromMap != null) {
            iPayServiceLIZJ = (IPayService) serviceFromMap;
        } else {
            iPayServiceLIZJ = PayService.LIZJ();
        }
        if (iPayServiceLIZJ == null) {
            return new EmptyPayService();
        }
        return iPayServiceLIZJ;
    }
}
