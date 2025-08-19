package X;

import com.bytedance.android.ec.core.buynow.BuyNowPerformanceOpt;
import com.bytedance.android.ec.sdk.helper.ECNetworkService;
import com.bytedance.android.shopping.buynow.ultimate.data.remote.UltimateBuyNowApi;

/* renamed from: X.0DiF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C350720DiF {
    public static final /* synthetic */ C350720DiF LIZ = new C350720DiF();
    public static final String LIZIZ;
    public static final UltimateBuyNowApi LIZJ;

    static {
        String str;
        if (BuyNowPerformanceOpt.LJI()) {
            str = "https://ec5-core.ecombdapi.com/";
        } else {
            str = "https://ec.ecombdapi.com/";
        }
        LIZIZ = str;
        LIZJ = (UltimateBuyNowApi) ECNetworkService.INSTANCE.create(str, UltimateBuyNowApi.class);
    }
}
