package X;

import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.ArrayList;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.02JK, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02JK {
    public static final /* synthetic */ int LIZ = 0;

    static {
        new ArrayList();
    }

    public static void LIZIZ(String msg, String[] channel) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(channel, "channel");
        LIZ("mute_open_douyin", msg, channel);
    }

    public static void LIZ(String str, String str2, String[] strArr) throws JSONException {
        if (ArraysKt___ArraysKt.contains(strArr, "a_log")) {
            if (SettingsManager.getInstance().getBooleanValue("mute_aweme_alog_upload", false)) {
                CrashlyticsWrapper.log(4, str, str2);
            } else {
                CrashlyticsWrapper.log(str, str2);
            }
        }
        if (ArraysKt___ArraysKt.contains(strArr, "app_log")) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("message", str2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.mute.mutebusiness.manager.MuteBusinessMonitor", "com.ss.android.ugc.aweme.mute.mutebusiness.manager.MuteBusinessMonitor", "log", "(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V", "0");
        }
        if (ArraysKt___ArraysKt.contains(strArr, "apm_agent")) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("tag", str);
            jSONObject.put("message", str2);
            MonitorUtils.monitorCommonLog("audio_focus_manage", jSONObject);
        }
    }
}
