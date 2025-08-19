package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tQL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1668980tQL {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(boolean z) {
        String str;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
        eventMapBuilderNewBuilder.appendParam("enter_method", "setting");
        if (z) {
            str = "open";
        } else {
            str = "off";
        }
        eventMapBuilderNewBuilder.appendParam("to_status", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("small_window_mode_setting", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.utils.SettingPlayerMobHelper", "com.ss.android.ugc.aweme.setting.utils.SettingPlayerMobHelper", "mobKeepPiPSwitch", "(Z)V", "0");
    }

    public static void LIZIZ(String toastStatus) {
        Intrinsics.checkNotNullParameter(toastStatus, "toastStatus");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", "personal_homepage");
        eventMapBuilder.appendParam("toast_status", toastStatus);
        eventMapBuilder.appendParam("enter_method", "setting");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("small_window_status_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.setting.utils.SettingPlayerMobHelper", "com.ss.android.ugc.aweme.setting.utils.SettingPlayerMobHelper", "mobPiPToastStatus", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZJ(String clickPosition) {
        Intrinsics.checkNotNullParameter(clickPosition, "clickPosition");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("click_position", clickPosition);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("small_window_open_guide_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.utils.SettingPlayerMobHelper", "com.ss.android.ugc.aweme.setting.utils.SettingPlayerMobHelper", "mobSettingGuideClick", "(Ljava/lang/String;)V", "0");
    }
}
