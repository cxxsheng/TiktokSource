package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fhG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1141310fhG {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String tag, String url, String errMsg, boolean z) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("tag", tag);
        eventMapBuilderNewBuilder.appendParam("image_url", url);
        eventMapBuilderNewBuilder.appendParam("status", 0);
        eventMapBuilderNewBuilder.appendParam("err_msg", errMsg);
        eventMapBuilderNewBuilder.appendParam("is_pre_download", Boolean.FALSE);
        eventMapBuilderNewBuilder.appendParam("is_cache_hit", Boolean.valueOf(z));
        eventMapBuilderNewBuilder.appendParam("duration", 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dylite_image_file_load", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.lottie.ImageFileMobHelper", "com.ss.android.ugc.aweme.lottie.ImageFileMobHelper", "mobLoadFail", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "0");
    }
}
