package X;

import com.bytedance.android.ec.sdk.helper.ECNetworkService;
import com.bytedance.android.shopping.store.repository.api.StoreSearchV3Api;

/* renamed from: X.0E4U, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0E4U {
    public static final /* synthetic */ C0E4U LIZ = new C0E4U();
    public static final StoreSearchV3Api LIZIZ;
    public static final StoreSearchV3Api LIZJ;

    static {
        ECNetworkService eCNetworkService = ECNetworkService.INSTANCE;
        LIZIZ = (StoreSearchV3Api) eCNetworkService.create(C0NTQ.LIZ(), StoreSearchV3Api.class);
        LIZJ = (StoreSearchV3Api) eCNetworkService.create("https://tsearch.snssdk.com", StoreSearchV3Api.class);
    }
}
