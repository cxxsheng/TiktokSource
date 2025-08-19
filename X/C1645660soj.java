package X;

import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* renamed from: X.0soj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1645660soj {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, IntRange rowLocation, int i2, long j) {
        int iIntValue;
        int i3;
        String strValueOf;
        Long lValueOf;
        InterfaceC1640640sgd interfaceC1640640sgd;
        InterfaceC1162704Zy<Integer> interfaceC1162704ZyDl1;
        Integer value;
        Intrinsics.checkNotNullParameter(rowLocation, "rowLocation");
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ != null && (interfaceC1162704ZyDl1 = giftContextLIZIZ.dl1()) != null && (value = interfaceC1162704ZyDl1.getValue()) != null) {
            iIntValue = value.intValue();
        } else {
            iIntValue = 0;
        }
        int i4 = iIntValue + 1;
        int i5 = i4 % 8;
        if (i5 == 0) {
            i3 = 0;
        } else {
            i3 = 1;
        }
        Pair[] pairArr = new Pair[9];
        pairArr[0] = TuplesKt.to("tab_name", ((C1643770slg) C1486800ogV.LIZ(C1643770slg.class)).A1(i));
        pairArr[1] = TuplesKt.to("page_location", String.valueOf((i4 / 8) + i3));
        int[] iArr = C1645650soi.LIZIZ;
        if (i3 == 0) {
            i5 = 8;
        }
        pairArr[2] = TuplesKt.to("gift_location", String.valueOf(iArr[i5]));
        pairArr[3] = TuplesKt.to("start_row_location", String.valueOf(rowLocation.getFirst()));
        pairArr[4] = TuplesKt.to("end_row_location", String.valueOf(rowLocation.getLast()));
        pairArr[5] = TuplesKt.to("scroll_rows", String.valueOf((rowLocation.getLast() - rowLocation.getFirst()) + 1));
        pairArr[6] = TuplesKt.to("scroll_gift_num", String.valueOf(i2));
        if (0 <= j && j < 10001) {
            strValueOf = String.valueOf(j);
        } else {
            strValueOf = "0";
        }
        pairArr[7] = TuplesKt.to("scroll_duration", strValueOf);
        AbsPanel<?> absPanelLIZLLL = C1648290ssy.LIZLLL();
        if (absPanelLIZLLL != null) {
            lValueOf = Long.valueOf(absPanelLIZLLL.LIZJ());
        } else {
            lValueOf = null;
        }
        pairArr[8] = TuplesKt.to("gift_id", String.valueOf(lValueOf));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        MapsKt__MapsKt.putAll(linkedHashMap, pairArr);
        InterfaceC1605870rmY interfaceC1605870rmYLIZ = C1640490sgO.LIZ();
        if (interfaceC1605870rmYLIZ != null && (interfaceC1640640sgd = (InterfaceC1640640sgd) C1486800ogV.LIZLLL(interfaceC1605870rmYLIZ, InterfaceC1640640sgd.class)) != null) {
            interfaceC1640640sgd.z7().sendLog("gift_panel_scroll", linkedHashMap);
        }
    }
}
