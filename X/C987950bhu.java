package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.holder.NearbyC2CardMobUtils;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bhu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C987950bhu {
    public final NearbyPageType LIZ;

    public C987950bhu(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = pageType;
    }

    public final void LIZ(boolean z) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("life_homepage_fresh_type", C997300bwz.LIZIZ(this.LIZ));
        eventMapBuilderNewBuilder.appendParam("is_first_guide", C987580bhJ.LIZ(z));
        eventMapBuilderNewBuilder.appendParam("current_location_city", NearbyC2CardMobUtils.LJI());
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("fresh_type_switch_guide_click", mapBuilder);
    }

    public final void LIZIZ(boolean z) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("life_homepage_fresh_type", C997300bwz.LIZIZ(this.LIZ));
        eventMapBuilderNewBuilder.appendParam("is_first_guide", C987580bhJ.LIZ(z));
        eventMapBuilderNewBuilder.appendParam("current_location_city", NearbyC2CardMobUtils.LJI());
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("fresh_type_switch_guide_show", mapBuilder);
    }
}
