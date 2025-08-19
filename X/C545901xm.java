package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.01xm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C545901xm {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        String strOptString;
        if (jSONObject3 != null) {
            strOptString = jSONObject3.optString("event_name");
        } else {
            strOptString = null;
        }
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (Intrinsics.areEqual(next, "trigger")) {
                    eventMapBuilder.appendParam("trigger_v2", jSONObject.optString(next));
                } else {
                    eventMapBuilder.appendParam(next, jSONObject.optString(next));
                }
            }
        }
        if (jSONObject2 != null) {
            Iterator<String> itKeys2 = jSONObject2.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
            while (itKeys2.hasNext()) {
                String next2 = itKeys2.next();
                if (Intrinsics.areEqual(next2, "trigger")) {
                    eventMapBuilder.appendParam("trigger_v2", jSONObject2.optLong(next2));
                } else {
                    eventMapBuilder.appendParam(next2, jSONObject2.optLong(next2));
                }
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(strOptString, eventMapBuilder.builder(), "com.ss.android.ugc.aweme.crossplatform.monitor.MonitorHelper", "com.ss.android.ugc.aweme.crossplatform.monitor.MonitorHelper", "reportToTEAInternal", "(Lorg/json/JSONObject;Lorg/json/JSONObject;Lorg/json/JSONObject;)V", "0");
    }
}
