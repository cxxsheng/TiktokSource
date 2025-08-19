package X;

import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.shopping.orderlist.common.freq.FreqActionType;
import com.bytedance.android.shopping.orderlist.common.freq.FreqParam;
import com.bytedance.android.shopping.orderlist.common.freq.FreqStatus;
import com.bytedance.android.shopping.orderlist.common.freq.FreqStrategy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0E20, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0E20 {
    public static final FreqParam LIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Object objFromJson = GsonUtil.fromJson(str, (Class<Object>) FreqParam.class);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        return (FreqParam) objFromJson;
    }

    public static final List<FreqStrategy> LIZIZ(List<? extends Map<String, ? extends Object>> list) {
        FreqStatus freqStatus;
        Set setKeySet;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Map map = (Map) it.next();
            Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(String.valueOf(map.get("freezing_period")));
            Long longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(String.valueOf(map.get("lookback_period")));
            String strValueOf = String.valueOf(map.get("target_status"));
            Intrinsics.checkNotNullParameter(strValueOf, "<this>");
            FreqStatus.Companion.getClass();
            FreqStatus[] freqStatusArrValues = FreqStatus.values();
            int length = freqStatusArrValues.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    freqStatus = freqStatusArrValues[i];
                    if (Intrinsics.areEqual(freqStatus.getStatus(), strValueOf)) {
                        break;
                    }
                    i++;
                } else {
                    freqStatus = null;
                    break;
                }
            }
            Map map2 = (Map) GsonUtil.fromJson(String.valueOf(map.get("actions")), Map.class);
            FreqActionType freqActionType = new FreqActionType(null, null, null);
            if (map2 != null && (setKeySet = map2.keySet()) != null) {
                for (Object obj : setKeySet) {
                    if (Intrinsics.areEqual(obj, "view")) {
                        freqActionType.setView(LIZ(String.valueOf(map2.get(obj))));
                    } else if (Intrinsics.areEqual(obj, "click")) {
                        freqActionType.setClick(LIZ(String.valueOf(map2.get(obj))));
                    } else if (Intrinsics.areEqual(obj, "close")) {
                        freqActionType.setClose(LIZ(String.valueOf(map2.get(obj))));
                    }
                }
            }
            arrayList.add(new FreqStrategy(freqActionType, freqStatus, longOrNull, longOrNull2));
        }
        return arrayList;
    }
}
