package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XDN, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XDN {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String channel, String bundle, String reason) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(reason, "reason");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("channel", channel);
        eventMapBuilderNewBuilder.appendParam("bundle", bundle);
        eventMapBuilderNewBuilder.appendParam(MiPushCommandMessage.KEY_REASON, reason);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("lite_gecko_res_load_failed", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.ug.gecko.event.ResLoadEvent", "com.bytedance.android.ug.gecko.event.ResLoadEvent", "reportLoadFailed", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZIZ(int i, long j, String channel, String bundle) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("channel", channel);
        eventMapBuilderNewBuilder.appendParam("bundle", bundle);
        eventMapBuilderNewBuilder.appendParam("from", i);
        eventMapBuilderNewBuilder.appendParam("duration", j);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("lite_lottie_gecko_res_load_success", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.ug.gecko.event.ResLoadEvent", "com.bytedance.android.ug.gecko.event.ResLoadEvent", "reportLottieLoadSuccess", "(Ljava/lang/String;Ljava/lang/String;IJ)V", "0");
    }
}
