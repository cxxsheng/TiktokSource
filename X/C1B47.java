package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.PageLayoutSetting;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B47, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B47 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, Integer num, String str) {
        C1AZY c1azy = C1AZY.LJIILL;
        String provider = c1azy.LIZJ;
        int i2 = c1azy.LIZLLL;
        String logPb = c1azy.LJ;
        Intrinsics.checkNotNullParameter(logPb, "logPb");
        Intrinsics.checkNotNullParameter(provider, "provider");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(PushMessageHelper.ERROR_TYPE, i);
        eventMapBuilderNewBuilder.appendParam("error_aweme_type", num);
        eventMapBuilderNewBuilder.appendParam("item_id", str);
        eventMapBuilderNewBuilder.appendParam("log_pb", logPb);
        eventMapBuilderNewBuilder.appendParam("provider", provider);
        eventMapBuilderNewBuilder.appendParam("page_num", i2);
        eventMapBuilderNewBuilder.appendParam("page_layout", PageLayoutSetting.LIZLLL().LIZ());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_mediumvideo_data_monitor", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.mob.framework.ChannelPerfEventKt", "com.ss.android.ugc.aweme.ml.video.channel.mob.framework.ChannelPerfEventKt", "sendDataErrorMonitor", "(ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", ProfileManager.VERSION);
    }
}
