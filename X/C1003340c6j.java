package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0c6j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1003340c6j {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(String str) {
        Aweme aweme;
        if (!Intrinsics.areEqual(C994340bsD.LIZ(), "full")) {
            aweme = null;
        } else {
            aweme = C1004090c7w.LIZIZ;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (aweme != null) {
            eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
            eventMapBuilderNewBuilder.appendParam("group_id", aweme.getGroupIdForMob());
        }
        eventMapBuilderNewBuilder.appendParam("display", C994340bsD.LIZ());
        eventMapBuilderNewBuilder.appendParam("landing_page", str);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("leave_homepage_fresh", mapBuilder);
    }

    @JvmStatic
    public static final void LIZ(String str, HashMap params) {
        Intrinsics.checkNotNullParameter(params, "params");
        String strLIZIZ = C1972707hK.LIZ.LIZIZ(str);
        C8398039t DEFAULT = InterfaceC1992507kW.LIZ;
        Intrinsics.checkNotNullExpressionValue(DEFAULT, "DEFAULT");
        params.put("log_pb", DEFAULT.LIZ(strLIZIZ));
    }

    @JvmStatic
    public static final String LIZIZ(int i, Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        JSONObject jSONObjectLIZ = RequestIdService.LJ().LIZ(i, aweme);
        Intrinsics.checkNotNullExpressionValue(jSONObjectLIZ, "getRequestIdAndOrderJsonObject(...)");
        String strOptString = jSONObjectLIZ.optString("request_id");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        return strOptString;
    }
}
