package X;

import com.bytedance.android.ec.sdk.helper.ECNetworkService;
import com.bytedance.android.livesdk.livecommerce.room.host.network.LiveCommerceApi;

/* renamed from: X.12kG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19884112kG {
    public static final /* synthetic */ C19884112kG LIZ = new C19884112kG();
    public static LiveCommerceApi LIZIZ = (LiveCommerceApi) ECNetworkService.INSTANCE.create(C0OYD.LIZ, LiveCommerceApi.class);

    public static LiveCommerceApi LIZ() {
        if (LIZIZ == null) {
            LIZIZ = (LiveCommerceApi) ECNetworkService.INSTANCE.create(C0OYD.LIZ, LiveCommerceApi.class);
        }
        return LIZIZ;
    }
}
