package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.feed.model.search.VideoSummary;

/* renamed from: X.0XiD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C860300XiD {
    public static final boolean LIZ(Aweme aweme) {
        boolean z;
        SearchExtraStruct searchExtraStruct;
        VideoSummary videoSummary;
        String content;
        if (aweme != null && (searchExtraStruct = aweme.getSearchExtraStruct()) != null && (videoSummary = searchExtraStruct.getVideoSummary()) != null && (content = videoSummary.getContent()) != null && content.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }
}
