package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eqb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1108660eqb {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i) {
        TrackerAttributionWrapper.mobClickHelperOnEventV3("undertake_frame_event", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("event_type", "biz_request_result"), TuplesKt.to("msg", String.valueOf(i))), "com.bytedance.android.ug.legacy.undertake_frame.UndertakeFrameReporter", "com.bytedance.android.ug.legacy.undertake_frame.UndertakeFrameReporter", "bizRequestResult", "(I)V", "0");
    }

    public static void LIZIZ(int i, String desc) {
        Intrinsics.checkNotNullParameter(desc, "desc");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("undertake_frame_event", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("event_type", "data_fetch_result"), TuplesKt.to("msg", String.valueOf(i)), TuplesKt.to("desc", desc)), "com.bytedance.android.ug.legacy.undertake_frame.UndertakeFrameReporter", "com.bytedance.android.ug.legacy.undertake_frame.UndertakeFrameReporter", "dataFetchResult", "(ILjava/lang/String;)V", "0");
    }
}
