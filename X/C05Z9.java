package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.playlet.mob.MobTrackerChain;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Z9, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05Z9 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Aweme aweme) {
        Map<? extends String, ? extends String> mapLJFF = MobTrackerChain.Companion.LJFF("playlet", "more_playlet_button_click", aweme, true, 16);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(mapLJFF);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("more_playlet_button_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.playlet.pocket.SeriesVideoPlayDiscoverLogger", "com.ss.android.ugc.aweme.playlet.pocket.SeriesVideoPlayDiscoverLogger", "mobMorePlayletButtonClick", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
    }

    public static void LIZIZ(String buttonName) {
        Intrinsics.checkNotNullParameter(buttonName, "buttonName");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("top_button_name", buttonName);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("playlet_top_button_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.playlet.pocket.SeriesVideoPlayDiscoverLogger", "com.ss.android.ugc.aweme.playlet.pocket.SeriesVideoPlayDiscoverLogger", "mobPlayletTopButtonClick", "(Ljava/lang/String;)V", "0");
    }

    public static void LIZJ(String buttonName) {
        Intrinsics.checkNotNullParameter(buttonName, "buttonName");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("top_button_name", buttonName);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("playlet_top_button_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.playlet.pocket.SeriesVideoPlayDiscoverLogger", "com.ss.android.ugc.aweme.playlet.pocket.SeriesVideoPlayDiscoverLogger", "mobPlayletTopButtonShow", "(Ljava/lang/String;)V", "0");
    }
}
