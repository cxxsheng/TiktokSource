package X;

import com.bytedance.android.ec.core.buynow.BuyNowPerformanceOpt;
import com.bytedance.android.ec.sdk.helper.ECNetworkService;
import com.bytedance.android.shopping.buynow.data.remote.ContinuePayApi;

/* renamed from: X.0DiD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C350700DiD {
    public static final /* synthetic */ C350700DiD LIZ = new C350700DiD();
    public static final ContinuePayApi LIZIZ;

    static {
        String str;
        if (BuyNowPerformanceOpt.LJI()) {
            str = "https://ec5-core.ecombdapi.com/";
        } else {
            str = "https://ec.ecombdapi.com/";
        }
        LIZIZ = (ContinuePayApi) ECNetworkService.INSTANCE.create(str, ContinuePayApi.class);
    }
}
