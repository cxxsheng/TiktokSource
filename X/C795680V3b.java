package X;

import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0V3b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C795680V3b {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(Step step) {
        Intrinsics.checkNotNullParameter(step, "step");
        switch (C0V3Z.LIZ[step.ordinal()]) {
            case 1:
            case 2:
                return "phone_sms";
            case 3:
                return "phone_password";
            case 4:
            case 5:
                return "third_party";
            case 6:
                return "qr_sms_guide";
            case 7:
                return "one_key";
            case 8:
                return "trusted_env";
            case 9:
                return "chain_one_key";
            case 10:
                return "douyin_open";
            default:
                return String.valueOf(step.getValue());
        }
    }

    public static void LIZ(String eventName, JSONObject params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Iterator<String> itKeys = params.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            eventMapBuilderNewBuilder.appendParam(next, params.get(next));
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.account.monitor.AccountMonitorCommon", "com.ss.android.ugc.aweme.account.monitor.AccountMonitorCommon", "report", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
    }
}
