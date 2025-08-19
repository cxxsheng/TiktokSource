package X;

import com.bytedance.android.ec.sdk.helper.ECNetworkService;
import com.bytedance.android.ec.window.base.shop.WindowV2Api;

/* renamed from: X.0NTE, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NTE {
    public static final /* synthetic */ C0NTE LIZ = new C0NTE();
    public static final WindowV2Api LIZIZ;
    public static final WindowV2Api LIZJ;

    static {
        ECNetworkService eCNetworkService = ECNetworkService.INSTANCE;
        LIZIZ = (WindowV2Api) eCNetworkService.create(C0NTR.LIZ(), WindowV2Api.class);
        LIZJ = (WindowV2Api) eCNetworkService.create(C0NTR.LIZIZ(), WindowV2Api.class);
    }
}
