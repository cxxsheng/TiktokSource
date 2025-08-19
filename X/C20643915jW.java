package X;

import android.content.res.Configuration;
import android.os.Build;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_impl.cache.FontUserSetting;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.system.SystemFontScaleHelper;
import com.ss.ugc.aweme.large_font_mode_impl.system.SystemFontStatus;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15jW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20643915jW {
    public static final /* synthetic */ int LIZ = 0;

    static {
        Keva.getRepo("largeFontModeRepo");
    }

    public static void LIZIZ(FontMode localFontMode, int i, String reportReason) {
        boolean z;
        float systemFontScaleLimited;
        float fFloatValue;
        int i2;
        Intrinsics.checkNotNullParameter(localFontMode, "localFontMode");
        Intrinsics.checkNotNullParameter(reportReason, "reportReason");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("aweme_font_status", localFontMode.getModeLevel());
        boolean z2 = FontUserSetting.LJFF;
        int i3 = 0;
        int i4 = 1;
        if (i == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z2 == z) {
            i4 = 0;
        }
        eventMapBuilder.appendParam("is_changed", i4);
        eventMapBuilder.appendParam("sys_font_status", Float.valueOf(SystemFontScaleHelper.LIZLLL()));
        FontMode fontMode = LargeFontModeService.LIZ().getFontMode();
        FontMode fontMode2 = FontMode.FollowSystem;
        float specialScale = 0.0f;
        if (fontMode != fontMode2) {
            systemFontScaleLimited = 0.0f;
        } else {
            systemFontScaleLimited = LargeFontModeService.LIZ().getSystemFontScaleLimited();
        }
        eventMapBuilder.appendParam("sys_font_status_mapping", Float.valueOf(systemFontScaleLimited));
        eventMapBuilder.appendParam("is_elder_mode_on", i);
        eventMapBuilder.appendParam("report_reason", reportReason);
        if (Build.VERSION.SDK_INT >= 24) {
            fFloatValue = ((Number) SystemFontStatus.LIZIZ.getValue()).floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        eventMapBuilder.appendParam("sys_view_status", Float.valueOf(fFloatValue));
        if (localFontMode == fontMode2 && i == 0) {
            specialScale = localFontMode.getSpecialScale();
        }
        eventMapBuilder.appendParam("sys_font_status_global_mapping", Float.valueOf(specialScale));
        Configuration configurationLIZ = SystemFontScaleHelper.LIZ();
        if (configurationLIZ != null) {
            i2 = configurationLIZ.screenWidthDp;
        } else {
            i2 = 0;
        }
        eventMapBuilder.appendParam("screen_width_dp", i2);
        Configuration configurationLIZ2 = SystemFontScaleHelper.LIZ();
        if (configurationLIZ2 != null) {
            i3 = configurationLIZ2.screenHeightDp;
        }
        eventMapBuilder.appendParam("screen_height_dp", i3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("font_info", eventMapBuilder.builder(), "com.ss.ugc.aweme.large_font_mode_impl.utils.MobEventUtils", "com.ss.ugc.aweme.large_font_mode_impl.utils.MobEventUtils", "eventFontInfo", "(Lcom/ss/ugc/aweme/large_font_mode_api/enums/FontMode;ILjava/lang/String;)V", "0");
    }

    public static void LIZ(String str, String exitMethod, FontMode fontMode, long j) {
        Intrinsics.checkNotNullParameter(exitMethod, "exitMethod");
        Intrinsics.checkNotNullParameter(fontMode, "fontMode");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", str);
        eventMapBuilder.appendParam("exit_method", exitMethod);
        eventMapBuilder.appendParam("status", fontMode.getModeLevel());
        eventMapBuilder.appendParam("stay_time", j);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("large_char_mode_layer_exit", eventMapBuilder.builder(), "com.ss.ugc.aweme.large_font_mode_impl.utils.MobEventUtils", "com.ss.ugc.aweme.large_font_mode_impl.utils.MobEventUtils", "eventDialogExit", "(Ljava/lang/String;Ljava/lang/String;Lcom/ss/ugc/aweme/large_font_mode_api/enums/FontMode;J)V", "0");
    }

    public static void LIZLLL(int i, String eventKey, String str, String str2) {
        Intrinsics.checkNotNullParameter(eventKey, "eventKey");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", str);
        eventMapBuilder.appendParam("status", i);
        eventMapBuilder.appendParamIfNotNull("event_version", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(eventKey, eventMapBuilder.builder(), "com.ss.ugc.aweme.large_font_mode_impl.utils.MobEventUtils", "com.ss.ugc.aweme.large_font_mode_impl.utils.MobEventUtils", "eventFontModeState", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "0");
    }

    public static void LIZJ(int i, int i2, String eventKey, String str, String str2) {
        Intrinsics.checkNotNullParameter(eventKey, "eventKey");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", str);
        eventMapBuilder.appendParam("status", i);
        eventMapBuilder.appendParam("to_status", i2);
        eventMapBuilder.appendParamIfNotNull("event_version", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(eventKey, eventMapBuilder.builder(), "com.ss.ugc.aweme.large_font_mode_impl.utils.MobEventUtils", "com.ss.ugc.aweme.large_font_mode_impl.utils.MobEventUtils", "eventFontModeChanged", "(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;)V", "0");
    }
}
