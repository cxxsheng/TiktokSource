package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.o.oplayer.util.OVideoResolutionUtils;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.speedpredictor.api.ISpeedCalculator;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13gx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20118413gx {
    public static final /* synthetic */ int LIZ = 0;

    public static double LIZ() {
        ISpeedCalculator speedCalculator;
        InterfaceC20056613Sv interfaceC20056613SvLIZ = C01VX.LIZ();
        if (interfaceC20056613SvLIZ != null && (speedCalculator = interfaceC20056613SvLIZ.getSpeedCalculator()) != null) {
            return (speedCalculator.getSpeedInBitPerSec() / 8.0d) / 1000.0d;
        }
        return 0.0d;
    }

    public static void LJ(InterfaceC1067450dm8 interfaceC1067450dm8, ManualResolution clarityNow) {
        Intrinsics.checkNotNullParameter(clarityNow, "clarityNow");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        C1068800doJ.LJFF(eventMapBuilderNewBuilder, interfaceC1067450dm8, CollectionsKt__CollectionsKt.emptyList());
        eventMapBuilderNewBuilder.appendParam("clarity_now", OVideoResolutionUtils.LIZLLL(clarityNow));
        eventMapBuilderNewBuilder.appendParam("notify_label", 1);
        eventMapBuilderNewBuilder.appendParam("internet_speed", Double.valueOf(LIZ()));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("clarity_select_notify_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.resolution.FeedManualResolutionEventHelper", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.resolution.FeedManualResolutionEventHelper", "onClaritySelectDowngradeShow", "(Lcom/bytedance/ies/ugc/aweme/track/chain/ITrackNode;Lcom/ss/android/ugc/aweme/player/sdk/model/ManualResolution;)V", "0");
    }

    public static void LIZIZ(InterfaceC1067450dm8 interfaceC1067450dm8, ManualResolution clarityNow, ManualResolution clarityClick) {
        Intrinsics.checkNotNullParameter(clarityNow, "clarityNow");
        Intrinsics.checkNotNullParameter(clarityClick, "clarityClick");
        LJI(interfaceC1067450dm8, clarityNow, clarityClick, 2);
    }

    public static void LIZLLL(InterfaceC1067450dm8 interfaceC1067450dm8, ManualResolution clarityNow, ManualResolution clarityClick) {
        Intrinsics.checkNotNullParameter(clarityNow, "clarityNow");
        Intrinsics.checkNotNullParameter(clarityClick, "clarityClick");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        C1068800doJ.LJFF(eventMapBuilderNewBuilder, interfaceC1067450dm8, CollectionsKt__CollectionsKt.emptyList());
        eventMapBuilderNewBuilder.appendParam("clarity_now", OVideoResolutionUtils.LIZLLL(clarityNow));
        eventMapBuilderNewBuilder.appendParam("clarity_click", OVideoResolutionUtils.LIZLLL(clarityClick));
        eventMapBuilderNewBuilder.appendParam("notify_label", 1);
        eventMapBuilderNewBuilder.appendParam("internet_speed", Double.valueOf(LIZ()));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("clarity_select_notify_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.resolution.FeedManualResolutionEventHelper", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.resolution.FeedManualResolutionEventHelper", "onClaritySelectDowngradeClick", "(Lcom/bytedance/ies/ugc/aweme/track/chain/ITrackNode;Lcom/ss/android/ugc/aweme/player/sdk/model/ManualResolution;Lcom/ss/android/ugc/aweme/player/sdk/model/ManualResolution;)V", "0");
    }

    public static void LJFF(InterfaceC1067450dm8 interfaceC1067450dm8, ManualResolution clarityNow, String claritySet, String bitrateSet) {
        Intrinsics.checkNotNullParameter(clarityNow, "clarityNow");
        Intrinsics.checkNotNullParameter(claritySet, "claritySet");
        Intrinsics.checkNotNullParameter(bitrateSet, "bitrateSet");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        C1068800doJ.LJFF(eventMapBuilderNewBuilder, interfaceC1067450dm8, CollectionsKt__CollectionsKt.emptyList());
        eventMapBuilderNewBuilder.appendParam("clarity_now", OVideoResolutionUtils.LIZLLL(clarityNow));
        eventMapBuilderNewBuilder.appendParam("clarity_set", "[" + claritySet + ']');
        eventMapBuilderNewBuilder.appendParam("bitrate_set", "[" + bitrateSet + ']');
        TrackerAttributionWrapper.mobClickHelperOnEventV3("clarity_select_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.resolution.FeedManualResolutionEventHelper", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.resolution.FeedManualResolutionEventHelper", "onClaritySelectShow", "(Lcom/bytedance/ies/ugc/aweme/track/chain/ITrackNode;Lcom/ss/android/ugc/aweme/player/sdk/model/ManualResolution;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJI(InterfaceC1067450dm8 interfaceC1067450dm8, ManualResolution manualResolution, ManualResolution manualResolution2, int i) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        C1068800doJ.LJFF(eventMapBuilderNewBuilder, interfaceC1067450dm8, CollectionsKt__CollectionsKt.emptyList());
        eventMapBuilderNewBuilder.appendParam("clarity_now", OVideoResolutionUtils.LIZLLL(manualResolution));
        eventMapBuilderNewBuilder.appendParam("clarity_click", OVideoResolutionUtils.LIZLLL(manualResolution2));
        eventMapBuilderNewBuilder.appendParam("toast_label", i);
        eventMapBuilderNewBuilder.appendParam("error_code", 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("clarity_select_toast", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.resolution.FeedManualResolutionEventHelper", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.resolution.FeedManualResolutionEventHelper", "onToastEvent", "(Lcom/bytedance/ies/ugc/aweme/track/chain/ITrackNode;Lcom/ss/android/ugc/aweme/player/sdk/model/ManualResolution;Lcom/ss/android/ugc/aweme/player/sdk/model/ManualResolution;II)V", "0");
    }

    public static void LIZJ(InterfaceC1067450dm8 interfaceC1067450dm8, ManualResolution clarityNow, ManualResolution clarityClick, String claritySet, String bitrateSet) {
        Intrinsics.checkNotNullParameter(clarityNow, "clarityNow");
        Intrinsics.checkNotNullParameter(clarityClick, "clarityClick");
        Intrinsics.checkNotNullParameter(claritySet, "claritySet");
        Intrinsics.checkNotNullParameter(bitrateSet, "bitrateSet");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        C1068800doJ.LJFF(eventMapBuilderNewBuilder, interfaceC1067450dm8, CollectionsKt__CollectionsKt.emptyList());
        eventMapBuilderNewBuilder.appendParam("clarity_now", OVideoResolutionUtils.LIZLLL(clarityNow));
        eventMapBuilderNewBuilder.appendParam("clarity_click", OVideoResolutionUtils.LIZLLL(clarityClick));
        eventMapBuilderNewBuilder.appendParam("clarity_set", "[" + claritySet + ']');
        eventMapBuilderNewBuilder.appendParam("bitrate_set", "[" + bitrateSet + ']');
        TrackerAttributionWrapper.mobClickHelperOnEventV3("clarity_select_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.resolution.FeedManualResolutionEventHelper", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.resolution.FeedManualResolutionEventHelper", "onClaritySelectClick", "(Lcom/bytedance/ies/ugc/aweme/track/chain/ITrackNode;Lcom/ss/android/ugc/aweme/player/sdk/model/ManualResolution;Lcom/ss/android/ugc/aweme/player/sdk/model/ManualResolution;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
