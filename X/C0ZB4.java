package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.search.op.utils.SearchJson;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0ZB4, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZB4 {
    public static void LIZ(String actionType, JSONObject logData) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(logData, "logData");
        SearchJson.LIZ.getClass();
        SearchJson.LJFF(logData, "action_type", actionType);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_correction", logData, "com.ss.android.ugc.aweme.search.cachalot.factory.SearchCorrectCardFactory", "com.ss.android.ugc.aweme.search.cachalot.factory.SearchCorrectCardFactory$Companion", "sendSearchCorrectionEvent", "(Ljava/lang/String;Lorg/json/JSONObject;)Z", "0");
    }
}
