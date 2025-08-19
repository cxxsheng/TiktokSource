package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0emh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1106240emh {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String guideType, String enterFrom, String clickTarget, HashMap map) {
        String jSONString;
        Intrinsics.checkNotNullParameter(guideType, "guideType");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(clickTarget, "clickTarget");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("guide_mid_type", guideType);
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("click_target", clickTarget);
        if (map != null) {
            jSONString = FormatExtensionKtKt.toJSONString(map);
        } else {
            jSONString = null;
        }
        eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_EXTRA, jSONString);
        eventMapBuilderNewBuilder.appendParam("reward_preview_from", "");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ug_desktop_app_mid_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.task.widgettask.WidgetIncentiveMobHelper", "com.ss.android.ugc.aweme.task.widgettask.WidgetIncentiveMobHelper", "mobWidgetIncentiveDialogClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;Ljava/lang/String;)V", "0");
    }

    public static void LIZIZ(String guideType, String enterFrom, String str, HashMap map) {
        String jSONString;
        Intrinsics.checkNotNullParameter(guideType, "guideType");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("guide_mid_type", guideType);
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        if (map != null) {
            jSONString = FormatExtensionKtKt.toJSONString(map);
        } else {
            jSONString = null;
        }
        eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_EXTRA, jSONString);
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("reward_preview_from", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ug_desktop_app_mid_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.task.widgettask.WidgetIncentiveMobHelper", "com.ss.android.ugc.aweme.task.widgettask.WidgetIncentiveMobHelper", "mobWidgetIncentiveDialogShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;Ljava/lang/String;)V", "0");
    }
}
