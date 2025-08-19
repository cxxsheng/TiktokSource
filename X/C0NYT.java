package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.store.home.frame.container.ShopContainerType;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NYT, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NYT {
    public final View LIZ;
    public final HashMap<ShopContainerType, C0NXF<? extends View>> LIZIZ;

    public C0NYT(View root) {
        C0NXF<? extends View> c0nxf;
        Intrinsics.checkNotNullParameter(root, "root");
        this.LIZ = root;
        this.LIZIZ = new HashMap<>();
        for (ShopContainerType shopContainerType : ShopContainerType.values()) {
            switch (C0NYU.LIZ[shopContainerType.ordinal()]) {
                case 1:
                    ShopContainerType shopContainerType2 = ShopContainerType.SHOP_TOPBAR_CONTAINER;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.g_m);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                    c0nxf = new C0NXF<>(shopContainerType2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                    this.LIZIZ.put(shopContainerType, c0nxf);
                    break;
                case 2:
                    ShopContainerType shopContainerType3 = ShopContainerType.SHOP_INFO_CONTAINER;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.g9y);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                    c0nxf = new C0NXF<>(shopContainerType3, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
                    this.LIZIZ.put(shopContainerType, c0nxf);
                    break;
                case 3:
                    ShopContainerType shopContainerType4 = ShopContainerType.BACKGROUND_CONTAINER;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.g8p);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                    c0nxf = new C0NXF<>(shopContainerType4, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
                    this.LIZIZ.put(shopContainerType, c0nxf);
                    break;
                case 4:
                    ShopContainerType shopContainerType5 = ShopContainerType.LIVE_PREVIEW_CONTAINER;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.g_a_res_0x7f0a32af);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
                    c0nxf = new C0NXF<>(shopContainerType5, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
                    this.LIZIZ.put(shopContainerType, c0nxf);
                    break;
                case 5:
                    ShopContainerType shopContainerType6 = ShopContainerType.SHOP_LYNX;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.g5r);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
                    c0nxf = new C0NXF<>(shopContainerType6, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5);
                    this.LIZIZ.put(shopContainerType, c0nxf);
                    break;
                case 6:
                    ShopContainerType shopContainerType7 = ShopContainerType.TAB_CONTENT_CONTAINER;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.g82);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
                    c0nxf = new C0NXF<>(shopContainerType7, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6);
                    this.LIZIZ.put(shopContainerType, c0nxf);
                    break;
                case 7:
                    ShopContainerType shopContainerType8 = ShopContainerType.LIVE_TAB_CONTAINER;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.x83);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
                    c0nxf = new C0NXF<>(shopContainerType8, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7);
                    this.LIZIZ.put(shopContainerType, c0nxf);
                    break;
                case 8:
                    ShopContainerType shopContainerType9 = ShopContainerType.BOTTOM_BAR_CONTAINER;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.g_x_res_0x7f0a32c6);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
                    c0nxf = new C0NXF<>(shopContainerType9, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8);
                    this.LIZIZ.put(shopContainerType, c0nxf);
                    break;
                case 9:
                    ShopContainerType shopContainerType10 = ShopContainerType.ROOT_CONTAINER;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.g_w_res_0x7f0a32c5);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
                    c0nxf = new C0NXF<>(shopContainerType10, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9);
                    this.LIZIZ.put(shopContainerType, c0nxf);
                    break;
            }
        }
    }
}
