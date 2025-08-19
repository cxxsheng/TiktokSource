package X;

import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;

/* renamed from: X.1F72, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F72 {

    @SerializedName("main_btm_list")
    public final List<C1F71> LIZ;

    @SerializedName("rule_list")
    public final List<C1F73> LIZIZ;

    @SerializedName("btm_trace_config")
    public final C1F75 LIZJ;

    @SerializedName("virtual_stack_size")
    public final Integer LIZLLL;

    @SerializedName("use_virtual_stack")
    public final boolean LJ;
    public Map<String, C1F71> LJFF;
    public C1F73[][] LJI;

    public final C1F75 LIZJ() {
        return this.LIZJ;
    }

    public final boolean LIZLLL() {
        return this.LJ;
    }

    public final Integer LJ() {
        return this.LIZLLL;
    }

    public C1F72() {
        this(null, null, null, null, false);
    }

    public final C1F71 LIZ(String str) {
        if (str == null) {
            return null;
        }
        if (this.LJFF == null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            List<C1F71> list = this.LIZ;
            if (list != null) {
                for (C1F71 c1f71 : list) {
                    if (c1f71.LIZ() != null) {
                        linkedHashMap.put(c1f71.LIZ(), c1f71);
                    }
                }
            }
            this.LJFF = linkedHashMap;
        }
        Map<String, C1F71> map = this.LJFF;
        if (map == null) {
            return null;
        }
        return map.get(str);
    }

    public final Integer LIZIZ(int i, int i2) {
        Object[] objArr;
        C1F73 c1f73;
        int iLIZIZ;
        if (this.LJI == null) {
            C1F73[][] c1f73Arr = new C1F73[3][];
            int i3 = 0;
            do {
                C1F73[] c1f73Arr2 = new C1F73[3];
                int i4 = 0;
                do {
                    c1f73Arr2[i4] = null;
                    i4++;
                } while (i4 < 3);
                c1f73Arr[i3] = c1f73Arr2;
                i3++;
            } while (i3 < 3);
            List<C1F73> list = this.LIZIZ;
            if (list != null) {
                for (C1F73 c1f732 : list) {
                    int iLIZ = c1f732.LIZ();
                    if (iLIZ >= 0 && iLIZ < 3 && (iLIZIZ = c1f732.LIZIZ()) >= 0 && iLIZIZ < 3) {
                        c1f73Arr[c1f732.LIZ()][c1f732.LIZIZ()] = c1f732;
                    }
                }
            }
            this.LJI = c1f73Arr;
        }
        C1F73[][] c1f73Arr3 = this.LJI;
        if (c1f73Arr3 == null || (objArr = (Object[]) ArraysKt___ArraysKt.getOrNull(c1f73Arr3, i)) == null || (c1f73 = (C1F73) ArraysKt___ArraysKt.getOrNull(objArr, i2)) == null) {
            return null;
        }
        return Integer.valueOf(c1f73.LIZJ());
    }

    public C1F72(List<C1F71> list, List<C1F73> list2, C1F75 c1f75, Integer num, boolean z) {
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = c1f75;
        this.LIZLLL = num;
        this.LJ = z;
    }
}
