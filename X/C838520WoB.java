package X;

import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WoB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C838520WoB {
    public static final Map<String, String> LIZ(C838530WoC c838530WoC) {
        Intrinsics.checkNotNullParameter(c838530WoC, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("operate_type", String.valueOf(c838530WoC.LIZ));
        linkedHashMap.put("operate_time", String.valueOf(c838530WoC.LIZIZ));
        String str = c838530WoC.LIZJ;
        if (str != null) {
            linkedHashMap.put("operate_listener", str);
        }
        String str2 = c838530WoC.LIZLLL;
        if (str2 != null) {
            linkedHashMap.put("operate_view", str2);
        }
        Integer num = c838530WoC.LJ;
        if (num != null) {
            linkedHashMap.put("operate_view_id", String.valueOf(num.intValue()));
        }
        C278440Aox c278440Aox = c838530WoC.LJFF;
        if (c278440Aox != null && c838530WoC.LJI != null) {
            linkedHashMap.put("operate_start_move", GsonUtil.toJson(c278440Aox));
            linkedHashMap.put("operate_end_move", GsonUtil.toJson(c838530WoC.LJI));
        }
        return linkedHashMap;
    }
}
