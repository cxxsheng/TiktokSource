package X;

import com.bytedance.android.livesdk.livecommerce.largemode.model.ComponentLargeModeConfig;
import com.bytedance.android.livesdk.livecommerce.largemode.model.LayoutLargeModeConfig;
import com.bytedance.android.livesdk.livecommerce.largemode.model.LayoutSizeLargeModeConfig;
import com.bytedance.android.livesdk.livecommerce.network.response.ECPromotionHeaderLayoutControl;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OTi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C624150OTi {
    public ECPromotionHeaderLayoutControl LIZ;
    public final Map<String, Integer> LIZIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("entry", Integer.valueOf(R.id.oya)), TuplesKt.to("shop_info", Integer.valueOf(R.id.a3y)), TuplesKt.to("search_bar", Integer.valueOf(R.id.sv9)), TuplesKt.to("parent", 0));

    public final C624170OTk LIZIZ() {
        return LIZ("entry");
    }

    public final C624170OTk LIZLLL() {
        return LIZ("shop_info");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x012e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C624170OTk LIZ(java.lang.String r29) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C624150OTi.LIZ(java.lang.String):X.0OTk");
    }

    public final C624170OTk LIZJ(InterfaceC624230OTq interfaceC624230OTq) {
        ComponentLargeModeConfig componentLargeModeConfigLIZIZ;
        Integer numValueOf;
        Integer numValueOf2;
        Integer topMargin;
        Integer bottomMargin;
        Integer leftMargin;
        Integer rightMargin;
        Integer topPadding;
        Integer bottomPadding;
        Integer leftPadding;
        Integer rightPadding;
        LayoutSizeLargeModeConfig heightConfig;
        LayoutSizeLargeModeConfig widthConfig;
        C624170OTk c624170OTkLIZ = LIZ("search_bar");
        if (interfaceC624230OTq != null && (componentLargeModeConfigLIZIZ = interfaceC624230OTq.LIZIZ("List", "List.Header.SearchBar")) != null) {
            if (c624170OTkLIZ == null) {
                return null;
            }
            LayoutLargeModeConfig layoutConfig = componentLargeModeConfigLIZIZ.getLayoutConfig();
            if (layoutConfig != null && (widthConfig = layoutConfig.getWidthConfig()) != null && Intrinsics.areEqual(widthConfig.getType(), "offset")) {
                numValueOf = Integer.valueOf((int) widthConfig.getValue());
            } else {
                numValueOf = c624170OTkLIZ.LIZ;
            }
            LayoutLargeModeConfig layoutConfig2 = componentLargeModeConfigLIZIZ.getLayoutConfig();
            if (layoutConfig2 != null && (heightConfig = layoutConfig2.getHeightConfig()) != null && Intrinsics.areEqual(heightConfig.getType(), "offset")) {
                numValueOf2 = Integer.valueOf((int) heightConfig.getValue());
            } else {
                numValueOf2 = c624170OTkLIZ.LIZIZ;
            }
            LayoutLargeModeConfig layoutConfig3 = componentLargeModeConfigLIZIZ.getLayoutConfig();
            if (layoutConfig3 == null || (topMargin = layoutConfig3.getTopMargin()) == null) {
                topMargin = c624170OTkLIZ.LJI;
            }
            LayoutLargeModeConfig layoutConfig4 = componentLargeModeConfigLIZIZ.getLayoutConfig();
            if (layoutConfig4 == null || (bottomMargin = layoutConfig4.getBottomMargin()) == null) {
                bottomMargin = c624170OTkLIZ.LJIIJ;
            }
            LayoutLargeModeConfig layoutConfig5 = componentLargeModeConfigLIZIZ.getLayoutConfig();
            if (layoutConfig5 == null || (leftMargin = layoutConfig5.getLeftMargin()) == null) {
                leftMargin = c624170OTkLIZ.LJIILJJIL;
            }
            LayoutLargeModeConfig layoutConfig6 = componentLargeModeConfigLIZIZ.getLayoutConfig();
            if (layoutConfig6 == null || (rightMargin = layoutConfig6.getRightMargin()) == null) {
                rightMargin = c624170OTkLIZ.LJIJ;
            }
            LayoutLargeModeConfig layoutConfig7 = componentLargeModeConfigLIZIZ.getLayoutConfig();
            if (layoutConfig7 == null || (topPadding = layoutConfig7.getTopPadding()) == null) {
                topPadding = c624170OTkLIZ.LJII;
            }
            LayoutLargeModeConfig layoutConfig8 = componentLargeModeConfigLIZIZ.getLayoutConfig();
            if (layoutConfig8 == null || (bottomPadding = layoutConfig8.getBottomPadding()) == null) {
                bottomPadding = c624170OTkLIZ.LJIIJJI;
            }
            LayoutLargeModeConfig layoutConfig9 = componentLargeModeConfigLIZIZ.getLayoutConfig();
            if (layoutConfig9 == null || (leftPadding = layoutConfig9.getLeftPadding()) == null) {
                leftPadding = c624170OTkLIZ.LJIILL;
            }
            LayoutLargeModeConfig layoutConfig10 = componentLargeModeConfigLIZIZ.getLayoutConfig();
            if (layoutConfig10 == null || (rightPadding = layoutConfig10.getRightPadding()) == null) {
                rightPadding = c624170OTkLIZ.LJIJI;
            }
            return new C624170OTk(numValueOf, numValueOf2, c624170OTkLIZ.LIZJ, c624170OTkLIZ.LIZLLL, c624170OTkLIZ.LJ, c624170OTkLIZ.LJFF, topMargin, topPadding, c624170OTkLIZ.LJIIIIZZ, c624170OTkLIZ.LJIIIZ, bottomMargin, bottomPadding, c624170OTkLIZ.LJIIL, c624170OTkLIZ.LJIILIIL, leftMargin, leftPadding, c624170OTkLIZ.LJIILLIIL, c624170OTkLIZ.LJIIZILJ, rightMargin, rightPadding);
        }
        return c624170OTkLIZ;
    }
}
