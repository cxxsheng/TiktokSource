package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0b9U, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C966610b9U {
    public static final C966760b9j LIZ;
    public static final C966740b9h LIZIZ;
    public static final C966670b9a LIZJ;

    static {
        boolean z;
        boolean z2;
        boolean z3;
        String[] strArrLIZIZ;
        String[] strArrLIZ;
        Integer numLIZLLL;
        Integer numLIZLLL2;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        List listEmptyList;
        List list;
        List<String> listEmptyList2;
        List<String> listLIZJ;
        List listFilterNotNull;
        C966640b9X c966640b9XLIZLLL;
        C966640b9X c966640b9XLIZLLL2;
        boolean z8 = true;
        if ((ABManager.getInstance().getIntValue(true, "trip_goods_detail_preload_ab", 31744, 0) & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        if ((ABManager.getInstance().getIntValue(true, "trip_goods_detail_preload_ab", 31744, 0) & 2) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((ABManager.getInstance().getIntValue(true, "trip_goods_detail_preload_ab", 31744, 0) & 4) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        List<String> list2 = C966520b9L.LIZ;
        C966600b9T c966600b9T = (C966600b9T) SettingsManager.getInstance().getValueSafely("poi_trip_trade_settings", C966600b9T.class, null);
        if (c966600b9T != null && (c966640b9XLIZLLL2 = c966600b9T.LIZLLL()) != null) {
            strArrLIZIZ = c966640b9XLIZLLL2.LIZIZ();
        } else {
            strArrLIZIZ = null;
        }
        C966600b9T c966600b9T2 = (C966600b9T) SettingsManager.getInstance().getValueSafely("poi_trip_trade_settings", C966600b9T.class, null);
        if (c966600b9T2 != null && (c966640b9XLIZLLL = c966600b9T2.LIZLLL()) != null) {
            strArrLIZ = c966640b9XLIZLLL.LIZ();
        } else {
            strArrLIZ = null;
        }
        LIZ = new C966760b9j(z, z2, z3, strArrLIZIZ, strArrLIZ);
        C966630b9W c966630b9W = C966510b9K.LIZIZ;
        Integer numLIZLLL3 = c966630b9W.LIZLLL();
        if ((numLIZLLL3 != null && (numLIZLLL3.intValue() & 2) != 0) || (((numLIZLLL = c966630b9W.LIZLLL()) != null && (numLIZLLL.intValue() & 1) != 0) || ((numLIZLLL2 = c966630b9W.LIZLLL()) != null && (numLIZLLL2.intValue() & 4) != 0))) {
            z4 = true;
        } else {
            z4 = false;
        }
        Integer numLIZLLL4 = c966630b9W.LIZLLL();
        if (numLIZLLL4 != null && (numLIZLLL4.intValue() & 1) != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        Integer numLIZLLL5 = c966630b9W.LIZLLL();
        if (numLIZLLL5 != null && (numLIZLLL5.intValue() & 2) != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        Integer numLIZLLL6 = c966630b9W.LIZLLL();
        if (numLIZLLL6 != null && (numLIZLLL6.intValue() & 4) != 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        List<String> listLIZ = c966630b9W.LIZ();
        if (listLIZ == null || (listEmptyList = CollectionsKt___CollectionsKt.filterNotNull(listLIZ)) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        Integer numLJ = c966630b9W.LJ();
        List<String> listLIZJ2 = c966630b9W.LIZJ();
        if (listLIZJ2 != null && (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(listLIZJ2)) != null) {
            if (listFilterNotNull.isEmpty()) {
                listFilterNotNull = null;
            }
            list = listFilterNotNull;
        } else {
            list = null;
        }
        LIZIZ = new C966740b9h(z4, z5, z6, z7, listEmptyList, numLJ, list, c966630b9W.LIZIZ());
        if (ABManager.getInstance().getIntValue(true, "goods_detail_opt_block", 31744, 0) != 1) {
            z8 = false;
        }
        C966600b9T c966600b9T3 = (C966600b9T) SettingsManager.getInstance().getValueSafely("poi_trip_trade_settings", C966600b9T.class, null);
        if (c966600b9T3 == null || (listEmptyList2 = c966600b9T3.LIZIZ()) == null) {
            listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
        }
        List listFilterNotNull2 = CollectionsKt___CollectionsKt.filterNotNull(listEmptyList2);
        C966600b9T c966600b9T4 = (C966600b9T) SettingsManager.getInstance().getValueSafely("poi_trip_trade_settings", C966600b9T.class, null);
        if (c966600b9T4 == null || (listLIZJ = c966600b9T4.LIZJ()) == null) {
            listLIZJ = C966520b9L.LIZ;
        }
        LIZJ = new C966670b9a(z8, listFilterNotNull2, CollectionsKt___CollectionsKt.filterNotNull(listLIZJ));
    }
}
