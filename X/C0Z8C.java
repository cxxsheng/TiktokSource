package X;

import O.O;
import android.util.Log;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Z8C, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z8C {
    public static final ConcurrentHashSet<String> LIZ = new ConcurrentHashSet<>();

    public static void LIZ(String tag, String extraMsg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
        CachalotALog.LIZJ("UnusedCodeAccessMarker", O.C("unused code accessed: ", tag, ", extraMsg: ", extraMsg), new Throwable());
        if (LIZ.add(tag)) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("tag", tag);
            jSONObject.put("extraMsg", extraMsg);
            jSONObject.put("stacktrace", Log.getStackTraceString(new Throwable()));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("search_unused_code_accessed", jSONObject, "com.ss.android.ugc.aweme.utils.UnusedCodeAccessMarker", "com.ss.android.ugc.aweme.utils.UnusedCodeAccessMarker", "markAccess", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
        }
    }
}
