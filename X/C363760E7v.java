package X;

import com.bytedance.android.ec.yata.chain.event.EventContext;
import com.bytedance.android.ec.yata.common.error.YataErrorManager;
import com.bytedance.android.ec.yata.common.expr.IExprFunctionAbility;
import com.bytedance.android.ec.yata.common.expr.YataExprResult;
import com.xiaomi.mipush.sdk.Constants;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt___StringsKt;

/* renamed from: X.0E7v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C363760E7v {
    public static final /* synthetic */ int LIZ = 0;

    public static Map LIZ(EventContext eventContext, Map map, Map map2, List list) {
        if (map == null) {
            return null;
        }
        if (map.isEmpty()) {
            return MapsKt__MapsKt.emptyMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            if (StringsKt__StringsJVMKt.startsWith$default(str, Constants.COLON_SEPARATOR, false, 2, null)) {
                Lazy lazy = eventContext.LJII.LIZJ;
                KProperty[] kPropertyArr = C363770E7w.LJIIIZ;
                YataExprResult yataExprResultEvaluate = ((IExprFunctionAbility) lazy.getValue()).evaluate(String.valueOf(entry.getValue()), map2);
                if (yataExprResultEvaluate.LIZ) {
                    YataErrorManager yataErrorManagerLIZIZ = eventContext.LJII.LIZIZ();
                    if (yataErrorManagerLIZIZ != null) {
                        C363660E7l c363660E7lLJI = C363640E7j.LJI();
                        c363660E7lLJI.LIZ("common_expr_handle_error");
                        C1GLN.LIZ(c363660E7lLJI, eventContext);
                        c363660E7lLJI.LJFF(yataExprResultEvaluate);
                        c363660E7lLJI.LJIIIZ = true;
                        c363660E7lLJI.LJIIJ = "表达式执行异常";
                        yataErrorManagerLIZIZ.LIZIZ(c363660E7lLJI);
                    }
                } else {
                    linkedHashMap.put(StringsKt___StringsKt.drop(str, 1), yataExprResultEvaluate.LIZJ);
                }
            } else if (list.contains(str)) {
                Object obj = map.get(entry.getKey());
                if (!(obj instanceof Map)) {
                    obj = null;
                }
                linkedHashMap.put(str, LIZ(eventContext, (Map) obj, map2, CollectionsKt__CollectionsKt.emptyList()));
            } else {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }
}
