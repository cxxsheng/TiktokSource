package X;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SEi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C722170SEi {
    public static String LIZ;
    public static String LIZIZ;
    public static String LIZJ;
    public static String LIZLLL;

    public static void LIZ(String str) {
        C1298460jmj c1298460jmj = C1298460jmj.LIZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("shoot_type", (String) null);
        eventMapBuilderNewBuilder.appendParam("shoot_entrance", LIZIZ);
        eventMapBuilderNewBuilder.appendParam("enter_from", "video_edit_page");
        eventMapBuilderNewBuilder.appendParam("content_type", UGCMonitor.TYPE_VIDEO);
        eventMapBuilderNewBuilder.appendParam("prop_id_list", C717400RyJ.LIZ.getInfoStickerIds());
        eventMapBuilderNewBuilder.appendParam("end_status", str);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        c1298460jmj.onEvent("teen_download_end", mapBuilder);
    }
}
