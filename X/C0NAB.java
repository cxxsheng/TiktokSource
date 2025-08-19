package X;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NAB, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NAB extends C0NAC {

    @SerializedName("default_vm_count")
    public final int LJIIJ;

    @SerializedName("enable_pre_decode_from_cache")
    public final boolean LJIIJJI;

    @SerializedName("custom_cards_templates")
    public final List<C0NAG> LJIIL;

    @SerializedName("waiting_cached_data")
    public final boolean LJIILIIL;

    public final List<C0NAG> LJIIIIZZ() {
        return this.LJIIL;
    }

    public final boolean LJIIIZ() {
        return this.LJIILIIL;
    }

    public C0NAB() {
        this(null, 0, null, null, null, null, null, null, 1, false, null, true);
    }

    public final List<C0NAG> LJII(List<C0NAV> cardList, List<C0NAG> list) {
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        Intrinsics.checkNotNullParameter(cardList, "cardList");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        if (this.LJIIJJI) {
            Iterator<T> it = cardList.iterator();
            while (it.hasNext()) {
                String str = ((C0NAV) it.next()).LIZLLL;
                Integer num = (Integer) linkedHashMap.get(str);
                if (num != null) {
                    iIntValue3 = num.intValue();
                } else {
                    iIntValue3 = 0;
                }
                linkedHashMap.put(str, Integer.valueOf(iIntValue3 + 1));
            }
        }
        if (list != null) {
            for (C0NAG c0nag : list) {
                String strLIZ = c0nag.LIZ();
                if (strLIZ != null) {
                    Integer num2 = (Integer) linkedHashMap.get(strLIZ);
                    if (num2 != null) {
                        iIntValue = num2.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    Integer numLIZIZ = c0nag.LIZIZ();
                    if (numLIZIZ != null) {
                        iIntValue2 = numLIZIZ.intValue();
                    } else {
                        iIntValue2 = this.LJIIJ;
                    }
                    linkedHashMap.put(strLIZ, Integer.valueOf(iIntValue + iIntValue2));
                }
            }
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            arrayList.add(new C0NAG((String) entry.getKey(), (Integer) entry.getValue()));
        }
        return arrayList;
    }

    public C0NAB(List<String> list, int i, List<Integer> list2, List<Integer> list3, List<String> list4, List<Integer> list5, Map<String, Integer> map, Integer num, int i2, boolean z, List<C0NAG> list6, boolean z2) {
        super(list, i, list2, list3, list4, list5, map, num, false, null);
        this.LJIIJ = i2;
        this.LJIIJJI = z;
        this.LJIIL = list6;
        this.LJIILIIL = z2;
    }
}
