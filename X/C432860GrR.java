package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.cut_ui.MediaItem;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GrR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C432860GrR {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(long j, ArrayList arrayList, String str, String str2, boolean z) {
        int i;
        long j2;
        int i2 = 0;
        long j3 = 0;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            int i3 = 0;
            i = 0;
            long jLJFF = 0;
            while (it.hasNext()) {
                MediaItem mediaItem = (MediaItem) it.next();
                if (FileAdapterUtils.LJIJ(mediaItem.l, false)) {
                    i++;
                    jLJFF += FileAdapterUtils.LJFF(mediaItem.l);
                } else {
                    i3++;
                    j3 += mediaItem.k;
                }
            }
            i2 = i3;
            j2 = j3;
            j3 = jLJFF;
        } else {
            i = 0;
            j2 = 0;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("status", "0");
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("duration", j);
        eventMapBuilderNewBuilder.appendParam("enter_method", "change_content");
        eventMapBuilderNewBuilder.appendParam("content_type", "jianying_mv");
        eventMapBuilderNewBuilder.appendParam("mv_id", str);
        eventMapBuilderNewBuilder.appendParam("mv_tab", str2);
        eventMapBuilderNewBuilder.appendParam("pic_cnt", i);
        eventMapBuilderNewBuilder.appendParam("video_cnt", i2);
        eventMapBuilderNewBuilder.appendParam("pic_size", j3);
        eventMapBuilderNewBuilder.appendParam("video_duration", j2);
        eventMapBuilderNewBuilder.appendParam("template_type", z ? 1 : 0);
        final Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        CreativeMonitorExperiment.LJII("mv_compose_time", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.gamora.editor.cutsame.monitor.TemplateMonitor$mob$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam(mapBuilder);
                return Unit.INSTANCE;
            }
        });
    }
}
