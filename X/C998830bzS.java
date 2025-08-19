package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bzS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C998830bzS {
    public static final /* synthetic */ int LJFF = 0;
    public final Integer LIZ;
    public final NearbyPageType LIZIZ;
    public final long LIZJ = C997430bxC.LIZ;
    public long LIZLLL;
    public boolean LJ;

    public final void LIZ(Integer num) {
        int iIntValue;
        String str;
        if (!this.LJ) {
            this.LJ = true;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = this.LIZLLL;
            long j2 = this.LIZJ;
            long j3 = j - j2;
            long j4 = jCurrentTimeMillis - j;
            long j5 = jCurrentTimeMillis - j2;
            Integer num2 = this.LIZ;
            NearbyPageType pageType = this.LIZIZ;
            if (pageType == null) {
                pageType = NearbyPageType.TAB_NEARBY;
            }
            Intrinsics.checkNotNullParameter(pageType, "pageType");
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("jump_page_time", j3);
            eventMapBuilderNewBuilder.appendParam("ui_visible_time", j4);
            eventMapBuilderNewBuilder.appendParam("first_frame_time", j5);
            if (num2 != null) {
                iIntValue = num2.intValue();
            } else {
                iIntValue = 0;
            }
            eventMapBuilderNewBuilder.appendParam("aweme_type", iIntValue);
            if (num != null) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            eventMapBuilderNewBuilder.appendParam("interrupted", str);
            eventMapBuilderNewBuilder.appendParam("interrupted_reason", num);
            eventMapBuilderNewBuilder.appendParam("page_type", C979750bUg.LIZLLL(pageType));
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            C1002310c54.LIZJ("nearby_feed_in_first_frame", mapBuilder);
        }
    }

    public C998830bzS(Integer num, NearbyPageType nearbyPageType) {
        this.LIZ = num;
        this.LIZIZ = nearbyPageType;
    }
}
