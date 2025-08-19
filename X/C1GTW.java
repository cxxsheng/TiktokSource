package X;

import com.bytedance.qss.common.blackinfodata.BlackInfoData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GTW, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GTW {
    public static boolean LIZ;

    public static void LIZ(String str, BlackInfoData blackInfoData) {
        Function0<BlackInfoData> function0;
        if (!Intrinsics.areEqual(str, "two_feed_move_detector_black") && !Intrinsics.areEqual(str, "user_screenshot_detector_black")) {
            Function4<? super String, ? super String, ? super String, ? super String, Unit> function4 = C1GTT.LIZLLL;
            if (function4 != null) {
                function4.invoke(str, "not_get_reason", "", "");
                return;
            }
            return;
        }
        if (blackInfoData == null && ((function0 = C1GTT.LIZIZ) == null || (blackInfoData = function0.invoke()) == null)) {
            return;
        }
        if (blackInfoData.isGetSomeErrorInfo()) {
            String someErrorInfo = blackInfoData.getSomeErrorInfo();
            String json = blackInfoData.toJson();
            C1GTV.LIZ = System.currentTimeMillis();
            C1GTV.LIZIZ = "get_reason";
            C1GTV.LIZJ = someErrorInfo;
            C1GTV.LIZLLL = json;
            if (LIZ) {
                return;
            }
            LIZ = true;
            Function4<? super String, ? super String, ? super String, ? super String, Unit> function42 = C1GTT.LIZLLL;
            if (function42 == null) {
                return;
            }
            function42.invoke(str, "get_reason", blackInfoData.getSomeErrorInfo(), blackInfoData.toJson());
            return;
        }
        Function4<? super String, ? super String, ? super String, ? super String, Unit> function43 = C1GTT.LIZLLL;
        if (function43 == null) {
            return;
        }
        function43.invoke(str, "not_get_reason", "", blackInfoData.toJson());
    }
}
