package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NHE, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NHE {
    public static void LIZ(float f, String tabPosition) {
        Intrinsics.checkNotNullParameter(tabPosition, "tabPosition");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("tab_position", tabPosition);
        eventMapBuilderNewBuilder.appendParam("alpha", Float.valueOf(f));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("anti_burn_reduce_alpha", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.antiburn.utils.AntiBurnMobHelper", "com.ss.android.ugc.aweme.homepage.antiburn.utils.AntiBurnMobHelper", "mobReduceAlpha", "(Ljava/lang/String;F)V", "0");
    }
}
