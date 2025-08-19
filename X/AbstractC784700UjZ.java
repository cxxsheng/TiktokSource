package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.HashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0UjZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public abstract class AbstractC784700UjZ implements InterfaceC784710Uja {
    public final HashMap<String, Object> LIZ = new HashMap<>();

    public abstract String LIZ();

    public AbstractC784700UjZ() {
        MapsKt__MapsKt.hashMapOf(TuplesKt.to("relation_list_load_more", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"enter_from", "duration", "request_duration", "request_duration", "handle_data_duration", "loading_bubble_duration"})), TuplesKt.to("relation_list_request_response", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"enter_from", "type", "success", "empty", "duration", "is_loadmore"})), TuplesKt.to("quit_page_before_list_first_frame", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"enter_from", "duration"})));
    }

    @Override // X.InterfaceC784710Uja
    public final void LIZIZ() {
        C3061010m.LIZ();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        for (Map.Entry<String, Object> entry : this.LIZ.entrySet()) {
            eventMapBuilderNewBuilder.appendParam(entry.getKey(), entry.getValue().toString());
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(LIZ(), eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.common.utils.RelationListPerformanceMonitor", "com.ss.android.ugc.aweme.common.utils.RelationListPerformanceMonitor$AbsEvent", "mob", "()V", "0");
    }
}
