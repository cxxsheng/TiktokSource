package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HF6, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HF6 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String clickTarget, Map eventParams) {
        Intrinsics.checkNotNullParameter(eventParams, "eventParams");
        Intrinsics.checkNotNullParameter(clickTarget, "clickTarget");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(new HashMap<>(eventParams));
        eventMapBuilderNewBuilder.appendParam("enter_from", "add_shortcut_authority");
        eventMapBuilderNewBuilder.appendParam("click_target", clickTarget);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("shortcut_guide_mid_click", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.ug.legacy.mob.MicroAndShortcutMob", "com.bytedance.android.ug.legacy.mob.MicroAndShortcutMob", "logShortcutGuideMidClick", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)V", "0");
    }
}
