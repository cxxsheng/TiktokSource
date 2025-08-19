package X;

import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;

/* renamed from: X.1Fjn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public class C2319361Fjn implements InterfaceC433220Gs1 {
    public final void LIZ(String str, String str2) {
        IMiniAppService service = MiniAppServiceProxy.inst().getService();
        if (service.isMiniGameSchema(str2)) {
            service.tryMoveMiniGameActivityToFront(str);
        } else {
            service.tryMoveMiniAppActivityToFront(str);
        }
    }
}
