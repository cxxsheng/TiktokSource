package X;

import com.bytedance.android.ec.core.buynow.BuyNowPerformanceOpt;
import com.bytedance.android.ec.sdk.helper.ECNetworkService;
import com.bytedance.android.shopping.buynow.data.remote.BuyNowApi;

/* renamed from: X.0DiE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C350710DiE {
    public static final /* synthetic */ C350710DiE LIZ = new C350710DiE();
    public static final String LIZIZ;
    public static final BuyNowApi LIZJ;

    static {
        String str;
        if (BuyNowPerformanceOpt.LJI()) {
            str = "https://ec5-core.ecombdapi.com/";
        } else {
            str = "https://ec.ecombdapi.com/";
        }
        LIZIZ = str;
        LIZJ = (BuyNowApi) ECNetworkService.INSTANCE.create(str, BuyNowApi.class);
    }
}
