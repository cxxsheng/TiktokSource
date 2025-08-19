package X;

import com.bytedance.android.ec.sdk.helper.ECNetworkService;
import com.bytedance.android.ec.store.api.StoreV2Api;

/* renamed from: X.0NSj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C598420NSj {
    public static final /* synthetic */ C598420NSj LIZ = new C598420NSj();
    public static final StoreV2Api LIZIZ;
    public static final StoreV2Api LIZJ;

    static {
        ECNetworkService eCNetworkService = ECNetworkService.INSTANCE;
        LIZIZ = (StoreV2Api) eCNetworkService.create(C0NTQ.LIZ(), StoreV2Api.class);
        LIZJ = (StoreV2Api) eCNetworkService.create(C0NTQ.LIZIZ(), StoreV2Api.class);
    }
}
