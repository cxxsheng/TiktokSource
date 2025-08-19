package X;

import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.StringExt_androidKt;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0fYG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1135730fYG {
    public static boolean LIZ = true;
    public static boolean LIZIZ = true;
    public static boolean LIZJ = true;
    public static boolean LIZLLL = true;
    public static boolean LJ = true;
    public static boolean LJFF = true;
    public static boolean LJI = true;
    public static boolean LJII;
    public static boolean LJIIIIZZ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0159  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.app.event.EventMapBuilder LIZ(X.InterfaceC1135920fYZ r7) {
        /*
            Method dump skipped, instructions count: 367
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1135730fYG.LIZ(X.0fYZ):com.ss.android.ugc.aweme.app.event.EventMapBuilder");
    }

    public static void LIZIZ(InterfaceC1135920fYZ interfaceC1135920fYZ, String str) {
        if (interfaceC1135920fYZ == null || !LJII) {
            return;
        }
        LJII = false;
        EventMapBuilder eventMapBuilderLIZ = LIZ(interfaceC1135920fYZ);
        eventMapBuilderLIZ.appendParam("is_cold_start", Boolean.valueOf(LJFF));
        if (LJFF) {
            LJFF = false;
        }
        eventMapBuilderLIZ.appendParam(MiPushCommandMessage.KEY_REASON, str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("common_pendant_stop_timer", eventMapBuilderLIZ.builder(), "com.ss.android.ugc.luckybird.pendant.utils.PendantEventReporter", "com.ss.android.ugc.luckybird.pendant.utils.PendantEventReporter", "reportPendantStopTimerEvent", "(Lcom/ss/android/ugc/luckybird/pendant/core/view/IPendantView;Ljava/lang/String;)V", "0");
    }

    public static void LIZJ(C1136920faB c1136920faB, String str) {
        String str2;
        String strLIZLLL;
        JSONObject jSONObjectOrNull;
        if (IsNotNullOrEmptyKt.isNotNullOrEmpty(str)) {
            str2 = "sdk_ug_resource_click";
        } else {
            str2 = "sdk_ug_resource_show";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (c1136920faB != null && (strLIZLLL = c1136920faB.LIZLLL()) != null && (jSONObjectOrNull = StringExt_androidKt.toJSONObjectOrNull(strLIZLLL)) != null) {
            Iterator<String> itKeys = jSONObjectOrNull.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                eventMapBuilderNewBuilder.appendParam(next, jSONObjectOrNull.get(next));
            }
        }
        eventMapBuilderNewBuilder.appendParam("page_type", "feed");
        if (IsNotNullOrEmptyKt.isNotNullOrEmpty(str)) {
            eventMapBuilderNewBuilder.appendParam("button_type", str);
            eventMapBuilderNewBuilder.appendParam("button_name", str);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str2, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.luckybird.pendant.utils.PendantEventReporter", "com.ss.android.ugc.luckybird.pendant.utils.PendantEventReporter", "reportSDKEvent", "(Lcom/ss/android/ugc/campaign/api/coin/fusion/SubFlamePendant;Ljava/lang/String;)V", "0");
    }
}
