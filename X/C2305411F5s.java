package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.1F5s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2305411F5s {
    public Integer LIZ;
    public String LIZIZ;
    public ArrayList<C2305411F5s> LIZJ;
    public JSONObject LIZLLL;

    public final C2305481F5z LIZ(C2305381F5p info) {
        int iIntValue;
        C2305401F5r c2305401F5r;
        Intrinsics.checkNotNullParameter(info, "info");
        C1F6G c1f6g = C1F6A.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("try match redirect rule: curRuleDetail: ");
        sb.append(this.LIZLLL);
        c1f6g.LIZIZ("AnnieXRedirectTag", StringBuilderCache.release(sb));
        C2236441CYl c2236441CYl = C2236451CYm.LIZ;
        Integer num = this.LIZ;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        C1F63 c1f64 = (C1F63) ((LinkedHashMap) c2236441CYl.LIZ).get(Integer.valueOf(iIntValue));
        if (c1f64 == null) {
            c1f64 = new C1F64();
        }
        if (!c1f64.LIZ(this)) {
            return null;
        }
        C2305391F5q c2305391F5q = info.LJFF;
        if (c2305391F5q != null && (c2305401F5r = c2305391F5q.LIZ) != null && c2305401F5r.LJIIIIZZ != null) {
            Intrinsics.checkNotNull(c2305391F5q);
            JSONArray jsonArr = c2305391F5q.LIZ.LJIIIIZZ;
            Integer value = this.LIZ;
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Any");
            Intrinsics.checkNotNullParameter(jsonArr, "jsonArr");
            Intrinsics.checkNotNullParameter(value, "value");
            jsonArr.put(value);
        }
        String str = this.LIZIZ;
        if (str != null) {
            Intrinsics.checkNotNull(str);
            return new C2305481F5z(str);
        }
        if (this.LIZJ == null) {
            return null;
        }
        int i = 0;
        while (true) {
            ArrayList<C2305411F5s> arrayList = this.LIZJ;
            Intrinsics.checkNotNull(arrayList);
            if (i >= C948920agx.LJ(arrayList)) {
                return null;
            }
            ArrayList<C2305411F5s> arrayList2 = this.LIZJ;
            Intrinsics.checkNotNull(arrayList2);
            C2305411F5s c2305411F5s = arrayList2.get(i);
            Intrinsics.checkNotNullExpressionValue(c2305411F5s, "(this.children)!![i]");
            C2305481F5z c2305481F5zLIZ = c2305411F5s.LIZ(info);
            if (c2305481F5zLIZ != null) {
                return c2305481F5zLIZ;
            }
            i++;
        }
    }

    public C2305411F5s(int i, String str, ArrayList<C2305411F5s> arrayList, JSONObject curRuleJSONObject) {
        Intrinsics.checkNotNullParameter(curRuleJSONObject, "curRuleJSONObject");
        this.LIZLLL = C1F6D.LIZLLL();
        this.LIZ = Integer.valueOf(i);
        this.LIZIZ = str;
        this.LIZJ = arrayList;
        this.LIZLLL = curRuleJSONObject;
    }
}
