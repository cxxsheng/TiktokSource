package X;

import android.content.Context;
import com.bytedance.android.ec.core.utils.LoginUtil;
import com.bytedance.android.livesdk.livecommerce.event.ECEventV3;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS0S4400000_14;
import kotlin.jvm.internal.ALambdaS84S1300000_14;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OKa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C621730OKa {
    public static void LIZIZ(String reason, String str, List list) {
        ECEventV3 eCEventV3 = new ECEventV3() { // from class: X.0OKb
            {
                LIZLLL("method", "default");
            }
        };
        Intrinsics.checkNotNullParameter(reason, "reason");
        eCEventV3.LIZLLL("failure_reason", reason);
        String strValueOf = String.valueOf(list);
        eCEventV3.LIZLLL("action_params_type", str);
        eCEventV3.LIZLLL("paramsTypes", strValueOf);
        eCEventV3.LJII();
    }

    public static void LIZ(Context context, String str, String str2, String str3, String str4, List list, List list2, Map map, Map map2, int i) {
        Map mapEmptyMap = map;
        List list3 = list2;
        List list4 = list;
        Map mapEmptyMap2 = null;
        if ((i & 32) != 0) {
            list4 = null;
        }
        if ((i & 64) != 0) {
            list3 = null;
        }
        if ((i & 128) != 0) {
            mapEmptyMap = null;
        }
        if ((i & 256) == 0) {
            mapEmptyMap2 = map2;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        if (Intrinsics.areEqual(str4, "xtab_mall")) {
            if (mapEmptyMap2 == null) {
                mapEmptyMap2 = MapsKt__MapsKt.emptyMap();
            }
            if (mapEmptyMap == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            LoginUtil.INSTANCE.checkLogin(context, new ALambdaS84S1300000_14(str3, (String) context, (Context) mapEmptyMap2, (Map<String, String>) mapEmptyMap, (Map<String, String>) 5));
            return;
        }
        LoginUtil.INSTANCE.checkLogin(context, new ALambdaS0S4400000_14(str, str2, (String) list3, (List<String>) str3, (String) mapEmptyMap2, (Map<String, String>) str4, (String) list4, (List<Integer>) context, (Context) 1));
    }
}
