package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ccM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1022950ccM {
    public static Aweme LIZ;
    public static long LIZIZ;

    public static void LIZ(Aweme aweme) {
        Aweme aweme2 = LIZ;
        if (aweme2 != null && LIZIZ != 0 && Intrinsics.areEqual(aweme, aweme2) && C1022960ccN.LIZIZ) {
            long jCurrentTimeMillis = System.currentTimeMillis() - LIZIZ;
            if (aweme != null) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam(C1009390cGU.LIZ(aweme));
                eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_trending_bottom_cap_staytime", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.xtab.common.HotSpotChannelMobUtils", "com.ss.android.ugc.aweme.hotspot.xtab.common.HotSpotChannelMobUtils", "mobGuideStaytime", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;J)V", "0");
            }
            LIZ = null;
            LIZIZ = 0L;
        }
    }
}
