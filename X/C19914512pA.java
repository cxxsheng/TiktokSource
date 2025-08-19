package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12pA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19914512pA {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Map shareParams) {
        Intrinsics.checkNotNullParameter(shareParams, "shareParams");
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : ((HashMap) shareParams).entrySet()) {
            jSONObject.put((String) entry.getKey(), entry.getValue());
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ug_share_page_click", jSONObject, "com.ss.android.ugc.aweme.shareplatform.monitor.ShareTeaMobHelper", "com.ss.android.ugc.aweme.shareplatform.monitor.ShareTeaMobHelper", "channelClick", "(Ljava/util/Map;)V", "0");
    }

    public static void LIZIZ(Map shareParams) throws JSONException {
        Intrinsics.checkNotNullParameter(shareParams, "shareParams");
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : shareParams.entrySet()) {
            jSONObject.put((String) entry.getKey(), entry.getValue());
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ug_share_success", jSONObject, "com.ss.android.ugc.aweme.shareplatform.monitor.ShareTeaMobHelper", "com.ss.android.ugc.aweme.shareplatform.monitor.ShareTeaMobHelper", "shareSuccess", "(Ljava/util/Map;)V", "0");
    }
}
