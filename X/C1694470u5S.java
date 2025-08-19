package X;

import android.content.Context;
import com.bytedance.router.AbsOpenResultCallback;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.api.IPaymentRouterService;
import com.ss.android.ugc.aweme.payment.service.PaymentRouterService;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u5S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1694470u5S implements IPaymentRouterService {
    public static final C1694470u5S LIZIZ = new C1694470u5S();
    public final /* synthetic */ IPaymentRouterService LIZ;

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentRouterService
    public final void LIZ(Context context, String str, HashMap<String, String> map, HashMap<String, String> monitorExtra, Aweme aweme, AbsOpenResultCallback absOpenResultCallback, String str2) {
        Intrinsics.checkNotNullParameter(monitorExtra, "monitorExtra");
        this.LIZ.LIZ(context, str, map, monitorExtra, aweme, absOpenResultCallback, str2);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentRouterService
    public final String LIZIZ(Context context, AbsOpenResultCallback absOpenResultCallback, Aweme aweme, String str, String str2, HashMap map, HashMap monitorExtra, Map map2) {
        Intrinsics.checkNotNullParameter(monitorExtra, "monitorExtra");
        return this.LIZ.LIZIZ(context, absOpenResultCallback, aweme, str, str2, map, monitorExtra, map2);
    }

    public C1694470u5S() {
        IPaymentRouterService iPaymentRouterServiceLIZJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPaymentRouterService.class, false);
        if (serviceFromMap != null) {
            iPaymentRouterServiceLIZJ = (IPaymentRouterService) serviceFromMap;
        } else {
            iPaymentRouterServiceLIZJ = PaymentRouterService.LIZJ();
        }
        this.LIZ = iPaymentRouterServiceLIZJ == null ? new IPaymentRouterService() { // from class: X.0u5T
            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentRouterService
            public final void LIZ(Context context, String str, HashMap<String, String> map, HashMap<String, String> monitorExtra, Aweme aweme, AbsOpenResultCallback absOpenResultCallback, String str2) {
                Intrinsics.checkNotNullParameter(monitorExtra, "monitorExtra");
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentRouterService
            public final String LIZIZ(Context context, AbsOpenResultCallback absOpenResultCallback, Aweme aweme, String str, String str2, HashMap map, HashMap monitorExtra, Map map2) {
                Intrinsics.checkNotNullParameter(monitorExtra, "monitorExtra");
                return "";
            }
        } : iPaymentRouterServiceLIZJ;
    }
}
