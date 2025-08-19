package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0olm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1490070olm {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(EventMapBuilder eventMapBuilder, JSONObject jSONObject) {
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            eventMapBuilder.appendParam(next, jSONObject.opt(next));
        }
    }

    public static void LIZIZ(String traceSessionId, Integer num, String str, int i) {
        Intrinsics.checkNotNullParameter(traceSessionId, "traceSessionId");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        JSONObject jSONObjectLJ = C167H.LJ(traceSessionId);
        if (jSONObjectLJ != null) {
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            LIZ(eventMapBuilderNewBuilder, jSONObjectLJ);
        }
        try {
            JSONObject jSONObject = new JSONObject("{}");
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            LIZ(eventMapBuilderNewBuilder, jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.al.uti.cus14", "mpoipicope1", "org/json/JSONException", ProfileManager.VERSION);
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", "album_page");
        eventMapBuilderNewBuilder.appendParam("enter_method", "slide_album_pic");
        eventMapBuilderNewBuilder.appendParam("tab_order", num);
        eventMapBuilderNewBuilder.appendParam("tab_name", str);
        eventMapBuilderNewBuilder.appendParam("pic_location", i);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("poi_pic_operation", mapBuilder);
    }
}
