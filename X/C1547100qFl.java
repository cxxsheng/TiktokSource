package X;

import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* renamed from: X.0qFl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1547100qFl {
    public static C1547110qFm LIZ(JSONObject data, C1547110qFm c1547110qFm) {
        Intrinsics.checkNotNullParameter(data, "data");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Iterator<String> itKeys = data.keys();
        String str = null;
        if (itKeys != null) {
            while (itKeys.hasNext()) {
                String timingKey = itKeys.next();
                Intrinsics.checkNotNullExpressionValue(timingKey, "timingKey");
                if (StringsKt__StringsJVMKt.startsWith$default(timingKey, "tick_", false, 2, null)) {
                    long jOptLong = data.optLong(timingKey);
                    if (jOptLong > 0) {
                        linkedHashMap.put(timingKey, Long.valueOf(jOptLong));
                    }
                }
                if (C1547110qFm.LIZLLL.contains(timingKey) || StringsKt__StringsJVMKt.startsWith$default(timingKey, "flag_", false, 2, null)) {
                    Object objOpt = data.opt(timingKey);
                    if (objOpt != null) {
                        linkedHashMap2.put(timingKey, objOpt);
                    }
                }
            }
        }
        String strOptString = data.optString("ttwebview_new_metrics");
        if (strOptString != null) {
            str = strOptString;
        }
        if ((!linkedHashMap.isEmpty()) || (!linkedHashMap2.isEmpty())) {
            if (c1547110qFm == null) {
                c1547110qFm = new C1547110qFm();
            }
            c1547110qFm.LIZ.putAll(linkedHashMap);
            c1547110qFm.LIZIZ.putAll(linkedHashMap2);
        }
        if (str != null && c1547110qFm != null) {
            c1547110qFm.LIZJ = str;
        }
        return c1547110qFm;
    }
}
