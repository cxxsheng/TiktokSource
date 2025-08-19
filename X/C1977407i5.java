package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07i5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1977407i5 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Aweme aweme, String enterMethod, String str, Map map) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("group_id", String.valueOf(aweme.getAid())), TuplesKt.to("author_id", aweme.getAuthorUid()), TuplesKt.to("enter_method", enterMethod), TuplesKt.to("from_page", str));
        if (aweme.isCopyRightLongVideo()) {
            ILongVideoPlusService.LIZ.getClass();
            mapMutableMapOf.putAll(ILongVideoPlusService.Companion.LIZ().LJIJJ(null, aweme, str));
        }
        if (map != null) {
            mapMutableMapOf.putAll(map);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_co_publish_panel", (Map<String, String>) mapMutableMapOf, "com.ss.android.ugc.aweme.feed.cocreate.CocreateEventTracker", "com.ss.android.ugc.aweme.feed.cocreate.CocreateEventTracker", "enterCoPublishPanel", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "0");
    }
}
