package X;

import com.bytedance.android.live.ktv.common.model.KtvMode;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pfj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C654920Pfj implements InterfaceC2359281HGx {
    public static final C654920Pfj a = new C654920Pfj();
    public static C653580PdZ b;
    public static String c;
    public static String d;

    @Override // X.InterfaceC2359281HGx
    public final void A1() {
    }

    @Override // X.InterfaceC2359281HGx
    public final void LJJJLIIL() {
    }

    static {
        C653580PdZ.G.getClass();
        b = C652510Pbq.LIZ();
        c = C0C07.LJJIJL.LIZ();
    }

    @Override // X.InterfaceC2359281HGx
    public final void f9(String eventName, Map<String, String> params) {
        String currentUserIdStr;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        if (C269880Ab9.LIZ() == KtvMode.SOLO_KTV) {
            String str = null;
            if (d == null && C653540PdV.LIZ) {
                IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
                if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null) {
                    currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr();
                } else {
                    currentUserIdStr = null;
                }
                d = currentUserIdStr;
            }
            params.put("user_id", String.valueOf(d));
            C653580PdZ c653580PdZ = b;
            if (c653580PdZ != null) {
                str = c653580PdZ.l;
            }
            params.put("enter_from", str);
            params.put("is_first", c);
        }
    }
}
