package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07tG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2046707tG {
    public static AbstractC1967007gP LIZ = new AbstractC1967007gP() { // from class: X.07gY
    };

    public static void LIZ(EventMapBuilder eventMapBuilder, Aweme aweme) {
        String aid;
        List<ImageUrlStruct> list;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if (aweme != null) {
            eventMapBuilder.appendParam("aweme_type", String.valueOf(aweme.getAwemeType()));
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilder.appendParam("group_id", aid);
        if (C21629519e6.LJJJIL(aweme) && aweme != null && (list = aweme.images) != null) {
            eventMapBuilder.appendParam("pic_cnt", list.size());
        }
        eventMapBuilder.appendParam("is_ad", String.valueOf(ObjectExtKt.toInt(C21629519e6.LJIILIIL(aweme))));
    }

    public static void LIZIZ(String str, Aweme aweme, String str2, float f, String scrollZone, Pair pair) {
        String string;
        Intrinsics.checkNotNullParameter(scrollZone, "scrollZone");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        LIZ(eventMapBuilderNewBuilder, aweme);
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("type", str2);
        eventMapBuilderNewBuilder.appendParam("scroll_angle", String.valueOf((int) f));
        eventMapBuilderNewBuilder.appendParam("scroll_zone", scrollZone);
        String string2 = null;
        if (pair != null) {
            string = Float.valueOf(((Number) pair.getFirst()).floatValue()).toString();
        } else {
            string = null;
        }
        eventMapBuilderNewBuilder.appendParamIfNotNull("scroll_point_x", string);
        if (pair != null) {
            string2 = Float.valueOf(((Number) pair.getSecond()).floatValue()).toString();
        }
        eventMapBuilderNewBuilder.appendParamIfNotNull("scroll_point_y", string2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_hot_slide", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.utils.FeedRecommendScrollMobUtils", "com.ss.android.ugc.aweme.feed.utils.FeedRecommendScrollMobUtils", "mobScrollGesture", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;FLjava/lang/String;Lkotlin/Pair;)V", "0");
    }
}
