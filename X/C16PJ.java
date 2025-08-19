package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("poi_trade_setting")
/* renamed from: X.16PJ, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16PJ {
    public static final String[] LIZ = {"aweme://lynxview?channel=goodsdetail_groupon_lynx_components&bundle=main_info_group%2Ftemplate.js&dynamic=1&surl=https%3A%2F%2Flf-dy-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Flifeservice%2Fgoodsdetail%2Fgroupon%2Fgoodsdetail_groupon_lynx_components%2Fmain_info_group%2Ftemplate.js&need_loc_permission_prop=1&enable_screen_config_adapter=1", "aweme://lynxview?channel=goodsdetail_presale_lynx_components&bundle=main_info_group%2Ftemplate.js&dynamic=3&surl=https%3A%2F%2Flf-dy-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Flifeservice%2Fgoodsdetail%2Fpresale%2Fgoodsdetail_presale_lynx_components%2Fmain_info_group%2Ftemplate.js&need_loc_permission_prop=1&enable_screen_config_adapter=1", "aweme://lynxview?channel=groupon_lynx_detail_general_components&bundle=clue_main_info%2Ftemplate.js&dynamic=1&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F1325%2Fgecko%2Fresource%2Fgroupon_lynx_detail_general_components%2Fclue_main_info%2Ftemplate.js&need_loc_permission_prop=1&enable_screen_config_adapter=1", "aweme://lynxview?channel=groupon_lynx_detail_components&bundle=apply_shop%2Ftemplate.js&dynamic=1&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F1325%2Fgecko%2Fresource%2Fgroupon_lynx_detail_components%2Fapply_shop%2Ftemplate.js", "aweme://lynxview?channel=groupon_lynx_detail_components&bundle=booking_information%2Ftemplate.js&dynamic=1&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F1325%2Fgecko%2Fresource%2Fgroupon_lynx_detail_components%2Fbooking_information%2Ftemplate.js", "aweme://lynxview?channel=groupon_lynx_detail_components&bundle=detail_pay_footer%2Ftemplate.js&dynamic=1&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F1325%2Fgecko%2Fresource%2Fgroupon_lynx_detail_components%2Fdetail_pay_footer%2Ftemplate.js", "aweme://lynxview?channel=groupon_lynx_detail_components&bundle=groupon_detail%2Ftemplate.js&dynamic=1&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F1325%2Fgecko%2Fresource%2Fgroupon_lynx_detail_components%2Fgroupon_detail%2Ftemplate.js", "aweme://lynxview?channel=groupon_lynx_detail_components&bundle=main_info_group%2Ftemplate.js&dynamic=1&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F1325%2Fgecko%2Fresource%2Fgroupon_lynx_detail_components%2Fmain_info_group%2Ftemplate.js"};
    public static final List<String> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"order_id", "detail_page_scene", "sku_id", "specify_poi_id", "enter_from", "detail_enter_page", "item_id"});
    public static final List<String> LIZJ = CollectionsKt__CollectionsJVMKt.listOf("activity_id");
    public static final List<String> LIZLLL = CollectionsKt__CollectionsJVMKt.listOf("mainInfoGroup");
    public static final String LJ = "aweme://lynxview?channel=groupon_lynx_detail_components_secondary&bundle=error_view%2Ftemplate.js&dynamic=1&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fies%2Fdouyin%2Faweme_trade_lynx%2Fgroupon_lynx_detail_components_secondary%2Ferror_view%2Ftemplate.js";
    public static final String LJFF = "aweme://lynxview_popup/?channel=groupon_lynx_detail_components_secondary&bundle=agreement%2Ftemplate.js&dynamic=1&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F1325%2Fgecko%2Fresource%2Fgroupon_lynx_detail_components_secondary%2Fagreement%2Ftemplate.js&height=272&width=280&mask_color=00000057&use_bdx=1&block_back_press=1";
    public static final List<String> LJI = CollectionsKt__CollectionsJVMKt.listOf("falcon/poi_mwa/trade_detail?");
    public static final List<String> LJII = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"recommendation", "d_delivery_empty_place_holder"});

    public static boolean LIZ() {
        C16PI c16pi = (C16PI) SettingsManager.getInstance().getValueSafely("poi_trade_setting", C16PI.class, null);
        if (c16pi == null || (c16pi.LJJJIL() & 2) == 0) {
            return false;
        }
        return true;
    }

    public static boolean LIZIZ() {
        C16PI c16pi = (C16PI) SettingsManager.getInstance().getValueSafely("poi_trade_setting", C16PI.class, null);
        if (c16pi != null) {
            return Intrinsics.areEqual(c16pi.LJI(), Boolean.TRUE);
        }
        return false;
    }

    public static boolean LIZJ() {
        C16PI c16pi = (C16PI) SettingsManager.getInstance().getValueSafely("poi_trade_setting", C16PI.class, null);
        if (c16pi != null) {
            return Intrinsics.areEqual(c16pi.LJII(), Boolean.TRUE);
        }
        return false;
    }

    public static boolean LIZLLL() {
        Boolean boolLJIJJ;
        C16PI c16pi = (C16PI) SettingsManager.getInstance().getValueSafely("poi_trade_setting", C16PI.class, null);
        if (c16pi != null && (boolLJIJJ = c16pi.LJIJJ()) != null) {
            return boolLJIJJ.booleanValue();
        }
        return false;
    }

    public static boolean LJ() {
        Boolean boolLJIIL;
        C16PI c16pi = (C16PI) SettingsManager.getInstance().getValueSafely("poi_trade_setting", C16PI.class, null);
        if (c16pi != null && (boolLJIIL = c16pi.LJIIL()) != null) {
            return boolLJIIL.booleanValue();
        }
        return true;
    }

    public static C966890b9w LJFF() {
        C16PI c16pi = (C16PI) SettingsManager.getInstance().getValueSafely("poi_trade_setting", C16PI.class, null);
        if (c16pi == null) {
            return null;
        }
        return c16pi.LJJIJIIJIL();
    }

    public static C16OE[] LJII() {
        C16OE[] c16oeArrLJJIFFI;
        C16PI c16pi = (C16PI) SettingsManager.getInstance().getValueSafely("poi_trade_setting", C16PI.class, null);
        if (c16pi != null && (c16oeArrLJJIFFI = c16pi.LJJIFFI()) != null) {
            return c16oeArrLJJIFFI;
        }
        return new C16OE[0];
    }

    public static List LJIIIIZZ() {
        List<String> listLJJJJLL;
        C16PI c16pi = (C16PI) SettingsManager.getInstance().getValueSafely("poi_trade_setting", C16PI.class, null);
        if (c16pi != null && (listLJJJJLL = c16pi.LJJJJLL()) != null) {
            return listLJJJJLL;
        }
        return LIZIZ;
    }

    public static boolean LJIIJ() {
        Integer numLJJJJZI;
        C16PI c16pi = (C16PI) SettingsManager.getInstance().getValueSafely("poi_trade_setting", C16PI.class, null);
        if (c16pi == null || (numLJJJJZI = c16pi.LJJJJZI()) == null || numLJJJJZI.intValue() == 1) {
            return true;
        }
        return false;
    }

    public static int LJI() {
        Integer numLJJJI;
        C16PI c16pi = (C16PI) SettingsManager.getInstance().getValueSafely("poi_trade_setting", C16PI.class, null);
        if (c16pi != null && (numLJJJI = c16pi.LJJJI()) != null) {
            return numLJJJI.intValue();
        }
        int intValue = ABManager.getInstance().getIntValue(true, "number_of_priority_loads", 31744, 4);
        if (intValue > 0) {
            return intValue;
        }
        return 4;
    }

    public static boolean LJIIJJI() {
        Integer numLJJL;
        C16PI c16pi = (C16PI) SettingsManager.getInstance().getValueSafely("poi_trade_setting", C16PI.class, null);
        if (c16pi == null || (numLJJL = c16pi.LJJL()) == null || numLJJL.intValue() != 1) {
            return false;
        }
        return true;
    }

    public static boolean LJIIIZ(String card) {
        List<String> listLJJIJIL;
        Intrinsics.checkNotNullParameter(card, "card");
        C16PI c16pi = (C16PI) SettingsManager.getInstance().getValueSafely("poi_trade_setting", C16PI.class, null);
        if (c16pi == null || (listLJJIJIL = c16pi.LJJIJIL()) == null) {
            listLJJIJIL = LIZLLL;
        }
        return listLJJIJIL.contains(card);
    }
}
