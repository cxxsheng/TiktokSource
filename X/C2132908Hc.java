package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Hc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2132908Hc {
    public static void LIZ(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("type", type);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("familiar_preload_task", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.familiar.performance.lego.FamiliarFeedPreloadLegoTask", "com.ss.android.ugc.aweme.familiar.performance.lego.FamiliarFeedPreloadLegoTask$Companion", "mobPreloadTask", "(Ljava/lang/String;)V", "0");
    }
}
