package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.03OV, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03OV {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(String str, Map map) {
        if (map.containsKey(str) && map.get(str) != null) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(String str, JSONObject jSONObject) {
        Object objCreateFailure;
        String strOptString;
        try {
            boolean z = true;
            if (jSONObject.optLong(str) <= 0 && (strOptString = jSONObject.optString(str)) != null && strOptString.length() != 0) {
                z = false;
            }
            objCreateFailure = Boolean.valueOf(z);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pay.basement.StreamDataManagerErrorReport", "chva", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Boolean bool = (Boolean) objCreateFailure;
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public static void LIZJ(String eventType, Aweme aweme, Map map) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(map, "map");
        if (!LIZ("playlet_id", map)) {
            C1697090u9g.LJIILJJIL(eventType, "lose_playlet_basic_info", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("lose_info", "playlet_id")), aweme, null);
        }
        if (!LIZ("author_id", map) || !LIZ("playlet_author_id", map)) {
            C1697090u9g.LJIILJJIL(eventType, "lose_playlet_basic_info", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("lose_info", "author_id")), aweme, null);
        }
    }

    public static void LIZLLL(String eventType, C1695330u6q paymentData, JSONObject json) {
        boolean z;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(paymentData, "paymentData");
        Intrinsics.checkNotNullParameter(json, "json");
        try {
            String strOptString = json.optString("playlet_id");
            if (strOptString == null || strOptString.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                C1697090u9g.LJIILJJIL(eventType, "lose_playlet_basic_info", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("lose_info", "playlet_id")), null, paymentData);
            }
            if (!LIZIZ("author_id", json) || !LIZIZ("playlet_author_id", json)) {
                C1697090u9g.LJIILJJIL(eventType, "lose_playlet_basic_info", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("lose_info", "author_id")), null, paymentData);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pay.basement.StreamDataManagerErrorReport", "reportErrorWhenPostSend", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
