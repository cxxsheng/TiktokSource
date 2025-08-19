package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* renamed from: X.0sox, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1645800sox implements C07VH {
    public final Map<String, String> a = new LinkedHashMap();
    public Map<String, String> b;
    public Map<String, String> c;

    @Override // X.C07VH
    public void onStart() {
        LJFF(new IntRange(0, 7));
    }

    public final void LIZLLL(int i) {
        if (i != -1) {
            this.a.put("diy_card_chosen_type", String.valueOf(i));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Object obj = ((LinkedHashMap) this.a).get("start_row_location");
        String str = "";
        if (obj == null) {
            obj = "";
        }
        map.put("start_row_location", obj);
        Object obj2 = ((LinkedHashMap) this.a).get("end_row_location");
        if (obj2 != 0) {
            str = obj2;
        }
        map.put("end_row_location", str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZJ(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Object obj = ((LinkedHashMap) this.a).get("tab_name");
        String str = "";
        if (obj == null) {
            obj = "";
        }
        map.put("tab_name", obj);
        Object obj2 = ((LinkedHashMap) this.a).get("tab_location");
        if (obj2 != 0) {
            str = obj2;
        }
        map.put("tab_location", str);
    }

    public final void LJFF(IntRange giftRange) {
        Intrinsics.checkNotNullParameter(giftRange, "giftRange");
        this.a.put("start_row_location", String.valueOf((giftRange.getFirst() / 4) + 1));
        this.a.put("end_row_location", String.valueOf((giftRange.getLast() / 4) + 1));
    }

    public final void LJII(int i, int i2) {
        this.a.put("tab_name", ((C1643770slg) C1486800ogV.LIZ(C1643770slg.class)).A1(i2));
        this.a.put("tab_location", String.valueOf(i + 1));
    }

    public final void LIZIZ(int i, int i2, int i3) {
        this.a.put("from_tab_name", ((C1643770slg) C1486800ogV.LIZ(C1643770slg.class)).A1(i));
        this.a.put("from_tab_location", String.valueOf(i2 + 1));
        this.a.put("tab_gift_cnt", String.valueOf(i3));
    }
}
