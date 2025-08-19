package X;

import com.bytedance.locallife.aweme.groupon.container.impl.refresh.SwitchType;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bXV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C981500bXV {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(NearbyPageType pageType, SwitchType switchType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(switchType, "switchType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("life_homepage_fresh_type", C997300bwz.LIZIZ(pageType));
        eventMapBuilderNewBuilder.appendParam("switch_type", switchType.getCode());
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("enter_or_return_groupon", mapBuilder);
    }
}
