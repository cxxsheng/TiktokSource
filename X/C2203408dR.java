package X;

import android.view.View;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.teen.base.utils.track.TeenTrackMobHelper;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08dR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2203408dR {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        TeenTrackMobHelper.LIZ.trackEvent(view, "teen_personal_work_detail_action", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"action", "group_id"}));
    }

    public static void LIZIZ(Function1 mapBlock) {
        Intrinsics.checkNotNullParameter(mapBlock, "mapBlock");
        C1298460jmj c1298460jmj = C1298460jmj.LIZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        mapBlock.invoke(eventMapBuilderNewBuilder);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        c1298460jmj.onEvent("teen_personal_work_detail_action_result", mapBuilder);
    }
}
