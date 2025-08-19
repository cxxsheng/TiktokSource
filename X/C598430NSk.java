package X;

import com.bytedance.android.ec.sdk.helper.ECNetworkService;
import com.bytedance.android.shopping.store.home.api.ECStoreApi;

/* renamed from: X.0NSk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C598430NSk {
    public static final /* synthetic */ C598430NSk LIZ = new C598430NSk();
    public static final ECStoreApi LIZIZ;
    public static final ECStoreApi LIZJ;

    static {
        ECNetworkService eCNetworkService = ECNetworkService.INSTANCE;
        LIZIZ = (ECStoreApi) eCNetworkService.create(C0NTQ.LIZ(), ECStoreApi.class);
        LIZJ = (ECStoreApi) eCNetworkService.create(C0NTQ.LIZIZ(), ECStoreApi.class);
    }
}
