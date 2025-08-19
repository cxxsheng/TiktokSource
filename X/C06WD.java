package X;

import com.bytedance.android.livesdk.utils.ab.CleanScreenABUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.06WD, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06WD {
    public static void LIZ(String clearType) {
        Intrinsics.checkNotNullParameter(clearType, "clearType");
        if (CleanScreenABUtils.enableNewClear(Boolean.FALSE)) {
            return;
        }
        HashMap map = new HashMap();
        map.put("clear_type", clearType);
        long jCurrentTimeMillis = System.currentTimeMillis() - C1534205sn.LIZIZ;
        if (jCurrentTimeMillis <= 0) {
            jCurrentTimeMillis = 10;
        }
        String strValueOf = String.valueOf(jCurrentTimeMillis);
        if (strValueOf == null) {
            return;
        }
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) strValueOf, '.', 0, false, 6, (Object) null);
        if (iIndexOf$default >= 0 && iIndexOf$default <= strValueOf.length()) {
            strValueOf = strValueOf.substring(0, iIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strValueOf, "substring(...)");
        }
        map.put("duration", strValueOf);
        map.put("simple_mode_duration", "0");
        map.put("pure_mode_duration", "0");
        C2359291HGy.LIZLLL().sendLog("livesdk_live_duration_under_screen_clear", map, new C274780Aj3(), Room.class);
    }
}
