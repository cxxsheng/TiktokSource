package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cyn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2252221Cyn {
    public static C2252211Cym LIZ;

    public static void LIZ(String enterFrom, String enterMethod, String barTitle, String barId) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(barTitle, "barTitle");
        Intrinsics.checkNotNullParameter(barId, "barId");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
        eventMapBuilderNewBuilder.appendParam("bar_title", barTitle);
        eventMapBuilderNewBuilder.appendParam("bar_id", barId);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("navigation_setting_bar_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.utils.SettingItemMobHelper", "com.ss.android.ugc.aweme.setting.utils.SettingItemMobHelper", "mobItemShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
