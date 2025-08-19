package X;

import com.bytedance.android.live.core.log.ALogger;
import java.util.LinkedHashMap;

/* renamed from: X.0Btv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C307000Btv {
    public static C306980Btt LIZ;

    public static void LIZ() {
        ALogger.i("DynamicBizExtController", "onDynamicWidgetCreate");
        C306980Btt c306980Btt = new C306980Btt();
        LIZ = c306980Btt;
        if (!C307660Buz.LIZLLL()) {
            ALogger.i("DynamicBizLogHelper", "onDynamicWidgetCreate");
            C0C7H.LJIIJ().LJI(c306980Btt.LIZJ);
        }
    }

    public static void LIZIZ() {
        ALogger.i("DynamicBizExtController", "onDynamicWidgetDestroy");
        C306980Btt c306980Btt = LIZ;
        if (c306980Btt != null && !C307660Buz.LIZLLL()) {
            ALogger.i("DynamicBizLogHelper", "onDynamicWidgetDestroy");
            C0C7H.LJIIJ().LJIIIZ(c306980Btt.LIZJ);
            if (!c306980Btt.LIZ.isEmpty()) {
                c306980Btt.LIZ(null);
                if (C0C7H.LJIIJ().LJIIL()) {
                    c306980Btt.LIZJ(null);
                }
            }
            ((LinkedHashMap) c306980Btt.LIZ).clear();
        }
        LIZ = null;
        C644470P9m c644470P9m = C644470P9m.LIZ;
        C644470P9m.LIZLLL("onDynamicWidgetDestroy");
    }
}
