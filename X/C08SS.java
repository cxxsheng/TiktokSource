package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08SS, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08SS {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Aweme aweme, String str, boolean z, String type, String action, boolean z2) {
        String aid;
        int i;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(action, "action");
        C1298460jmj c1298460jmj = C1298460jmj.LIZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        String authorUid = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        eventMapBuilderNewBuilder.appendParam("type", type);
        eventMapBuilderNewBuilder.appendParam("action", action);
        eventMapBuilderNewBuilder.appendParam("is_in_album", z2 ? 1 : 0);
        if (z) {
            i = 1;
        } else {
            i = 0;
        }
        eventMapBuilderNewBuilder.appendParam("pinch_zoom", i);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        c1298460jmj.onEvent("teen_time_bar_draw", mapBuilder);
    }
}
