package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aSW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C939970aSW {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String path, String loadResult, Map commonParams) {
        Intrinsics.checkNotNullParameter(commonParams, "commonParams");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(loadResult, "loadResult");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        for (Map.Entry entry : ((LinkedHashMap) commonParams).entrySet()) {
            eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), (String) entry.getValue());
        }
        eventMapBuilderNewBuilder.appendParam(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, path);
        eventMapBuilderNewBuilder.appendParam("load_result", loadResult);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dynamic_front_card_load", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.lvideo.theater.dynamic.log.DynamicCardLogger", "com.ss.android.ugc.aweme.lvideo.theater.dynamic.log.DynamicCardLogger", "logDynamicFrontLoad", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZ(long j, String requestType, List paths, Map commonParams) {
        Intrinsics.checkNotNullParameter(commonParams, "commonParams");
        Intrinsics.checkNotNullParameter(paths, "paths");
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        for (Map.Entry entry : ((LinkedHashMap) commonParams).entrySet()) {
            eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), (String) entry.getValue());
        }
        eventMapBuilderNewBuilder.appendParam("process_time", j);
        eventMapBuilderNewBuilder.appendParam("paths", FormatExtensionKtKt.toJSONString(paths));
        eventMapBuilderNewBuilder.appendParam("request_type", requestType);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("translate_card", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.lvideo.theater.dynamic.log.DynamicCardLogger", "com.ss.android.ugc.aweme.lvideo.theater.dynamic.log.DynamicCardLogger", "logCardTranslate", "(Ljava/util/Map;JLjava/util/List;Ljava/lang/String;)V", "0");
    }
}
