package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NAC, reason: invalid class name */
/* loaded from: classes7.dex */
public class C0NAC {

    @SerializedName("preload_page")
    public final List<String> LIZ;

    @SerializedName("preload_timing")
    public final int LIZIZ;

    @SerializedName("preload_black_card")
    public final List<Integer> LIZJ;

    @SerializedName("preload_white_card")
    public final List<Integer> LIZLLL;

    @SerializedName("preload_block_os")
    public final List<String> LJ;

    @SerializedName("force_preload_card")
    public final List<Integer> LJFF;

    @SerializedName("force_preload_card_count_limit")
    public final Map<String, Integer> LJI;

    @SerializedName("max_allow_preload_num")
    public final Integer LJII;

    @SerializedName("is_main_thread")
    public final boolean LJIIIIZZ;

    @SerializedName("set_global_props_by_init_data")
    public final Integer LJIIIZ;

    public final List<String> LIZIZ() {
        return this.LJ;
    }

    public final Integer LIZJ() {
        return this.LJIIIZ;
    }

    public final boolean LJFF() {
        return this.LJIIIIZZ;
    }

    public C0NAC() {
        this(null, 0, null, null, null, null, null, null, false, null);
    }

    public final Set<Integer> LJI() {
        if (this.LIZLLL == null && this.LJFF == null) {
            return null;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        List<Integer> list = this.LIZLLL;
        if (list != null) {
            linkedHashSet.addAll(list);
        }
        List<Integer> list2 = this.LJFF;
        if (list2 != null) {
            linkedHashSet.addAll(list2);
        }
        return linkedHashSet;
    }

    public final boolean LJ(String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        List<String> list = this.LIZ;
        if (list == null || list.isEmpty() || !this.LIZ.contains(pageName)) {
            return false;
        }
        return true;
    }

    public final boolean LIZLLL(String pageName, boolean z) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        List<String> list = this.LIZ;
        if (list == null || list.isEmpty() || !this.LIZ.contains(pageName)) {
            return false;
        }
        if (z) {
            int i = this.LIZIZ;
            if (i != 2 && i != 3) {
                return false;
            }
        } else {
            int i2 = this.LIZIZ;
            if (i2 == 1 || i2 == 3) {
                return true;
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
    public final List<C0NAV> LIZ(List<C0NAV> cardList, Map<Integer, C0NAV> map, boolean z) {
        C0NAV c0nav;
        ArrayList arrayList;
        C0NAV c0nav2;
        int iIntValue;
        Integer num;
        Intrinsics.checkNotNullParameter(cardList, "cardList");
        List<Integer> list = this.LJFF;
        if (list != null && !list.isEmpty()) {
            if (z) {
                List<Integer> list2 = this.LJFF;
                arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(cardList);
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    int iIntValue2 = ((Number) it.next()).intValue();
                    Map<String, Integer> map2 = this.LJI;
                    if (map2 != null && (num = map2.get(String.valueOf(iIntValue2))) != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = UserPublishActiveness.INVALID_VALUE;
                    }
                    Iterator it2 = arrayList2.iterator();
                    int i = 0;
                    while (it2.hasNext()) {
                        C0NAV c0nav3 = (C0NAV) it2.next();
                        if (c0nav3.LIZIZ == iIntValue2) {
                            if (i < iIntValue) {
                                arrayList.add(c0nav3);
                                i++;
                            }
                        }
                    }
                }
            } else {
                List<Integer> list3 = this.LJFF;
                arrayList = new ArrayList();
                Iterator it3 = list3.iterator();
                while (it3.hasNext()) {
                    int iIntValue3 = ((Number) it3.next()).intValue();
                    if (map != null && (c0nav2 = map.get(Integer.valueOf(iIntValue3))) != null) {
                        arrayList.add(c0nav2);
                    }
                }
            }
            return arrayList;
        }
        ArrayList arrayList3 = new ArrayList();
        List<Integer> list4 = this.LIZJ;
        if (list4 != null && !list4.isEmpty()) {
            List<Integer> list5 = this.LIZJ;
            for (C0NAV c0nav4 : cardList) {
                if (!list5.contains(Integer.valueOf(c0nav4.LIZIZ))) {
                    arrayList3.add(c0nav4);
                }
            }
        } else {
            arrayList3.addAll(cardList);
        }
        Integer num2 = this.LJII;
        ArrayList arrayListSubList = arrayList3;
        if (num2 != null) {
            arrayListSubList = arrayList3.subList(0, Math.min(arrayList3.size(), num2.intValue()));
        }
        List<Integer> list6 = this.LIZLLL;
        if (list6 != null && !list6.isEmpty()) {
            Iterator it4 = this.LIZLLL.iterator();
            while (it4.hasNext()) {
                int iIntValue4 = ((Number) it4.next()).intValue();
                if (map != null && (c0nav = map.get(Integer.valueOf(iIntValue4))) != null) {
                    arrayListSubList.add(c0nav);
                }
            }
        }
        return arrayListSubList;
    }

    public C0NAC(List<String> list, int i, List<Integer> list2, List<Integer> list3, List<String> list4, List<Integer> list5, Map<String, Integer> map, Integer num, boolean z, Integer num2) {
        this.LIZ = list;
        this.LIZIZ = i;
        this.LIZJ = list2;
        this.LIZLLL = list3;
        this.LJ = list4;
        this.LJFF = list5;
        this.LJI = map;
        this.LJII = num;
        this.LJIIIIZZ = z;
        this.LJIIIZ = num2;
    }
}
