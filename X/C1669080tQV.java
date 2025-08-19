package X;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tQV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1669080tQV {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Integer num) {
        if (num != null) {
            if (num.intValue() == 0) {
                return "small";
            }
            if (num.intValue() == 1) {
                return "medium";
            }
            if (num.intValue() == 2) {
                return LiveAudienceAvatarConfig.DEFAULT;
            }
            return null;
        }
        return null;
    }

    public static void LJFF(String clickPosition) {
        Intrinsics.checkNotNullParameter(clickPosition, "clickPosition");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("click_position", clickPosition);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("small_window_open_guide_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.o.pip.utils.OPiPMobUtil", "com.ss.android.ugc.aweme.o.pip.utils.OPiPMobUtil", "mobSettingGuideClick", "(Ljava/lang/String;)V", "0");
    }

    public static void LIZIZ(String str, Map map) {
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        if (str == null) {
            str = "";
        }
        eventMapBuilder.appendParam("small_window_enter_method", str);
        eventMapBuilder.appendParam((Map<? extends String, ? extends String>) map);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("fullscreen_small_window", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.o.pip.utils.OPiPMobUtil", "com.ss.android.ugc.aweme.o.pip.utils.OPiPMobUtil", "mobBackToApp", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
    }

    public static void LIZLLL(Long l, String str) {
        long jLongValue;
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("small_window_enter_method", str);
        eventMapBuilder.appendParam("content_type", UGCMonitor.TYPE_VIDEO);
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        eventMapBuilder.appendParam("duration", jLongValue);
        eventMapBuilder.appendParam("small_window_type", "landscape");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("small_window_mode_duration", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.o.pip.utils.OPiPMobUtil", "com.ss.android.ugc.aweme.o.pip.utils.OPiPMobUtil", "mobPiPDuration", "(Ljava/lang/Long;Ljava/lang/String;)V", "0");
    }

    public static void LJ(String toastStatus, Map map) {
        Intrinsics.checkNotNullParameter(toastStatus, "toastStatus");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", "landscape_mode");
        eventMapBuilder.appendParam("enter_method", "more_set");
        eventMapBuilder.appendParam("toast_status", toastStatus);
        eventMapBuilder.appendParam((Map<? extends String, ? extends String>) map);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("small_window_status_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.o.pip.utils.OPiPMobUtil", "com.ss.android.ugc.aweme.o.pip.utils.OPiPMobUtil", "mobPiPToastStatus", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "0");
    }

    public static void LIZJ(String str, String str2, Map map) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("event_type", str2);
        eventMapBuilderNewBuilder.appendParam("small_window_enter_method", str);
        eventMapBuilderNewBuilder.appendParam((Map<? extends String, ? extends String>) map);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("close_small_window_mode", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.o.pip.utils.OPiPMobUtil", "com.ss.android.ugc.aweme.o.pip.utils.OPiPMobUtil", "mobExitPiP", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "0");
    }
}
