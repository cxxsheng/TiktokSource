package X;

import com.ss.android.ugc.aweme.landpage.IAdLandPageService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qPC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1552950qPC extends AbstractC1569050qpA {
    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "openLightLandingPage";
    }

    @Override // X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        IAdLandPageService.Companion.getClass();
        C1550160qKh.LIZ().adLightPageHandleJs(new C1552100qNp("openLightLandingPage", params, null, null, iReturn));
    }
}
