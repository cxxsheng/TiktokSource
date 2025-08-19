package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gSY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1170630gSY {
    public static InterfaceC1164140gI5 LIZ;

    public static C1170640gSZ LIZIZ() {
        C1170640gSZ c1170640gSZ = new C1170640gSZ();
        c1170640gSZ.LJFF();
        C1170660gSb c1170660gSb = new C1170660gSb();
        C1170650gSa c1170650gSa = new C1170650gSa();
        String stringValue = SettingsManager.getInstance().getStringValue("ecom_search_new_design_middle_bg_url", "https://p3-ecom-search.byteimg.com/tos-cn-i-nwfy1fis1k/18b983f341384195a6ac63522aa8bb3d~tplv-nwfy1fis1k-png.png");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        c1170650gSa.LIZIZ(stringValue);
        c1170660gSb.LIZJ(c1170650gSa);
        c1170640gSZ.LJI(c1170660gSb);
        c1170640gSZ.LIZLLL = true;
        return c1170640gSZ;
    }

    public static InterfaceC1164140gI5 LIZ(String channel, String enterFrom, String enterFromSecond, boolean z) {
        C1170610gSW c1170610gSWLJII;
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterFromSecond, "enterFromSecond");
        EcommerceService.LIZ.getClass();
        EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
        if (ecommerceServiceLIZIZ != null) {
            c1170610gSWLJII = ecommerceServiceLIZIZ.LJII(channel, enterFrom, enterFromSecond, z);
        } else {
            c1170610gSWLJII = null;
        }
        LIZ = c1170610gSWLJII;
        return c1170610gSWLJII;
    }
}
