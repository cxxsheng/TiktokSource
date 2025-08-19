package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0YeV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C883480YeV {
    public static C883490YeW LIZ;
    public static boolean LIZIZ;

    public static void LIZ() {
        C883490YeW c883490YeW = LIZ;
        if (c883490YeW != null) {
            Intrinsics.checkNotNull(c883490YeW);
            C883490YeW c883490YeW2 = LIZ;
            Intrinsics.checkNotNull(c883490YeW2);
            int i = c883490YeW2.LIZIZ + 1;
            c883490YeW2.LIZIZ = i;
            c883490YeW.LIZIZ = i;
            C883490YeW c883490YeW3 = LIZ;
            Intrinsics.checkNotNull(c883490YeW3);
            long jCurrentTimeMillis = System.currentTimeMillis();
            C883490YeW c883490YeW4 = LIZ;
            Intrinsics.checkNotNull(c883490YeW4);
            c883490YeW3.LIZJ = jCurrentTimeMillis - c883490YeW4.LIZ;
        }
    }

    public static void LIZIZ(boolean z) throws JSONException {
        LIZIZ = z;
        if (z) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            C883490YeW c883490YeW = new C883490YeW();
            LIZ = c883490YeW;
            Intrinsics.checkNotNull(c883490YeW);
            c883490YeW.LIZ = jCurrentTimeMillis;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "start");
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("search_aweme_patch_interactive_monitor", jSONObject, "com.ss.android.ugc.aweme.discover.metrics.SearchAwemePatchResultInteractiveEvent", "com.ss.android.ugc.aweme.discover.metrics.SearchAwemePatchResultInteractiveEvent", "start", "(Z)V", "0");
        }
    }
}
