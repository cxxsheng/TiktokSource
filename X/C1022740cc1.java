package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS5S3000000_23;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cc1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1022740cc1 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str, String clickType, String tabName) {
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        CreativeMonitorExperiment.LJII("click_search_button", new ALambdaS5S3000000_23(str, clickType, tabName, 1));
    }

    public static void LIZIZ(final int i, final String str, final String searchResultFrom, final String tabName) {
        Intrinsics.checkNotNullParameter(searchResultFrom, "searchResultFrom");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        CreativeMonitorExperiment.LJII("search_result_show", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.gamora.recorder.inspire.search.InspireSearchMobHelper$mobShowSearchResult$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("search_attached_info", str);
                creativeMobEvent.appendParam("search_result_from", searchResultFrom);
                creativeMobEvent.appendParam("tab_name", tabName);
                creativeMobEvent.appendParam("is_null", i);
                return Unit.INSTANCE;
            }
        });
    }
}
