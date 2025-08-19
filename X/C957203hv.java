package X;

import com.ss.android.ugc.aweme.feed.chapter.ChapterCountThresholdSetting;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.ChapterInfo;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03hv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C957203hv {
    public static final boolean LIZ(DetailPagePanelParams params) {
        int size;
        List<ChapterInfo> moreChapterList;
        Intrinsics.checkNotNullParameter(params, "params");
        Lazy lazy = ChapterCountThresholdSetting.LIZ;
        Aweme aweme = params.getAweme();
        if (aweme != null && (moreChapterList = aweme.getMoreChapterList()) != null) {
            size = moreChapterList.size();
        } else {
            size = 0;
        }
        if (size < ((Number) ChapterCountThresholdSetting.LIZ.getValue()).intValue()) {
            return false;
        }
        String eventType = params.getEventType();
        if (Intrinsics.areEqual(eventType, "general_search") || Intrinsics.areEqual(eventType, "search_result") || Intrinsics.areEqual(eventType, "trending_page")) {
            return false;
        }
        return true;
    }
}
