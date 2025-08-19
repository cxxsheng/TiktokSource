package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.021n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5636021n {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Map values, String eventName, C1251120iYN launchInfo, String routeSession, String str, Long l, Long l2) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(values, "values");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(launchInfo, "launchInfo");
        Intrinsics.checkNotNullParameter(routeSession, "routeSession");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("consume_event_name", eventName);
        eventMapBuilder.appendParam("consume_event_params", values);
        try {
            Uri uri = Uri.parse(launchInfo.LJ);
            String path = uri.getPath();
            String host = uri.getHost();
            String queryParameter = uri.getQueryParameter("gd_label");
            if (queryParameter != null) {
                eventMapBuilder.appendParam("gd_label", queryParameter);
            }
            if (path != null) {
                eventMapBuilder.appendParam(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, path);
            }
            if (host != null) {
                eventMapBuilder.appendParam("host", host);
            }
            if (str != null) {
                eventMapBuilder.appendParam(MiPushMessage.KEY_EXTRA, new JSONObject().put("dest_activity", str));
            }
            if (l != null) {
                long jCurrentTimeMillis = System.currentTimeMillis() - l.longValue();
                eventMapBuilder.appendParam("consume_wait_time", jCurrentTimeMillis);
                if (l2 != null) {
                    lValueOf = Long.valueOf(l2.longValue() + jCurrentTimeMillis);
                } else {
                    lValueOf = null;
                }
                eventMapBuilder.appendParam("consume_all_time", lValueOf);
            }
            eventMapBuilder.appendParam("schema", launchInfo.LJ);
            eventMapBuilder.appendParam("route_session", routeSession);
            if (!C373601Ql.LIZ()) {
                CrashlyticsWrapper.log("ColoringMobHelper", "mob " + eventMapBuilder.builder());
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("user_consume_monitor", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.routemonitor.coloring.ColoringMobHelper", "com.ss.android.ugc.aweme.routemonitor.coloring.ColoringMobHelper", "mob", "(Ljava/util/Map;Ljava/lang/String;Lcom/ss/android/ugc/route_monitor/impl/launch_info/LaunchInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)V", "0");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rou1.col4.col41", "m", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log("ColoringMobHelper", "数据上报失败");
        }
    }
}
