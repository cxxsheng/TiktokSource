package X;

import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16PK, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16PK {
    public static final C16PI LIZ = (C16PI) HostServiceUtilsKt.LJJJJLI().LIZ(C16PI.class, null, "poi_trade_setting");
    public static final List<String> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"order_id", "detail_page_scene", "sku_id", "specify_poi_id", "enter_from", "detail_enter_page", "item_id"});
    public static final List<String> LIZJ = CollectionsKt__CollectionsJVMKt.listOf("activity_id");
    public static final List<String> LIZLLL = CollectionsKt__CollectionsJVMKt.listOf("mainInfoGroup");
    public static final String LJ = "aweme://lynxview?channel=groupon_lynx_detail_components_secondary&bundle=error_view%2Ftemplate.js&dynamic=1&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fies%2Fdouyin%2Faweme_trade_lynx%2Fgroupon_lynx_detail_components_secondary%2Ferror_view%2Ftemplate.js";
    public static final String LJFF = "aweme://lynxview_popup/?channel=groupon_lynx_detail_components_secondary&bundle=agreement%2Ftemplate.js&dynamic=1&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F1325%2Fgecko%2Fresource%2Fgroupon_lynx_detail_components_secondary%2Fagreement%2Ftemplate.js&height=272&width=280&mask_color=00000057&use_bdx=1&block_back_press=1";
    public static final List<String> LJI = CollectionsKt__CollectionsJVMKt.listOf("falcon/poi_mwa/trade_detail?");
    public static final List<String> LJII = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"recommendation", "d_delivery_empty_place_holder"});

    public static boolean LIZ() {
        C16PI c16pi = LIZ;
        if (c16pi == null || (c16pi.LJJJIL() & 2) == 0) {
            return false;
        }
        return true;
    }

    public static boolean LIZIZ() {
        C16PI c16pi = LIZ;
        if (c16pi != null) {
            return Intrinsics.areEqual(c16pi.LJI(), Boolean.TRUE);
        }
        return false;
    }

    public static boolean LIZJ() {
        C16PI c16pi = LIZ;
        if (c16pi != null) {
            return Intrinsics.areEqual(c16pi.LJII(), Boolean.TRUE);
        }
        return false;
    }

    public static boolean LIZLLL() {
        C16PI c16pi = LIZ;
        if (c16pi != null) {
            return Intrinsics.areEqual(c16pi.LJJ(), Boolean.TRUE);
        }
        return false;
    }

    public static boolean LJFF() {
        Integer numLJJL;
        C16PI c16pi = LIZ;
        if (c16pi == null || (numLJJL = c16pi.LJJL()) == null || numLJJL.intValue() != 1) {
            return false;
        }
        return true;
    }

    public static int LJ() {
        int iIntValue;
        Integer numLJJJI;
        C16PI c16pi = LIZ;
        if (c16pi != null && (numLJJJI = c16pi.LJJJI()) != null) {
            return numLJJJI.intValue();
        }
        Integer num = (Integer) HostServiceUtilsKt.LJIJJ().LIZJ("number_of_priority_loads", Integer.TYPE, null);
        if (num != null && (iIntValue = num.intValue()) > 0) {
            return iIntValue;
        }
        return 4;
    }
}
