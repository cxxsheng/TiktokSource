package X;

import com.bytedance.android.ec.yata.common.expr.IExprFunctionAbility;
import com.bytedance.android.ec.yata.common.expr.YataExprResult;
import com.bytedance.android.ec.yata.common.patch.PatchInfo;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt___StringsKt;

/* renamed from: X.0E7h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C363620E7h {
    public final IExprFunctionAbility LIZ;
    public final List<PatchInfo> LIZIZ;
    public final Map<String, Object> LIZJ;
    public final Map<String, Object> LIZLLL;

    public final C363650E7k LIZ() {
        boolean z;
        Map mapLJFF;
        List<PatchInfo> list = this.LIZIZ;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return new C363650E7k(true, C02GR.LJFF(this.LIZJ), null, null);
        }
        for (PatchInfo patchInfo : this.LIZIZ) {
            Set<String> setKeySet = patchInfo.keySet();
            Intrinsics.checkExpressionValueIsNotNull(setKeySet, "patchInfo.keys");
            ArrayList arrayList = new ArrayList();
            for (Object obj : setKeySet) {
                String it = (String) obj;
                Intrinsics.checkExpressionValueIsNotNull(it, "it");
                if (StringsKt__StringsJVMKt.startsWith$default(it, Constants.COLON_SEPARATOR, false, 2, null)) {
                    arrayList.add(obj);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                String exprKey = (String) it2.next();
                Object obj2 = patchInfo.get((Object) exprKey);
                if (!(obj2 instanceof String)) {
                    obj2 = null;
                }
                String str = (String) obj2;
                if (str != null) {
                    YataExprResult yataExprResultEvaluate = this.LIZ.evaluate(str, this.LIZLLL);
                    if (yataExprResultEvaluate.LIZ) {
                        return new C363650E7k(false, null, yataExprResultEvaluate, null);
                    }
                    Intrinsics.checkExpressionValueIsNotNull(exprKey, "exprKey");
                    patchInfo.put(StringsKt___StringsKt.drop(exprKey, 1), yataExprResultEvaluate.LIZJ);
                }
            }
        }
        C2305111F4o c2305111F4o = C2305111F4o.LIZ;
        Map<String, Object> map = this.LIZJ;
        List<PatchInfo> list2 = this.LIZIZ;
        c2305111F4o.getClass();
        C0E6L c0e6lLJI = C2305111F4o.LJI(list2, map, true);
        if (c0e6lLJI.LIZIZ) {
            Map<String, Object> map2 = c0e6lLJI.LIZJ;
            if (map2 != null) {
                mapLJFF = C02GR.LJFF(map2);
            } else {
                mapLJFF = null;
            }
            return new C363650E7k(true, mapLJFF, null, c0e6lLJI);
        }
        return new C363650E7k(false, null, null, c0e6lLJI);
    }

    public C363620E7h(IExprFunctionAbility iExprFunctionAbility, List<PatchInfo> list, Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
        this.LIZ = iExprFunctionAbility;
        this.LIZIZ = list;
        this.LIZJ = map;
        this.LIZLLL = map2;
    }
}
