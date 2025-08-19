package X;

import com.bytedance.android.ec.sdk.helper.ECNetworkService;
import com.bytedance.android.window.shop.repository.api.ECWindowApi;

/* renamed from: X.0Nkr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C607140Nkr {
    public static final /* synthetic */ C607140Nkr LIZ = new C607140Nkr();
    public static final ECWindowApi LIZIZ;
    public static final ECWindowApi LIZJ;

    static {
        ECNetworkService eCNetworkService = ECNetworkService.INSTANCE;
        LIZIZ = (ECWindowApi) eCNetworkService.create(C0NTR.LIZ(), ECWindowApi.class);
        LIZJ = (ECWindowApi) eCNetworkService.create(C0NTR.LIZIZ(), ECWindowApi.class);
    }
}
