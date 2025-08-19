package X;

import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchFeedBarButtonCoexist;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.032b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8198032b {
    public static List LIZ(QModel qModel) {
        String eventType;
        VideoItemParams videoItemParams;
        if (!((Boolean) SearchFeedBarButtonCoexist.LIZ.getValue()).booleanValue()) {
            return null;
        }
        C1IUN c1iun = C1IUN.LIZJ;
        if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null) {
            eventType = videoItemParams.getEventType();
        } else {
            eventType = null;
        }
        if (!c1iun.d(eventType)) {
            return null;
        }
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"video_ai_desc", "video_chapter", "video_notes_v2", "video_abstract", "video_full_summary"});
    }
}
