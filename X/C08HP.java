package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08HP, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08HP {
    public static void LIZ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("method_name", scene);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("poi_no_use_code", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.poi.utils.PoiNoUseCodeUtils", "com.ss.android.ugc.aweme.poi.utils.PoiNoUseCodeUtils", "mob", "(Ljava/lang/String;)V", "0");
    }
}
