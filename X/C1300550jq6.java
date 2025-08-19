package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jq6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1300550jq6 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(String controlsName, String str, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(controlsName, "controlsName");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("controls_name", controlsName);
        if (str != null && str.length() != 0) {
            eventMapBuilderNewBuilder.appendParam("controls_id", str);
        }
        if (map != null) {
            eventMapBuilderNewBuilder.appendParam("extra_params", map);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("notice_monitor_event", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.socialnotice.utils.NoticeMonitorMob", "com.ss.android.ugc.aweme.socialnotice.utils.NoticeMonitorMob", "sendLog", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", ProfileManager.VERSION);
    }
}
