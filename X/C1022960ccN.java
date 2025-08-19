package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ccN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1022960ccN {
    public static Aweme LIZ;
    public static boolean LIZIZ;

    public static void LIZ(Aweme aweme) {
        if (!Intrinsics.areEqual(aweme, LIZ) && aweme != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam(C1009390cGU.LIZ(aweme));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_trending_bottom_cap_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.xtab.common.HotSpotChannelMobUtils", "com.ss.android.ugc.aweme.hotspot.xtab.common.HotSpotChannelMobUtils", "mobGuideShow", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
        }
        LIZ = aweme;
        LIZIZ = true;
    }
}
